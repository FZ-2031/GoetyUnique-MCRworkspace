package net.mcreator.goetyunique.entity;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.network.NetworkHooks;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;
import javax.annotation.Nullable;
import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.minecraft.sounds.SoundEvents;




public class HauntedHorseArmorEntity extends Horse {
	public HauntedHorseArmorEntity(PlayMessages.SpawnEntity packet, Level world) {
		this(GoetyUniqueModEntities.HAUNTED_HORSE_ARMOR.get(), world);
	}

	public HauntedHorseArmorEntity(EntityType<HauntedHorseArmorEntity> type, Level world) {
		super(type, world);
		setMaxUpStep(1.0f);   // 与原版马一致（原版 AbstractHorse 构造器即 setMaxUpStep(1.0F)）
		xpReward = 0;
		setNoAi(false);
		setPersistenceRequired();
	}

	@Override
	public Packet<ClientGamePacketListener> getAddEntityPacket() {
		return NetworkHooks.getEntitySpawningPacket(this);
	}

	// ===== AI：骷髅马基础 + 被缠魂甲胄骑乘时由骑手驱动 =====
	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(2, new RiderControlGoal());
	}

	/**
	 * 骑手控制目标：缠魂甲胄骑乘且锁定目标时，马替骑手导航追击/停下，
	 * 行为与原版骷髅陷阱马的骑手控制一致。
	 * 本 Goal 不声明 flags，因此不会被原版对载具 MOVE/LOOK 标志的屏蔽拦下。
	 */
	class RiderControlGoal extends Goal {
		private int recalcCooldown;

		@Override
		public boolean canUse() {
			return !HauntedHorseArmorEntity.this.level().isClientSide()
					&& HauntedHorseArmorEntity.this.getControllingPassenger() instanceof Mob rider
					&& rider.getTarget() != null;
		}

		@Override
		public boolean canContinueToUse() {
			return canUse();
		}

		@Override
		public void stop() {
			HauntedHorseArmorEntity.this.getNavigation().stop();
			this.recalcCooldown = 0;
		}

		@Override
		public void tick() {
			// canUse 通过后骑手可能已下马/死亡（GoalSelector 先收集目标再逐个 tick，中间有空档），必须再判空
			if (!(HauntedHorseArmorEntity.this.getControllingPassenger() instanceof Mob rider))
				return;
			LivingEntity target = rider.getTarget();
			if (target == null)
				return;
			HauntedHorseArmorEntity.this.getLookControl().setLookAt(target, 30.0F, 30.0F);
			double distSq = HauntedHorseArmorEntity.this.distanceToSqr(target);
			if (distSq > 36.0D) {                       // 距离 > 6 格：追击
				if (--this.recalcCooldown <= 0) {
					this.recalcCooldown = 10;
					HauntedHorseArmorEntity.this.getNavigation().moveTo(target, 1.0D);
				}
			} else if (distSq < 16.0D                   // 距离 < 4 格：停下让骑手输出
					|| HauntedHorseArmorEntity.this.getNavigation().isDone()) {
				HauntedHorseArmorEntity.this.getNavigation().stop();
			}
		}
	}

	@Override
	protected void addBehaviourGoals() {
	}

	@Override
	protected float getWaterSlowDown() {
		return 0.96F;
	}

	@Override
	public MobType getMobType() {
		return MobType.UNDEAD;
	}

	@Override
	public boolean removeWhenFarAway(double distanceToClosestPlayer) {
		return false;
	}

	@Override
	public double getMyRidingOffset() {
		return -0.35D;
	}

	// ===== 音效与缠魂甲胄一致 =====
	private SoundEvent goetySound(String path) {
		SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety:" + path));
		return sound != null ? sound : SoundEvents.EMPTY;
	}

	@Override
	public SoundEvent getAmbientSound() {
		return goetySound("haunted_armor_ambient");
	}

	@Override
	public SoundEvent getHurtSound(DamageSource ds) {
		return goetySound("haunted_armor_hurt");
	}

	@Override
	public SoundEvent getDeathSound() {
		return goetySound("haunted_armor_death");
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState block) {
		this.playSound(goetySound("haunted_armor_step"), 0.15F, 1.0F);
	}

	@Override
	public InteractionResult mobInteract(Player sourceentity, InteractionHand hand) {
		// 有骑手（缠魂甲胄）时禁止驯服/骑乘交互
		if (!this.getPassengers().isEmpty()) {
			return super.mobInteract(sourceentity, hand);
		}
		ItemStack itemstack = sourceentity.getItemInHand(hand);
		// 手持 goety:ectoplasm 治疗（未满血时消耗 1 个，恢复 2 颗心）
		if (itemstack.is(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("goety:ectoplasm")))
				&& this.getHealth() < this.getMaxHealth()) {
			if (!sourceentity.getAbilities().instabuild) {
				itemstack.shrink(1);
			}
			this.heal(4.0F);
			if (this.level() instanceof ServerLevel _level)
				_level.broadcastEntityEvent(this, (byte) 7);   // 爱心粒子提示
			return InteractionResult.sidedSuccess(this.level().isClientSide());
		}
		// 未驯服：直接驯服（与原版陷阱骷髅马一致）
		if (!this.isTamed()) {
			this.setTamed(true);
			this.setOwnerUUID(sourceentity.getUUID());
			if (this.level() instanceof ServerLevel _level)
				_level.broadcastEntityEvent(this, (byte) 7);   // 驯服爱心粒子
		}
		// 其余交给原版逻辑（与原版骷髅马一致）：
		// 潜行右键 → 打开马背包（放入马鞍）；普通右键 → 骑乘；手持马铠右键 → 直接装备
		return super.mobInteract(sourceentity, hand);
	}

	@Override
	public boolean hurt(DamageSource damagesource, float amount) {
		if (damagesource.getDirectEntity() instanceof ThrownPotion || damagesource.getDirectEntity() instanceof AreaEffectCloud)
			return false;
		return super.hurt(damagesource, amount);
	}

	// ===== 免疫任何状态效果 =====
	@Override
	public boolean canBeAffected(MobEffectInstance effectinstance) {
		return false;
	}

	// ===== 每刻：客户端烟雾粒子 + 服务端补装马铠 + 陷阱检测 =====
	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			for (int i = 0; i < 2; i++) {
				this.level().addParticle(ParticleTypes.SMOKE, this.getRandomX(0.5D),
						this.getRandomY(), this.getRandomZ(0.5D), 0.0D, 0.0D, 0.0D);
			}
		} else {
			// /summon 不会调用 finalizeSpawn（1.20.1），前几刻检查马铠槽为空就补装
			if (this.tickCount < 5 && this.inventory.getItem(1).isEmpty()) {
				this.inventory.setItem(1, new ItemStack(ForgeRegistries.ITEMS.getValue(
						ResourceLocation.parse("goety_unique:cursed_horse_armor"))));
			}
			// 陷阱检测
			if (this.getPersistentData().getBoolean("SkeletonTrap")
					&& this.level().getNearestPlayer(this, 8.0D) != null) {
				this.triggerTrap();
			}
			

		}
	}

	// ===== 陷阱触发 =====
	private void triggerTrap() {
		this.getPersistentData().putBoolean("SkeletonTrap", false);   // 1. 立刻改回 false
		ServerLevel serverlevel = (ServerLevel) this.level();

		this.spawnTrapRider(serverlevel, this);
// 2. 缠魂甲胄骑上自己

		for (int i = 0; i < 3; i++) {                                 // 3. 再生成 3 对 马+骑手
			HauntedHorseArmorEntity horse = (HauntedHorseArmorEntity) this.getType().create(serverlevel);
			if (horse != null) {
				double dx = this.getX() + (serverlevel.random.nextDouble() - 0.5D) * 16.0D;
				double dz = this.getZ() + (serverlevel.random.nextDouble() - 0.5D) * 16.0D;
				BlockPos pos = serverlevel.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
						BlockPos.containing(dx, this.getY(), dz));
				horse.moveTo(pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, this.getYRot(), 0.0F);
				horse.finalizeSpawn(serverlevel, serverlevel.getCurrentDifficultyAt(horse.blockPosition()),
						MobSpawnType.NATURAL, null, null);
				serverlevel.addFreshEntity(horse);
				this.spawnTrapRider(serverlevel, horse);
			}
		}


		// 4. 只有效果的闪电
		LightningBolt lightningbolt = EntityType.LIGHTNING_BOLT.create(serverlevel);
		if (lightningbolt != null) {
			lightningbolt.moveTo(this.getX(), this.getY(), this.getZ());
			lightningbolt.setVisualOnly(true);
			serverlevel.addFreshEntity(lightningbolt);
		}
	}

	private void spawnTrapRider(ServerLevel serverlevel, LivingEntity vehicle) {
		Entity entity = ForgeRegistries.ENTITY_TYPES.getValue(ResourceLocation.parse("goety:haunted_armor")).create(serverlevel);
		if (entity instanceof Mob mob) {
			mob.absMoveTo(vehicle.getX(), vehicle.getY(), vehicle.getZ(), vehicle.getYRot(), 0.0F);
			mob.finalizeSpawn(serverlevel, serverlevel.getCurrentDifficultyAt(mob.blockPosition()),
					MobSpawnType.NATURAL, null, null);
			mob.setItemSlot(EquipmentSlot.HEAD, this.trapItem("goety", "cursed_knight_helmet"));
			mob.setItemSlot(EquipmentSlot.CHEST, this.trapItem("goety_unique", "cursed_ranger_chestplate"));
			mob.setItemSlot(EquipmentSlot.LEGS, this.trapItem("goety", "cursed_knight_leggings"));
			mob.setItemSlot(EquipmentSlot.FEET, this.trapItem("goety", "cursed_knight_boots"));
			mob.setItemSlot(EquipmentSlot.MAINHAND, serverlevel.random.nextBoolean()
					? this.trapItem("goety_unique", "power_bow")
					: this.trapItem("goety_unique", "close_ranger"));
			mob.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY);   // 清掉 finalizeSpawn 给的盾牌
						this.enchantGear(mob, serverlevel);              // 按难度给全套装备随机附魔
			if (this.getPersistentData().getBoolean("TrapBossbars")) {
				net.mcreator.goetyunique.MinibossBarHandler.register(mob);   // 小 boss 条：仅当主马 NBT "TrapBossbars" 为真
			}
					if (vehicle == this && this.getPersistentData().getBoolean("TrapMusic")) {
				mob.getPersistentData().putString("GUBossMusicTheme", "goety:ender_keeper_theme");
				mob.getPersistentData().putFloat("GUBossMusicVolume", 2.0F);
			}


			mob.startRiding(vehicle, true);                  // 先骑乘（force）
                // 先骑乘（force）
           serverlevel.addFreshEntity(mob);                           // 后入世界，与原版陷阱逻辑一致
		}
	}

	/**
	 * 按世界难度给一件生物的全部装备随机附魔（走原版附魔台公式）：
	 * 简单 = 附魔威力 0~10，普通 = 10~20，困难 = 20~30。
	 * 威力只决定附魔强度预算：原版公式会按物品附魔亲和度换算成正常等级的附魔
	 * （如保护 IV、锋利 V），威力 0 或太低时可能一件附魔都摇不出来，与附魔台行为一致。
	 */
	private void enchantGear(Mob mob, ServerLevel level) {
		int min, max;
		switch (level.getDifficulty()) {
			case HARD:
				min = 20;
				max = 30;
				break;
			case NORMAL:
				min = 10;
				max = 20;
				break;
			default:            // EASY（以及 PEACEFUL 走 default，peaceful 下怪基本不会触发）
				min = 0;
				max = 10;
		}
		EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST,
				EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND};
		for (EquipmentSlot slot : slots) {
			ItemStack stack = mob.getItemBySlot(slot);
			if (stack.isEmpty())
				continue;
			int power = min + level.random.nextInt(max - min + 1);
			// 原版附魔公式：按威力预算选出附魔（自动过滤冲突项、等级不超过附魔自身上限），
			// 非书本直接在原物品上写入；allowTreasures=false 与附魔台一致（不出宝藏类附魔）
			EnchantmentHelper.enchantItem(level.random, stack, power, false);
		}
	}
		


	private ItemStack trapItem(String namespace, String path) {
		return new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(namespace + ":" + path)));
	}

	// ===== 陷阱状态随存档保留 =====
		@Override
	public void addAdditionalSaveData(CompoundTag tag) {
		super.addAdditionalSaveData(tag);
		tag.putBoolean("SkeletonTrap", this.getPersistentData().getBoolean("SkeletonTrap"));
		tag.putBoolean("TrapMusic", this.getPersistentData().getBoolean("TrapMusic"));
		tag.putBoolean("TrapBossbars", this.getPersistentData().getBoolean("TrapBossbars"));   // ← 新增
	}

	@Override
	public void readAdditionalSaveData(CompoundTag tag) {
		super.readAdditionalSaveData(tag);
		this.getPersistentData().putBoolean("SkeletonTrap", tag.getBoolean("SkeletonTrap"));
		this.getPersistentData().putBoolean("TrapMusic", tag.getBoolean("TrapMusic"));
		this.getPersistentData().putBoolean("TrapBossbars", tag.getBoolean("TrapBossbars"));   // ← 新增
	}

	// ===== 永无幼年 + 生成即装备诅咒马铠 =====
	@Override
	public boolean canBreed() {
		return false;
	}

	@Nullable
	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
		return null;
	}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor serverlevel, DifficultyInstance difficulty,
			MobSpawnType spawntype, @Nullable SpawnGroupData groupData, @Nullable CompoundTag tag) {
		SpawnGroupData data = super.finalizeSpawn(serverlevel, difficulty, spawntype, groupData, tag);
		this.setAge(0);
		if (!serverlevel.isClientSide()) {
			this.inventory.setItem(1, new ItemStack(
					ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("goety_unique:cursed_horse_armor"))));
		}
		return data;
	}

	@Override
	public void travel(Vec3 dir) {
		// AI 骑手（缠魂甲胄）控制：移动输入来自马自身导航（RiderControlGoal 驱动），与原版机制一致
		if (this.isVehicle() && !(this.getControllingPassenger() instanceof Player)) {
			this.setSpeed((float) this.getAttributeValue(Attributes.MOVEMENT_SPEED));
			super.travel(dir);
			return;
		}
		// 玩家骑乘且已装鞍：玩家完全控制（原版 travelRidden 链路，空格可蓄力跳跃）
		Entity entity = this.getPassengers().isEmpty() ? null : (Entity) this.getPassengers().get(0);
		if (this.isVehicle() && entity instanceof Player && this.isSaddled()) {
			this.setYRot(entity.getYRot());
			this.yRotO = this.getYRot();
			this.setXRot(entity.getXRot() * 0.5F);
			this.setRot(this.getYRot(), this.getXRot());
			this.yBodyRot = entity.getYRot();
			this.yHeadRot = entity.getYRot();
			if (entity instanceof LivingEntity passenger) {
				this.setSpeed((float) this.getAttributeValue(Attributes.MOVEMENT_SPEED));
				float forward = passenger.zza;
				float strafe = passenger.xxa;
				super.travel(new Vec3(strafe, 0, forward));
			}
			double d1 = this.getX() - this.xo;
			double d0 = this.getZ() - this.zo;
			float f1 = (float) Math.sqrt(d1 * d1 + d0 * d0) * 4;
			if (f1 > 1.0F)
				f1 = 1.0F;
			this.walkAnimation.setSpeed(this.walkAnimation.speed() + (f1 - this.walkAnimation.speed()) * 0.4F);
			this.walkAnimation.position(this.walkAnimation.position() + this.walkAnimation.speed());
			this.calculateEntityAnimation(true);
			return;
		}
		super.travel(dir);
	}

	public static void init() {
	}

	public static AttributeSupplier.Builder createAttributes() {
		AttributeSupplier.Builder builder = Mob.createMobAttributes();
		builder = builder.add(Attributes.MOVEMENT_SPEED, 0.2);
		builder = builder.add(Attributes.MAX_HEALTH, 20);
		builder = builder.add(Attributes.ARMOR, 20);
		builder = builder.add(Attributes.ATTACK_DAMAGE, 3);
		builder = builder.add(Attributes.FOLLOW_RANGE, 16);
		builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 3);
		builder = builder.add(Attributes.JUMP_STRENGTH, 0.5);
		return builder;
	}
}
