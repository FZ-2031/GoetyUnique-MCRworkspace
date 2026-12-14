package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.entity.MiniCorruptionBeamEntity;
import net.mcreator.goetyunique.entity.DeathArrowEntity;

public class CorruptedCrossbowFireProcedure {
	/** 光束生成点沿视线前移的距离（格）：让光束看起来从弩口射出而不是贴着相机 */
	private static final double MUZZLE_FORWARD = 0.75D;
	/** 光束生成点相对眼睛的垂直偏移：原代码为 -0.1，按你的调整改为 -0.4 */
	private static final double MUZZLE_EYE_DROP = 0.1D;

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("goety_unique:entity.minicorruptionbeam.shoot")), SoundSource.NEUTRAL, 1, 1);
			} else {
				_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("goety_unique:entity.minicorruptionbeam.shoot")), SoundSource.NEUTRAL, 1, 1, false);
			}
		}
		if (itemstack.getOrCreateTag().getDouble("beams") > 0) {
			for (int index0 = 0; index0 < (int) (itemstack.getOrCreateTag().getDouble("beams") + Math.floor(itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()) / 2)); index0++) {
				{
					Entity _shootFrom = entity;
					Level projectileLevel = _shootFrom.level();
					if (!projectileLevel.isClientSide()) {
						Projectile _entityToSpawn = new Object() {
							public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
								AbstractArrow entityToSpawn = new MiniCorruptionBeamEntity(GoetyUniqueModEntities.MINI_CORRUPTION_BEAM.get(), level);
								entityToSpawn.setOwner(shooter);
								entityToSpawn.setBaseDamage(damage);
								entityToSpawn.setKnockback(knockback);
								entityToSpawn.setSilent(true);
								return entityToSpawn;
							}
						}.getArrow(projectileLevel, entity, 0, 0);
						// 生成点 = (眼高 - 下移量) + 视线方向 × 前移距离，三维一起偏移，抬头低头时枪口方向跟着转
						double _lookX = _shootFrom.getLookAngle().x;
						double _lookY = _shootFrom.getLookAngle().y;
						double _lookZ = _shootFrom.getLookAngle().z;
						_entityToSpawn.setPos(_shootFrom.getX() + _lookX * MUZZLE_FORWARD, _shootFrom.getEyeY() - MUZZLE_EYE_DROP + _lookY * MUZZLE_FORWARD, _shootFrom.getZ() + _lookZ * MUZZLE_FORWARD);
						_entityToSpawn.shoot(_lookX, _lookY, _lookZ, (float) 0.01, 10);
						projectileLevel.addFreshEntity(_entityToSpawn);
					}
				}
			}
		}
		for (int index1 = 0; index1 < (int) Math.max(0, 3 - itemstack.getOrCreateTag().getDouble("beams")); index1++) {
			{
				Entity _shootFrom = entity;
				Level projectileLevel = _shootFrom.level();
				if (!projectileLevel.isClientSide()) {
					Projectile _entityToSpawn = new Object() {
						public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
							AbstractArrow entityToSpawn = new DeathArrowEntity(GoetyUniqueModEntities.DEATH_ARROW.get(), level);
							entityToSpawn.setOwner(shooter);
							entityToSpawn.setBaseDamage(damage);
							entityToSpawn.setKnockback(knockback);
							entityToSpawn.setSilent(true);
							entityToSpawn.setCritArrow(true);
							return entityToSpawn;
						}
					}.getArrow(projectileLevel, entity, 4, 0);
					_entityToSpawn.setPos(_shootFrom.getX(), _shootFrom.getEyeY() - 0.3, _shootFrom.getZ());
					_entityToSpawn.shoot(_shootFrom.getLookAngle().x, _shootFrom.getLookAngle().y, _shootFrom.getLookAngle().z, 3, 2);
					projectileLevel.addFreshEntity(_entityToSpawn);
				}
			}
		}
		itemstack.getOrCreateTag().putDouble("beams", 0);
	}
}

