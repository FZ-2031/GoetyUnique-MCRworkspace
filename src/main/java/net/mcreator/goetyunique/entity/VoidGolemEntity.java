package net.mcreator.goetyunique.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages;

import net.mcreator.goetyunique.init.GoetyUniqueModEntities;

import com.Polarice3.Goety.common.effects.GoetyEffects;
import com.Polarice3.Goety.client.particles.ShockwaveParticleOption;
import com.Polarice3.Goety.utils.ColorUtil;
import com.Polarice3.Goety.common.entities.projectiles.SnarelingShot;
import com.Polarice3.Goety.common.entities.projectiles.EnderGoo;
import com.Polarice3.Goety.common.entities.projectiles.VoidShock;
import com.Polarice3.Goety.common.entities.projectiles.VoidShockBomb;
import com.Polarice3.Goety.common.entities.util.CameraShake;
import com.Polarice3.Goety.common.network.ModServerBossInfo;
import com.Polarice3.Goety.init.ModSounds;

import javax.annotation.Nullable;
import java.util.EnumSet;

/**
 * VoidGolem —— 仿墓灵巨像（GraveGolem）的招式架构：
 * 服务端 Goal 选招 + SynchedEntityData 同步状态 + 客户端按状态播动画。
 *
 * 招式一览：
 *  1. MeleeGoal(优先级1)   重砸 AOE：双通道启动（贴身扳机 doHurtTarget 置位 / 目标进入 8 格半径主动砸），第 24 刻正面 9x9 结算（旧版 grave_golem 同款范围），
 *                 命中附加 10 秒 2 级 goety:void_touched
 *  2. SummonGoal(优先级2)  召唤：26 格内启动（优先级高于射击），召唤动画播放到第 50 刻时，一次性召唤 10~12 个属于自己的 VoidShock
 *                 （垂直向上偏移 3~6 格、水平 x/z 各偏移 2~6 格），冷却 200 刻；
 *                 血量低于一半时该时刻另有 50% 概率改发炸弹齐射（第 60 刻第二波同样要求血量低于一半）
 *  3. RangedGoal(优先级3)  发射：
 *     - 普通齐射：4 波 x 3 发共 12 发原版 goety:snareling_shot（初速 2，散布 2），第 10 刻起每 3 刻一波、波内同刻齐发；
 *                 每次齐射首波同时附带同刻齐发 4~5 发 goety:ender_goo（末影粘液弹，伤害取自身攻击力属性）
 *     - 炸弹齐射：距目标 26~32 格时使用（RangedGoal 炸弹模式）；血量低于一半时召唤动画第 50 刻另有 50% 概率改发炸弹齐射
 *                 动画用召唤动画，第 50 刻首发两发、第 60 刻再射两发（前方 2 格、上方 4 格、左右各偏 0.5 格）各一枚 VoidShockBomb（第二波要求血量低于一半）
 *     - 距离窗口：8 格内砸击（砸击半径 8），8~26 格弹幕，26~32 格炸弹，超过 32 格追逐（索敌半径 48）
 *     - 无需注册任何新实体类型，渲染器/粒子/黏液区行为全部沿用 Goety 原版
 *  4. AttackGoal(优先级4)  原版 MeleeAttackGoal 追击骨架（伤害被架空为"扳机"）
 *
 * 特性：击退完全免疫（抗性拉满）、免疫火焰与摔落伤害、紫色小 boss 条（Goety ModServerBossInfo）。
 *
 * 死亡：复刻 GraveGolem 的字段遮蔽手法 —— 本类重新声明 deathTime 覆盖原版
 * LivingEntity.deathTime，原版"侧倒 + 20 刻移除"永不触发，死亡动画独立播完 5 秒后移除。
 */
public class VoidGolemEntity extends Monster {

	// ==================== 动画状态枚举（ANIM_STATE 同步值）====================
	public static final int ANIM_NONE = 0;
	public static final int ANIM_ACTIVATE = 1;
	public static final int ANIM_IDLE = 2;
	public static final int ANIM_ATTACK = 3;
	public static final int ANIM_SUMMON = 4;
	public static final int ANIM_SHOOT = 5;
	public static final int ANIM_DEATH = 6;

	// animationState0~6 与模型渲染器中的绑定关系（以 VoidGolemRenderer.AnimatedModel 为准）：
	//   animationState0 -> IDLE     animationState2 -> SMASH(重砸)
	//   animationState3 -> SUMMON   animationState4 -> ACTIVATE  animationState5 -> SHOOT
	//   animationState6 -> DEATH    （行走动画改用模型侧 animateWalk 驱动，不再占用 animationState1）

	// ==================== 同步数据 ====================
	private static final EntityDataAccessor<Integer> ANIM_STATE = SynchedEntityData.defineId(VoidGolemEntity.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Byte> DATA_FLAGS_ID = SynchedEntityData.defineId(VoidGolemEntity.class, EntityDataSerializers.BYTE);

	private static final byte FLAG_MELEE = 1;
	private static final byte FLAG_SHOOTING = 2;
	private static final byte FLAG_SUMMONING = 4;

	// ==================== 技能参数 ====================
	public static float SUMMON_SECONDS = 4.625F;    // 召唤动画实测时长 4.625s（≈93 刻）
	private static final int SUMMON_COOL = 130;     // 召唤冷却：10 秒
	private static final int BOMB_DELAY = 50;       // 炸弹齐射：动画开始后第 50 刻发射
	private static final int BOMB_END = (int) (SUMMON_SECONDS * 20.0F); // 炸弹齐射共用召唤动画，播满全动画时长
	private static final int SMASH_END = 61;        // 重砸动画实测 3.0417s ≈ 61 刻
	private static final int SHOOT_END = 24;        // 发射动画实测 1.1677s ≈ 24 刻
	private static final int SHOOT_START = 10;      // 普通齐射：动画第 10 刻开始逐发发射

	public int attackTick;
	public int summonTick;
	/** 召唤流程第 50 刻掷中"炸弹齐射"的待发标记：第 60 刻的第二波沿用同一决策，不再重新掷骰 */
	private boolean summonBombWave2;
	private int summonCool;
	private int salvoCool;           // 齐射间隔（刻）：防止同一 tick 内 stop+start 导致动画状态信号不翻转、客户端动画不重启
	private int smashCool;           // 砸地间隔（刻）：同上，防止连续砸地时重砸动画不重启

	/** 发光图层的透明度（客户端驱动）：技能期间 =1，其余每刻 -0.05 淡出，约 1 秒熄灭 */
	public float getGlow;
	/** 死亡锁定朝向 */
	public float deathRotation = 0.0F;

	/**
	 * ★ 字段遮蔽（仿 GraveGolem）：重新声明 deathTime，令原版 LivingEntity.deathTime 永远为 0。
	 * 原版 LivingEntityRenderer.setupRotations 的侧倒分支（deathTime > 0 才执行）因此永不触发，
	 * 原版 20 刻强制移除也一并失效——死亡动画由 tickDeath 自行计时。
	 */
	public int deathTime = 0;

	/** Goety 自制小 boss 条：客户端 BossBarEvent 会对非大型 Boss 的注册条自动绘制 miniboss_bar 样式 */
	private ModServerBossInfo bossInfo;

	// ==================== 动画状态 ====================
	// （槽位号保留连续命名；1 号槽位因行走动画改用模型侧 animateWalk 驱动而不再需要 AnimationState）
	public final AnimationState animationState0 = new AnimationState();
	public final AnimationState animationState2 = new AnimationState();
	public final AnimationState animationState3 = new AnimationState();
	public final AnimationState animationState4 = new AnimationState();
	public final AnimationState animationState5 = new AnimationState();
	public final AnimationState animationState6 = new AnimationState();

	public VoidGolemEntity(PlayMessages.SpawnEntity packet, Level world) {
		this(GoetyUniqueModEntities.VOID_GOLEM.get(), world);
	}

	public VoidGolemEntity(EntityType<VoidGolemEntity> type, Level world) {
		super(type, world);
		setMaxUpStep(0.6f);
		xpReward = 0;
		setNoAi(false);
		this.bossInfo = new ModServerBossInfo(this, BossEvent.BossBarColor.PURPLE, false, false);
	}

	@Override
	public Packet<ClientGamePacketListener> getAddEntityPacket() {
		return NetworkHooks.getEntitySpawningPacket(this);
	}

	@Override
	protected void defineSynchedData() {
		super.defineSynchedData();
		this.entityData.define(ANIM_STATE, ANIM_IDLE);
		this.entityData.define(DATA_FLAGS_ID, (byte) 0);
	}

	// ==================== 动画状态读写 ====================
	public void setAnimationState(int state) {
		this.entityData.set(ANIM_STATE, state);
	}

	public int getAnimationState() {
		return this.entityData.get(ANIM_STATE);
	}

	public boolean isCurrentAnimation(int state) {
		return this.entityData.get(ANIM_STATE) == state;
	}

	public void resetToIdle() {
		this.setAnimationState(ANIM_IDLE);
	}

	/** 行走动画（模型侧 animateWalk）播放条件：不在任何技能/死亡动画中（仿 grave_golem 的 canAnimateMove） */
	public boolean canAnimateWalk() {
		return this.isCurrentAnimation(ANIM_IDLE) || this.isCurrentAnimation(ANIM_NONE);
	}

	// ==================== 招式标志位（同步）====================
	public void setMeleeAttacking(boolean value) {
		this.setFlag(FLAG_MELEE, value);
	}

	public boolean isMeleeAttacking() {
		return this.getFlag(FLAG_MELEE);
	}

	public void setShooting(boolean value) {
		this.setFlag(FLAG_SHOOTING, value);
	}

	public boolean isShooting() {
		return this.getFlag(FLAG_SHOOTING);
	}

	public void setSummoning(boolean value) {
		this.setFlag(FLAG_SUMMONING, value);
	}

	public boolean isSummoning() {
		return this.getFlag(FLAG_SUMMONING);
	}

	private void setFlag(int flag, boolean value) {
		byte b = this.entityData.get(DATA_FLAGS_ID);
		this.entityData.set(DATA_FLAGS_ID, value ? (byte) (b | flag) : (byte) (b & ~flag));
	}

	private boolean getFlag(int flag) {
		return (this.entityData.get(DATA_FLAGS_ID) & flag) != 0;
	}

	// ==================== AI 注册 ====================
	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(1, new MeleeGoal());
		this.goalSelector.addGoal(2, new SummonGoal());
		this.goalSelector.addGoal(3, new RangedGoal());
		this.goalSelector.addGoal(4, new AttackGoal(this, 1.2));
		this.goalSelector.addGoal(5, new RandomStrollGoal(this, 1));
		this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
		this.goalSelector.addGoal(7, new FloatGoal(this));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
		this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
	}

	/** 原版近战被架空：碰到目标不造成伤害，只置位"正在近战攻击"，由 MeleeGoal 接管重砸 */
	@Override
	public boolean doHurtTarget(Entity entity) {
		if (!this.level().isClientSide && !this.isMeleeAttacking() && !this.isSummoning() && !this.isShooting()) {
			this.attackTick = 0;
			this.setMeleeAttacking(true);
		}
		return true;
	}

	// ==================== 招式 4：追击（原版 MeleeAttackGoal 骨架，伤害被架空为扳机）====================
	class AttackGoal extends MeleeAttackGoal {
		public AttackGoal(VoidGolemEntity mob, double moveSpeed) {
			super(mob, moveSpeed, false);
		}

		@Override
		public boolean canUse() {
			LivingEntity target = this.mob.getTarget();
			return target != null && target.isAlive()
					&& !VoidGolemEntity.this.isSummoning()
					&& !VoidGolemEntity.this.isShooting();
		}

		@Override
		public boolean canContinueToUse() {
			return super.canContinueToUse() && !VoidGolemEntity.this.isMeleeAttacking();
		}

		@Override
		protected double getAttackReachSqr(LivingEntity entity) {
			return this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth();
		}
	}

	// ==================== 招式 1：重砸 AOE ====================
	class MeleeGoal extends Goal {
		private float yRot;

		public MeleeGoal() {
			this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
		}

		@Override
		public boolean canUse() {
			LivingEntity target = VoidGolemEntity.this.getTarget();
			if (target == null || VoidGolemEntity.this.isShooting() || VoidGolemEntity.this.isSummoning()) {
				return false;
			}
			// 双通道启动：①贴身扳机（doHurtTarget 置位，原路径）；②目标进入 8 格半径内主动砸地（不再贴脸）
			// smashCool：砸地结束当刻若立刻重启，同 tick 内动画状态净变化为 0，客户端动画不会重播——留 2 刻间隔
			return VoidGolemEntity.this.smashCool <= 0
					&& (VoidGolemEntity.this.isMeleeAttacking() || VoidGolemEntity.this.distanceTo(target) <= 8.0D);
		}

		@Override
		public boolean canContinueToUse() {
			return VoidGolemEntity.this.attackTick < SMASH_END && !VoidGolemEntity.this.isShooting();
		}

		@Override
		public void start() {
			this.yRot = VoidGolemEntity.this.yBodyRot;
			VoidGolemEntity.this.attackTick = 0; // 主动启动路径不走 doHurtTarget 的复位，必须在这里清零
			VoidGolemEntity.this.setMeleeAttacking(true);
			VoidGolemEntity.this.getNavigation().stop();
		}

		@Override
		public void stop() {
			VoidGolemEntity.this.setMeleeAttacking(false);
			VoidGolemEntity.this.attackTick = 0;
			VoidGolemEntity.this.smashCool = 2;
			VoidGolemEntity.this.resetToIdle();
		}

		@Override
		public void tick() {
			VoidGolemEntity.this.setYRot(this.yRot);
			VoidGolemEntity.this.yBodyRot = this.yRot;
			VoidGolemEntity.this.getNavigation().stop();
			++VoidGolemEntity.this.attackTick;
			if (VoidGolemEntity.this.attackTick == 1) {
				VoidGolemEntity.this.playSound(ModSounds.GRAVE_GOLEM_GROWL.get(), 5.0F, 1.0F);
				VoidGolemEntity.this.setAnimationState(ANIM_ATTACK);
			}
			if (VoidGolemEntity.this.attackTick == 24) {
				VoidGolemEntity.this.smashAttack();
			}
		}

		@Override
		public boolean requiresUpdateEveryTick() {
			return true;
		}
	}

	/** 重砸结算：正面 9x9（高7）AOE（与 2.5.56.4 旧版 grave_golem 的 makeAttackRange(9,7,9) 一致），伤害 = 攻击力 + 目标 8% 最大生命 */
	private void smashAttack() {
		this.playSound(ModSounds.REDSTONE_MONSTROSITY_SMASH.get(), 2.0F, 0.2F);
		this.playSound(SoundEvents.GENERIC_EXPLODE, 0.5F, 0.9F);
		Vec3 look = this.getHorizontalLookAngle();
		double cx = this.getX() + look.x * 2;
		double cz = this.getZ() + look.z * 2;
		AABB aabb = new AABB(cx - 4.5, this.getY() - 3.5, cz - 4.5, cx + 4.5, this.getY() + 3.5, cz + 4.5);
		DamageSource source = this.damageSources().mobAttack(this);
		for (LivingEntity target : this.level().getEntitiesOfClass(LivingEntity.class, aabb)) {
			if (target != this && !target.isAlliedTo(this) && !this.isAlliedTo(target)) {
				float dmg = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) + target.getMaxHealth() * 0.08F;
				if (target.hurt(source, dmg)) {
					target.knockback(0.6D, Mth.sin(this.getYRot() * ((float) Math.PI / 180F)), -Mth.cos(this.getYRot() * ((float) Math.PI / 180F)));
					// 砸击命中附加 10 秒（200 刻）2 级 goety:void_touched
					target.addEffect(new MobEffectInstance(GoetyEffects.VOID_TOUCHED.get(), 200, 1), this);
					this.doEnchantDamageEffects(this, target);
					this.setLastHurtMob(target);
				}
			}
		}
		if (this.level() instanceof ServerLevel serverLevel) {
			// 形制与 2.5.56.4 旧版 grave_golem 一致（单一 ShockwaveParticleOption），颜色染成紫色
			// 参数 20/10/0/true 逐项照抄无参构造器的默认值，仅 RGB 换成 0xa020f0
			ColorUtil smashColor = new ColorUtil(0xa020f0);
			serverLevel.sendParticles(new ShockwaveParticleOption(smashColor.red(), smashColor.green(), smashColor.blue(),
					20, 10, 0, true), cx, this.getY() + 0.25D, cz, 0, 0.0D, 0.0D, 0.0D, 0);
			// 震屏（grave_golem 同款，不需要可删）
			CameraShake.cameraShake(serverLevel, this.position(), 18.0F, 0.3F, 0, 20);
		}
	}

	public Vec3 getHorizontalLookAngle() {
		return this.calculateViewVector(0, this.getYRot());
	}

	// ==================== 招式 2：召唤 VoidShock ====================
	class SummonGoal extends Goal {
		public SummonGoal() {
			this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
		}

		@Override
		public boolean canUse() {
			LivingEntity target = VoidGolemEntity.this.getTarget();
			if (target == null || !target.isAlive()) {
				return false;
			}
			if (VoidGolemEntity.this.summonCool <= 0
					&& VoidGolemEntity.this.salvoCool <= 0 // 炸弹齐射同样占用 ANIM_SUMMON，其 stop() 留的 2 刻间隔召唤也要遵守，否则同 tick 状态净变化为 0、动画不重播
					&& !VoidGolemEntity.this.isSummoning()
					&& !VoidGolemEntity.this.isShooting()
					&& !VoidGolemEntity.this.isMeleeAttacking()
					&& VoidGolemEntity.this.onGround()
					&& VoidGolemEntity.this.distanceTo(target) <= 26.0D) {
				// 召唤照常启动；血量低于一半时是否改为炸弹齐射，留到动画第 50 刻的发射点再判定（见 tick()）
				return true;
			}
			return false;
		}

		@Override
		public boolean canContinueToUse() {
			return VoidGolemEntity.this.isSummoning() && VoidGolemEntity.this.summonTick > 0;
		}

		@Override
		public void start() {
			VoidGolemEntity.this.setSummoning(true);
			VoidGolemEntity.this.summonTick = (int) (SUMMON_SECONDS * 20.0F);
			VoidGolemEntity.this.summonBombWave2 = false; // 清掉上一次召唤可能残留的待发标记
			VoidGolemEntity.this.setAnimationState(ANIM_SUMMON);
			VoidGolemEntity.this.playSound(ModSounds.GRAVE_GOLEM_ARM.get(), VoidGolemEntity.this.getSoundVolume(), VoidGolemEntity.this.getVoicePitch());
			if (VoidGolemEntity.this.getTarget() != null) {
				VoidGolemEntity.this.getLookControl().setLookAt(VoidGolemEntity.this.getTarget(), 360.0F, 90.0F);
			}
		}

		@Override
		public void stop() {
			VoidGolemEntity.this.setSummoning(false);
			VoidGolemEntity.this.summonCool = SUMMON_COOL;
			// 与 RangedGoal.stop() 同理：召唤动画结束后若下一招是同样用召唤动画的炸弹齐射，
			// 需要留出 2 刻间隔让客户端收到至少 1 刻非 SUMMON 状态，AnimationState 才会 stop 并在下次 start 时重播
			VoidGolemEntity.this.salvoCool = 2;
			VoidGolemEntity.this.resetToIdle();
		}

		@Override
		public void tick() {
			VoidGolemEntity.this.getNavigation().stop();
			LivingEntity target = VoidGolemEntity.this.getTarget();
			if (target != null) {
				VoidGolemEntity.this.getLookControl().setLookAt(target, 360.0F, 90.0F);
			}
			--VoidGolemEntity.this.summonTick;
			// 咆哮点：与 grave_golem 一致（技能开始后 36 刻），配合召唤动画的吼叫帧
			if (VoidGolemEntity.this.summonTick == (int) (SUMMON_SECONDS * 20.0F) - 36) {
				VoidGolemEntity.this.playSound(ModSounds.GRAVE_GOLEM_ROAR.get(), 2.0F, 1.0F);
				VoidGolemEntity.this.gameEvent(GameEvent.ENTITY_ROAR, VoidGolemEntity.this);
			}
			// 召唤动画播放到第 50 刻时：血量低于一半且 50% 掷骰成功 → 改发炸弹齐射（动画相同，无需切换 Goal）；
			// 否则一次性召唤 10~12 个 VoidShock（垂直上偏 3~6 格、水平偏移 2~6 格）
			if (VoidGolemEntity.this.summonTick == (int) (SUMMON_SECONDS * 20.0F) - 50) {
				if (target != null && VoidGolemEntity.this.getHealth() / VoidGolemEntity.this.getMaxHealth() < 0.5F
						&& VoidGolemEntity.this.getRandom().nextFloat() <= 0.5F) {
					VoidGolemEntity.this.fireVoidShockBombs(target);
					VoidGolemEntity.this.summonBombWave2 = true; // 第 60 刻的第二波沿用本次决策
				} else {
					int count = 10 + VoidGolemEntity.this.getRandom().nextInt(3);
					for (int i = 0; i < count && target != null; i++) {
						VoidGolemEntity.this.spawnVoidShock(target);
					}
				}
			}
			// 第二波炸弹：首波后 10 刻再射两发（仅当第 50 刻掷中的是炸弹齐射，且此刻血量仍低于一半）
			if (VoidGolemEntity.this.summonTick == (int) (SUMMON_SECONDS * 20.0F) - 60
					&& VoidGolemEntity.this.summonBombWave2 && target != null
					&& VoidGolemEntity.this.getHealth() / VoidGolemEntity.this.getMaxHealth() < 0.5F) {
				VoidGolemEntity.this.fireVoidShockBombs(target);
				VoidGolemEntity.this.summonBombWave2 = false;
			}
		}

		@Override
		public boolean requiresUpdateEveryTick() {
			return true;
		}
	}

	/** 以自身坐标为中心召唤一个 VoidShock：垂直向上偏移 3~6 格，水平 x/z 各偏移 2~6 格（方向随机），悬停 5 刻后开始追踪 */
	private void spawnVoidShock(LivingEntity target) {
		double ox = (2.0D + this.getRandom().nextDouble() * 4.0D) * (this.getRandom().nextBoolean() ? 1.0D : -1.0D);
		double oz = (2.0D + this.getRandom().nextDouble() * 4.0D) * (this.getRandom().nextBoolean() ? 1.0D : -1.0D);
		double oy = 3.0D + this.getRandom().nextDouble() * 3.0D;
		VoidShock shock = new VoidShock(this, target, this.level());
		shock.setPos(this.getX() + ox, this.getY() + oy, this.getZ() + oz);
		shock.setPower(Vec3.ZERO, 5);
		this.level().addFreshEntity(shock);
		if (this.level() instanceof ServerLevel serverLevel) {
			serverLevel.sendParticles(ParticleTypes.PORTAL, shock.getX(), shock.getY() + 0.5, shock.getZ(), 8, 0.2, 0.4, 0.2, 0.05);
		}
	}

	// ==================== 招式 3：发射（普通齐射 / 炸弹齐射）====================
	class RangedGoal extends Goal {
		@Nullable
		private LivingEntity target;
		private int attackTime = 0;
		private boolean bombMode = false;

		public RangedGoal() {
			this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
		}

		@Override
		public boolean canUse() {
			LivingEntity living = VoidGolemEntity.this.getTarget();
			if (living == null || !living.isAlive()) {
				return false;
			}
			if (VoidGolemEntity.this.isMeleeAttacking() || VoidGolemEntity.this.isSummoning() || VoidGolemEntity.this.isShooting()
					|| VoidGolemEntity.this.salvoCool > 0) {
				return false;
			}
			// 射击窗口：8~32 格；超过 32 格不再射击，由追击 Goal 负责靠近（索敌半径 48）
			if (VoidGolemEntity.this.distanceTo(living) <= 8.0D || VoidGolemEntity.this.distanceTo(living) > 32.0D
					|| !VoidGolemEntity.this.hasLineOfSight(living)) {
				return false;
			}
			// 炸弹模式：距目标超过 26 格（血量低时的炸弹替换在召唤流程内部处理，与此无关）
			this.bombMode = VoidGolemEntity.this.shouldBombSalvo(living);
			this.target = living;
			return true;
		}

		@Override
		public boolean canContinueToUse() {
			if (this.target == null || !this.target.isAlive()) {
				return false;
			}
			return this.bombMode ? this.attackTime < BOMB_END : this.attackTime < SHOOT_END;
		}

		@Override
		public void start() {
			VoidGolemEntity.this.setShooting(true);
			if (this.target != null) {
				VoidGolemEntity.this.getLookControl().setLookAt(this.target, 360.0F, 90.0F);
			}
		}

		@Override
		public void stop() {
			// 2 刻间隔：保证客户端至少收到 1 刻的 idle 状态，AnimationState 才会 stop 并在下次齐射时重新播
			VoidGolemEntity.this.salvoCool = 2;
			VoidGolemEntity.this.setShooting(false);
			VoidGolemEntity.this.resetToIdle();
			this.target = null;
			this.attackTime = 0;
		}

		@Override
		public void tick() {
			if (this.target != null) {
				VoidGolemEntity.this.getLookControl().setLookAt(this.target, 360.0F, 90.0F);
			}
			VoidGolemEntity.this.getNavigation().stop();
			++this.attackTime;
			if (this.attackTime == 1) {
				// 炸弹齐射使用召唤动画；普通齐射使用发射动画
				VoidGolemEntity.this.setAnimationState(this.bombMode ? ANIM_SUMMON : ANIM_SHOOT);
			}
			if (this.bombMode) {
				// 炸弹齐射：动画开始播放后第 50 刻首发，第 60 刻（首波后 10 刻）再射一波
				if (this.attackTime == BOMB_DELAY) {
					VoidGolemEntity.this.fireVoidShockBombs(this.target);
				}
				if (this.attackTime == BOMB_DELAY + 10
						&& VoidGolemEntity.this.getHealth() / VoidGolemEntity.this.getMaxHealth() < 0.5F) {
					VoidGolemEntity.this.fireVoidShockBombs(this.target);
				}
			} else {
				// 每次齐射附带 4~5 发 ender_goo，与首批 snareling_shot 同刻齐发
				if (this.attackTime == SHOOT_START) {
					VoidGolemEntity.this.fireEndGooSalvo(this.target);
				}
				// 4 波齐射：第 10 刻起每 3 刻一波（10/13/16/19），波内 3 发 snareling_shot 同刻齐发（重复执行），共 12 发，全部在 24 刻动画内
				if (this.attackTime >= SHOOT_START && this.attackTime <= SHOOT_START + 9 && (this.attackTime - SHOOT_START) % 3 == 0) {
					for (int i = 0; i < 3; i++) {
						VoidGolemEntity.this.fireSnarelingShot(this.target);
					}
				}
			}
		}

		@Override
		public boolean requiresUpdateEveryTick() {
			return true;
		}
	}

	/** 炸弹齐射判定：距目标超过 26 格时使用（射击窗口上限 32 格）；血量替换逻辑在 SummonGoal.tick 动画第 50 刻掷骰 */
	private boolean shouldBombSalvo(LivingEntity target) {
		return this.distanceTo(target) > 26.0D;
	}

	/** 普通齐射：发射 1 发原版 goety:snareling_shot（偏左 1.5 格，原 grave_golem 为偏右），初速 2（受原版重力，轨迹为抛物线） */
	private void fireSnarelingShot(LivingEntity target) {
		Vec3 forward = this.getViewVector(1.0F);
		Vec3 left = this.calculateViewVector(0.0F, this.getYRot() - 90.0F);
		double leftOffset = 2.0D;
		double forwardOffset = 2.0D;
		double sx = this.getX() + left.x * leftOffset + forward.x * forwardOffset;
		double sy = this.getY(0.65D);
		double sz = this.getZ() + left.z * leftOffset + forward.z * forwardOffset;
		SnarelingShot shot = new SnarelingShot(this, this.level()); // 构造器自带 setOwner
		double d1 = target.getX() - sx;
		double d2 = target.getY(0.5D) - sy;
		double d3 = target.getZ() - sz;
		shot.setPos(sx, sy, sz);
		shot.shoot(d1, d2, d3, 2.0F, 2.0F);
		this.level().addFreshEntity(shot);
		this.playSound(ModSounds.GRAVE_GOLEM_BLAST.get(), 1.0F, 1.0F);
	}

	/** 附带齐射：同刻发射 4~5 发 goety:ender_goo（末影粘液弹），弹道同 snareling_shot 的发射位置 */
	private void fireEndGooSalvo(LivingEntity target) {
		Vec3 forward = this.getViewVector(1.0F);
		Vec3 left = this.calculateViewVector(0.0F, this.getYRot() - 90.0F);
		int count = 4 + this.getRandom().nextInt(2);
		for (int i = 0; i < count; i++) {
			double sx = this.getX() + left.x * 2.0D + forward.x * 2.0D;
			double sy = this.getY(0.65D);
			double sz = this.getZ() + left.z * 2.0D + forward.z * 2.0D;
			// 构造器末尾三个 double 是初始 power，会被 shoot() 覆盖，传 0 即可
			EnderGoo goo = new EnderGoo(this, 0.0D, 0.0D, 0.0D, this.level());
			goo.setPos(sx, sy, sz);
			double d1 = target.getX() - sx;
			double d2 = target.getY(0.5D) - sy;
			double d3 = target.getZ() - sz;
			goo.shoot(d1, d2, d3, 1.5F, 2.0F);
			this.level().addFreshEntity(goo);
		}
		this.playSound(ModSounds.GRAVE_GOLEM_BLAST.get(), 1.0F, 1.0F);
	}

	/** 炸弹齐射单波：从（前方 2 格、上方 4 格）的左右各偏 0.5 格各发射一枚 VoidShockBomb，瞄准目标 */
	private void fireVoidShockBombs(LivingEntity target) {
		Vec3 forward = this.calculateViewVector(0.0F, this.getYRot());
		Vec3 left = this.calculateViewVector(0.0F, this.getYRot() - 90.0F);
		for (int side = -1; side <= 1; side += 2) { // -1/+1 两发：左右各偏 0.5 格
			double sx = this.getX() + forward.x * 2.0D + left.x * 0.5D * side;
			double sy = this.getY() + 4.0D;
			double sz = this.getZ() + forward.z * 2.0D + left.z * 0.5D * side;
			VoidShockBomb bomb = new VoidShockBomb(this, this.level());
			bomb.setPos(sx, sy, sz);
			double d1 = target.getX() - sx;
			double d2 = target.getEyeY() - sy;
			double d3 = target.getZ() - sz;
			bomb.shoot(d1, d2, d3, 1.0F, 0.5F);
			this.level().addFreshEntity(bomb);
		}
		this.playSound(ModSounds.GRAVE_GOLEM_ROAR.get(), 2.0F, 1.0F);
	}

	// ==================== 每刻驱动：动画槽位 / 发光 / Boss 条 ====================
	@Override
	public void tick() {
		super.tick();
		if (this.isDeadOrDying()) {
			this.setYRot(this.deathRotation);
			this.setYBodyRot(this.deathRotation);
		}
		if (this.level().isClientSide()) {
			// 槽位↔动画绑定见类顶部注释（与渲染器 AnimatedModel 一致）；animateWhen 会在条件翻转时自动 start/stop
			// 行走动画不再用 AnimationState 驱动，改由模型侧 animateWalk(limbSwing/limbSwingAmount) 驱动（grave_golem 同款）
			this.animationState0.animateWhen(!this.walkAnimation.isMoving() && this.isCurrentAnimation(ANIM_IDLE), this.tickCount);
			this.animationState2.animateWhen(this.isCurrentAnimation(ANIM_ATTACK), this.tickCount);
			this.animationState3.animateWhen(this.isCurrentAnimation(ANIM_SUMMON), this.tickCount);
			this.animationState4.animateWhen(this.isCurrentAnimation(ANIM_ACTIVATE), this.tickCount);
			this.animationState5.animateWhen(this.isCurrentAnimation(ANIM_SHOOT), this.tickCount);
			this.animationState6.animateWhen(this.isCurrentAnimation(ANIM_DEATH), this.tickCount);
			// 发光图层：技能期间全亮，其余每刻衰减 0.05（约 1 秒淡出）
			this.getGlow = Mth.clamp(this.getGlow - 0.05F, 0.0F, 1.0F);
			if (this.isMeleeAttacking() || this.isSummoning() || this.isShooting()) {
				this.getGlow = 1.0F;
			}
		}
		if (!this.level().isClientSide()) {
			// Goety 小 boss 条：update 负责按视线增量添加玩家，进度每刻刷新
			if (this.tickCount % 5 == 0) {
				this.bossInfo.update();
			}
			this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
			if (this.summonCool > 0) {
				--this.summonCool;
			}
			if (this.salvoCool > 0) {
				--this.salvoCool;
			}
			if (this.smashCool > 0) {
				--this.smashCool;
			}
		}
	}

	// ==================== Goety 小 boss 条 ====================
	@Override
	public void startSeenByPlayer(ServerPlayer player) {
		super.startSeenByPlayer(player);
		this.bossInfo.addPlayer(player);
	}

	@Override
	public void stopSeenByPlayer(ServerPlayer player) {
		super.stopSeenByPlayer(player);
		this.bossInfo.removePlayer(player);
	}

	@Override
	public void readAdditionalSaveData(CompoundTag pCompound) {
		super.readAdditionalSaveData(pCompound);
		if (this.hasCustomName()) {
			this.bossInfo.setName(this.getDisplayName());
		}
	}

	// ==================== 死亡（复刻 GraveGolem：无侧倒 + 5 秒死亡动画）====================
	@Override
	public void die(DamageSource source) {
		this.setAnimationState(ANIM_DEATH);
		this.deathRotation = this.getYRot();
		super.die(source);
	}

	@Override
	protected void tickDeath() {
		// 只递增遮蔽字段 deathTime；原版 LivingEntity.deathTime 恒为 0，
		// 原版侧倒分支永不执行，尸体也不会在 20 刻被强制移除。
		++this.deathTime;
		if (this.deathTime >= 100) { // 5 秒后移除
			this.remove(RemovalReason.KILLED);
		}
		this.hurtTime = 1;
		this.setYRot(this.deathRotation);
		this.setYBodyRot(this.deathRotation);
	}

	// ==================== 其余保留 MCreator 生成内容 ====================
	@Override
	public MobType getMobType() {
		return MobType.UNDEFINED;
	}

	// ==================== 伤害免疫 ====================
	/** 火焰完全免疫：岩浆/火方块/燃烧状态不再造成伤害 */
	@Override
	public boolean fireImmune() {
		return true;
	}

	@Override
	public boolean canBeCollidedWith() {
		return true; // MCreator「启用边框」同款：碰撞箱实心化（船/潜影贝机制），实体可被推动
	}

	@Override
	public boolean hurt(DamageSource source, float amount) {
		// 兜底：任何火焰类与摔落类伤害源一律无效
		if (source.is(DamageTypeTags.IS_FIRE) || source.is(DamageTypeTags.IS_FALL)) {
			return false;
		}
		return super.hurt(source, amount);
	}

	@Override
	public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
		return false; // 摔落伤害免疫
	}

	/** 免疫 goety:void_touched 效果 */
	@Override
	public boolean canBeAffected(MobEffectInstance effectInstance) {
		if (effectInstance.getEffect() == GoetyEffects.VOID_TOUCHED.get()) {
			return false;
		}
		return super.canBeAffected(effectInstance);
	}

	@Nullable
	@Override
	protected SoundEvent getAmbientSound() {
		return ModSounds.GRAVE_GOLEM_AMBIENT.get();
	}

	@Nullable
	@Override
	protected SoundEvent getHurtSound(DamageSource ds) {
		return ModSounds.GRAVE_GOLEM_HURT.get();
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState state) {
		this.playSound(ModSounds.GRAVE_GOLEM_STEP.get());
	}

	@Nullable
	@Override
	protected SoundEvent getDeathSound() {
		return ModSounds.GRAVE_GOLEM_DEATH.get();
	}

	public static void init() {
		SpawnPlacements.register(GoetyUniqueModEntities.VOID_GOLEM.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				(entityType, world, reason, pos, random) -> (world.getDifficulty() != Difficulty.PEACEFUL && Monster.isDarkEnoughToSpawn(world, pos, random) && Mob.checkMobSpawnRules(entityType, world, reason, pos, random)));
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.2);
		builder = builder.add(Attributes.MAX_HEALTH, 200);
		builder = builder.add(Attributes.ARMOR, 16);
		// 击退抗性：该属性有效上限是 1.0（1.0 = 完全免疫击退）。
		// 填 10 会让原版 knockback 公式乘上 (1-10)=-9，击退反转为"朝攻击者飞过去"，所以这里取上限 1.0
		builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 20);
		builder = builder.add(Attributes.FOLLOW_RANGE, 48);
		return builder;
	}
}
