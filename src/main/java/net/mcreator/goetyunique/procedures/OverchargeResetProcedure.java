package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;

public class OverchargeResetProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putDouble("overchargelevels", 0);
	}
}