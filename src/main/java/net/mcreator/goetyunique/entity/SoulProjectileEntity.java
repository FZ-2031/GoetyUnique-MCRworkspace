package net.mcreator.goetyunique.entity;

import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.RandomSource;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.Packet;

import java.util.List;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEntities;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public class SoulProjectileEntity extends AbstractArrow implements ItemSupplier {
	public static final ItemStack PROJECTILE_ITEM = new ItemStack(GoetyUniqueModItems.SOUL_PROJECTILE_ICON.get());

	/** 存在超过这么多刻之后，开始持续追踪主人 */
	private static final int HOMING_DELAY = 40;
	/** 追踪速度（格/刻）：0.6 = 12 格/秒，快于玩家跑速，能追上 */
	private static final double HOMING_SPEED = 0.2D;
	/** 拾取判定：弹射物碰撞箱向四周膨胀这么多格后与玩家相交即视为拾取 */
	private static final double PICKUP_INFLATE = 0.5D;
	/** 吸收时回复的生命值 = 主人最大生命值 × 该比例（0.05 = 5%） */
	private static final float HEAL_RATIO = 0.1F;
	/** 拖尾粒子注册名，和 MCreator 里粒子元素的注册名一致即可 */
	private static final ResourceLocation TRAIL_PARTICLE = new ResourceLocation("goety_unique", "soul_trail");

	public SoulProjectileEntity(PlayMessages.SpawnEntity packet, Level world) {
		super(GoetyUniqueModEntities.SOUL_PROJECTILE.get(), world);
	}

	public SoulProjectileEntity(EntityType<? extends SoulProjectileEntity> type, Level world) {
		super(type, world);
	}

	public SoulProjectileEntity(EntityType<? extends SoulProjectileEntity> type, double x, double y, double z, Level world) {
		super(type, x, y, z, world);
	}

	public SoulProjectileEntity(EntityType<? extends SoulProjectileEntity> type, LivingEntity entity, Level world) {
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
		// 穿过方块 + 无重力（悬停不坠落）：都必须在 super.tick() 之前每刻设置
		// 关掉物理后 inGround 永远为 false，原来的「落地即清除」也就不再需要了
		this.setNoPhysics(true);
		this.setNoGravity(true);
		super.tick();
		// 图标永远水平：每刻把俯仰清零，避免生成时的仰角或重力让图标倾斜
		this.setXRot(0.0F);
		this.xRotO = 0.0F;
		// 拖尾粒子（服务端广播，附近玩家都能看到）
		this.spawnTrail();
		// 以下逻辑只在服务端结算
		if (this.level().isClientSide())
			return;
		Entity owner = this.getOwner();
		// 主人不存在/已死亡：直接消失，避免变成一只永远飞的空弹
		if (owner == null || !owner.isAlive()) {
			this.discard();
			return;
		}
		// 拾取治疗：玩家碰到弹射物即治疗并清除
		// 注意：原版 AbstractArrow 的拾取（playerTouch）要求 inGround == true，
		// 而 noPhysics 弹射物 inGround 永远为 false，所以必须自己检测碰撞箱相交
		// 拾取治疗：只有发射者自己碰到才治疗并清除（发射者可以是任何生物）
List<LivingEntity> touching = this.level().getEntitiesOfClass(LivingEntity.class,
        this.getBoundingBox().inflate(PICKUP_INFLATE),
        p -> p == owner && p.isAlive() && !p.isSpectator());
if (!touching.isEmpty()) {
    LivingEntity living = touching.get(0);
    living.heal(living.getMaxHealth() * HEAL_RATIO);
    this.discard();
    return;
}

		// 存在超过 HOMING_DELAY 刻后持续追踪主人
		if (this.tickCount >= HOMING_DELAY) {
			this.homingToward(owner);
		}
	}

	/** 每刻在当前位置生成一颗拖尾粒子 */
	private void spawnTrail() {
		if (!(this.level() instanceof ServerLevel serverLevel))
			return;
		ParticleType<?> raw = ForgeRegistries.PARTICLE_TYPES.getValue(TRAIL_PARTICLE);
		if (raw instanceof SimpleParticleType type) {
			serverLevel.sendParticles(type, this.getX(), this.getY() + this.getBbHeight() * 0.5D, this.getZ(), 1, 0.02D, 0.02D, 0.02D, 0.0D);
		}
	}

	/** 朝主人加速飞行；图标保持水平，只更新水平朝向，俯仰恒为 0 */
	private void homingToward(Entity owner) {
		Vec3 dir = owner.getEyePosition().subtract(this.position());
		if (dir.lengthSqr() < 1.0E-4D)
			return;
		Vec3 motion = dir.normalize().scale(HOMING_SPEED);
		this.setDeltaMovement(motion);
		// 只在水平分量足够大时更新朝向，避免垂直飞行时 atan2 抖动
		double horizontal = Math.sqrt(motion.x * motion.x + motion.z * motion.z);
		if (horizontal > 1.0E-3D) {
			this.setYRot((float) (Mth.atan2(motion.x, motion.z) * (180.0D / Math.PI)));
			this.yRotO = this.getYRot();
		}
	}

	public static SoulProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source) {
		return shoot(world, entity, source, 0f, 0, 0);
	}

	public static SoulProjectileEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
		return shoot(world, entity, source, pullingPower * 0f, 0, 0);
	}

	public static SoulProjectileEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
		SoulProjectileEntity entityarrow = new SoulProjectileEntity(GoetyUniqueModEntities.SOUL_PROJECTILE.get(), entity, world);
		entityarrow.shoot(entity.getViewVector(1).x, entity.getViewVector(1).y, entity.getViewVector(1).z, power * 2, 0);
		entityarrow.setSilent(true);
		entityarrow.setCritArrow(false);
		entityarrow.setBaseDamage(damage);
		entityarrow.setKnockback(knockback);
		world.addFreshEntity(entityarrow);
		return entityarrow;
	}

	public static SoulProjectileEntity shoot(LivingEntity entity, LivingEntity target) {
		SoulProjectileEntity entityarrow = new SoulProjectileEntity(GoetyUniqueModEntities.SOUL_PROJECTILE.get(), entity, entity.level());
		double dx = target.getX() - entity.getX();
		double dy = target.getY() + target.getEyeHeight() - 1.1;
		double dz = target.getZ() - entity.getZ();
		entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * 0.2F, dz, 0f * 2, 12.0F);
		entityarrow.setSilent(true);
		entityarrow.setBaseDamage(0);
		entityarrow.setKnockback(0);
		entityarrow.setCritArrow(false);
		entity.level().addFreshEntity(entityarrow);
		return entityarrow;
	}
}
