package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.entity.SoulBoltEntity;

public class SoulCrossbowShootProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _entUseTicks0 ? _entUseTicks0.getTicksUsingItem() : 0) <= 1) {
			if (itemstack.getOrCreateTag().getBoolean("Charged")) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:entity.soulbolt.shoot")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:entity.soulbolt.shoot")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
				{
					Entity _shootFrom = entity;
					Level projectileLevel = _shootFrom.level();
					if (!projectileLevel.isClientSide()) {
						Projectile _entityToSpawn = initArrowProjectile(
								createArrowWeaponItemStack(new SoulBoltEntity(GoetyUniqueModEntities.SOUL_BOLT.get(), 0, 0, 0, projectileLevel), 3, (byte) (itemstack.getEnchantmentLevel(Enchantments.PIERCING))), entity,
								5 + itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()), true, false, false, AbstractArrow.Pickup.DISALLOWED);
						_entityToSpawn.setPos(_shootFrom.getX(), _shootFrom.getEyeY() - 0.1, _shootFrom.getZ());
						_entityToSpawn.shoot(_shootFrom.getLookAngle().x, _shootFrom.getLookAngle().y, _shootFrom.getLookAngle().z, 1, 0);
						projectileLevel.addFreshEntity(_entityToSpawn);
					}
				}
				for (int index0 = 0; index0 < itemstack.getEnchantmentLevel(Enchantments.MULTISHOT); index0++) {
					{
						Level projLevel = entity.level();
						if (!projLevel.isClientSide()) {
							float dmg = (float) (5 + itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()));
							byte pierce = (byte) itemstack.getEnchantmentLevel(Enchantments.PIERCING);
							float spread = 10.0F * (index0 + 1); // 每多一级，散射角扩大 10°
							for (int side = -1; side <= 1; side += 2) {
								SoulBoltEntity bolt = new SoulBoltEntity(GoetyUniqueModEntities.SOUL_BOLT.get(), projLevel);
								bolt.setOwner(entity);
								bolt.setBaseDamage(dmg);
								bolt.setKnockback(3);
								bolt.setSilent(true);
								bolt.setPierceLevel(pierce);
								bolt.shootFromRotation(entity, entity.getXRot(), entity.getYRot() + spread * side, 0.0F, 1.0F, 0.0F);
								bolt.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
								projLevel.addFreshEntity(bolt);
							}
						}
					}
				}
				itemstack.getOrCreateTag().putBoolean("Charged", false);
			}
		}
	}

	private static AbstractArrow initArrowProjectile(AbstractArrow entityToSpawn, Entity shooter, float damage, boolean silent, boolean fire, boolean particles, AbstractArrow.Pickup pickup) {
		entityToSpawn.setOwner(shooter);
		entityToSpawn.setBaseDamage(damage);
		if (silent)
			entityToSpawn.setSilent(true);
		if (fire)
			entityToSpawn.setSecondsOnFire(100);
		if (particles)
			entityToSpawn.setCritArrow(true);
		entityToSpawn.pickup = pickup;
		return entityToSpawn;
	}

	private static AbstractArrow createArrowWeaponItemStack(AbstractArrow entityToSpawn, int knockback, byte piercing) {
		if (knockback > 0)
			entityToSpawn.setKnockback(knockback);
		if (piercing > 0)
			entityToSpawn.setPierceLevel(piercing);
		return entityToSpawn;
	}
}