package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;

public class ProjectileGetOwnerProcedure {
	public static Entity execute(Entity entity) {
		if (entity == null)
			return null;
		Entity projectile = null;
		projectile = entity;
		return projectile instanceof net.minecraft.world.entity.projectile.Projectile p ? p.getOwner() : null;
	}
}