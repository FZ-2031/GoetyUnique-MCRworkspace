package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;

public class OverchargeDisplayConditionProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(GoetyUniqueModMobEffects.OVERCHARGE.get());
	}
}