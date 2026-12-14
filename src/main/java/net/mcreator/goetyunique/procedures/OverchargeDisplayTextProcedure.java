package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

public class OverchargeDisplayTextProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return Component.translatable("hud.goety_unique.overcharge").getString() + "" + new java.text.DecimalFormat("##.##").format(entity.getPersistentData().getDouble("overchargelevels"));
	}
}