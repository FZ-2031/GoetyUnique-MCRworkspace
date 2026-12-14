package net.mcreator.goetyunique.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.mcreator.goetyunique.entity.GiantFireworkEntity;

public class TestProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof FireworkRocketEntity) {
			if (!entity.getPersistentData().getBoolean("goetyunique_barrage")) {
				if (world instanceof ServerLevel projectileLevel) {
					Projectile _entityToSpawn = initArrowProjectile(createArrowWeaponItemStack(new GiantFireworkEntity(GoetyUniqueModEntities.GIANT_FIREWORK.get(), 0, 0, 0, projectileLevel), 1, (byte) 0), ProjectileGetOwnerProcedure.execute(entity),
							0, true, false, false, AbstractArrow.Pickup.DISALLOWED);
					_entityToSpawn.setPos(x, y, z);
					_entityToSpawn.shoot((entity.getDeltaMovement().x() * 1), (entity.getDeltaMovement().y() * 1), (entity.getDeltaMovement().z() * 1), 2, 0);
					projectileLevel.addFreshEntity(_entityToSpawn);
				}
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