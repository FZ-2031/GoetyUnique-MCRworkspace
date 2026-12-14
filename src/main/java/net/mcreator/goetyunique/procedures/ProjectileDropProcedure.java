package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;

public class ProjectileDropProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (Math.sqrt(Math.pow(entity.getDeltaMovement().z(), 2) + Math.pow(entity.getDeltaMovement().x(), 2) + Math.pow(entity.getDeltaMovement().y(), 2)) <= 0.3) {
			entity.setNoGravity(false);
		}
	}
}