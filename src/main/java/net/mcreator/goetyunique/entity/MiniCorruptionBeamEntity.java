
package net.mcreator.goetyunique.entity;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.RandomSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import net.mcreator.goetyunique.init.GoetyUniqueModEntities;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public class MiniCorruptionBeamEntity extends AbstractArrow implements ItemSupplier {
	public static final ItemStack PROJECTILE_ITEM = new ItemStack(Blocks.PURPLE_STAINED_GLASS_PANE);

	/** 光束判定长度（格）：每刻沿自身朝向扫描这么远 */
	private static final double BEAM_RANGE = 24.0D;
	/** 存活刻数：到点自动清除 */
	private static final int LIFE_TICKS = 5;
	/** 每刻每目标伤害（生成时若传入有效 baseDamage，则优先使用传入值） */
	private static final float BEAM_DAMAGE = 10.0F;

	public MiniCorruptionBeamEntity(PlayMessages.SpawnEntity packet, Level world) {
		super(GoetyUniqueModEntities.MINI_CORRUPTION_BEAM.get(), world);
	}

	public MiniCorruptionBeamEntity(EntityType<? extends MiniCorruptionBeamEntity> type, Level world) {
		super(type, world);
	}

	public MiniCorruptionBeamEntity(EntityType<? extends MiniCorruptionBeamEntity> type, double x, double y, double z, Level world) {
		super(type, x, y, z, world);
	}

	public MiniCorruptionBeamEntity(EntityType<? extends MiniCorruptionBeamEntity> type, LivingEntity entity, Level world) {
		super(type, entity, world);
	}

	@Override
	public Packet<ClientGamePacketListener> getAddEntityPacket() {
		return NetworkHooks.getEntitySpawningPacket(this);
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public ItemStack getItem() {
		return PROJECTILE_ITEM;
	}

	@Override
	protected ItemStack getPickupItem() {
		return PROJECTILE_ITEM;
	}

	@Override
	protected void doPostHurtEffects(LivingEntity entity) {
		super.doPostHurtEffects(entity);
		entity.setArrowCount(entity.getArrowCount() - 1);
	}

	@Override
	public void tick() {
		// 到点清除（tickCount 由 super.tick() 内部自增，首刻为 0，因此正好存活 LIFE_TICKS 刻）
		if (this.tickCount >= LIFE_TICKS) {
			this.discard();
			return;
		}
		// 必须在 super.tick() 之前关重力：原版箭矢每刻会自己扣 0.05，远大于 0.01 的初速
		this.setNoGravity(true);
		super.tick();
		if (this.inGround) {
			this.discard();
			return;
		}
		// 伤害只在服务端算，客户端由 super.tick() 的位置同步负责表现
		if (!this.level().isClientSide()) {
			this.beamTick();
		}
	}

	/** 每刻的核心逻辑：沿自身朝向扫描 16 格，遇到第一个方块即截断并出粒子；线段上的所有活体穿透伤害 */
	private void beamTick() {
		Vec3 delta = this.getDeltaMovement();
		// 优先用速度方向（shoot() 里已按朝向写入），速度退化时回落到实体注视方向
		Vec3 dir = delta.lengthSqr() > 1.0E-6D ? delta.normalize() : this.getViewVector(1.0F).normalize();
		Vec3 start = this.position();
		Vec3 end = start.add(dir.scale(BEAM_RANGE));

		// 1) 方块截断：撞到方块就把光束截短到撞击点，并在方块表面撒魔法（女巫）粒子
		BlockHitResult blockHit = this.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
		if (blockHit.getType() != HitResult.Type.MISS) {
			end = blockHit.getLocation();
			if (this.level() instanceof ServerLevel serverLevel) {
				serverLevel.sendParticles(ParticleTypes.WITCH, end.x, end.y, end.z, 8, 0.15D, 0.15D, 0.15D, 0.0D);
			}
		}

		// 实体穿透：截断后线段上的所有活体目标都吃一次伤害（腐化聚晶同款）
		AABB searchBox = this.getBoundingBox().expandTowards(end.subtract(start)).inflate(1.0D);
		List<Entity> targets = new ArrayList<>(this.level().getEntities(this, searchBox, this::canBeamHit));
		targets.sort(Comparator.comparingDouble(e -> e.distanceToSqr(start)));
		for (Entity entity : targets) {
			// 与线段相交才打；起点已在碰撞箱内的也算命中（贴脸目标）
			AABB hitBox = entity.getBoundingBox().inflate(0.3D);
			if (entity instanceof LivingEntity target && (hitBox.contains(start) || hitBox.clip(start, end).isPresent())) {
				this.hitTarget(target);
			}
		}
	}

	/** 可被光束命中的目标：活着的活体、非旁观、且不是发射者自己 */
	private boolean canBeamHit(Entity entity) {
		if (!(entity instanceof LivingEntity)) {
			return false;
		}
		if (!entity.isAlive() || entity.isSpectator()) {
			return false;
		}
		Entity owner = this.getOwner();
		return owner == null || entity != owner;
	}

	/** 结算一次魔法伤害：causing = 发射者，direct = 光束本身；清掉目标无敌帧以便每刻都能打中 */
	private void hitTarget(LivingEntity target) {
		DamageSource source = this.damageSources().indirectMagic(this, this.getOwner());
		float damage = this.getBaseDamage() > 0.0D ? (float) this.getBaseDamage() : BEAM_DAMAGE;
		target.invulnerableTime = 0;
		target.hurt(source, damage);
	}

	public static MiniCorruptionBeamEntity shoot(Level world, LivingEntity entity, RandomSource source) {
		return shoot(world, entity, source, 1f, 5, 5);
	}

	public static MiniCorruptionBeamEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
		return shoot(world, entity, source, pullingPower * 1f, 5, 5);
	}

	public static MiniCorruptionBeamEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
		MiniCorruptionBeamEntity entityarrow = new MiniCorruptionBeamEntity(GoetyUniqueModEntities.MINI_CORRUPTION_BEAM.get(), entity, world);
		entityarrow.shoot(entity.getViewVector(1).x, entity.getViewVector(1).y, entity.getViewVector(1).z, power * 2, 0);
		entityarrow.setSilent(true);
		entityarrow.setCritArrow(false);
		entityarrow.setBaseDamage(damage);
		entityarrow.setKnockback(knockback);
		world.addFreshEntity(entityarrow);
		world.playSound(null, entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("goety_unique:entity.minicorruptionbeam.shoot")), SoundSource.PLAYERS, 1,
				1f / (random.nextFloat() * 0.5f + 1) + (power / 2));
		return entityarrow;
	}

	public static MiniCorruptionBeamEntity shoot(LivingEntity entity, LivingEntity target) {
		MiniCorruptionBeamEntity entityarrow = new MiniCorruptionBeamEntity(GoetyUniqueModEntities.MINI_CORRUPTION_BEAM.get(), entity, entity.level());
		double dx = target.getX() - entity.getX();
		double dy = target.getY() + target.getEyeHeight() - 1.1;
		double dz = target.getZ() - entity.getZ();
		entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * 0.2F, dz, 1f * 2, 12.0F);
		entityarrow.setSilent(true);
		entityarrow.setBaseDamage(5);
		entityarrow.setKnockback(5);
		entityarrow.setCritArrow(false);
		entity.level().addFreshEntity(entityarrow);
		entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("goety_unique:entity.minicorruptionbeam.shoot")), SoundSource.PLAYERS, 1,
				1f / (RandomSource.create().nextFloat() * 0.5f + 1));
		return entityarrow;
	}
}
