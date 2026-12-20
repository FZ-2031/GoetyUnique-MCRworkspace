package net.mcreator.goetyunique.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

public class FusedShotDisplayTextProcedure {
	public static String execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return "";
		double fusedshot = 0;
		double limit = 0;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()) {
			limit = 5 - Math.min(3, (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()));
			fusedshot = limit - (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("ShotsToTrigger");
		} else {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()) {
				limit = 5 - Math.min(3, (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()));
				fusedshot = limit - (entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("ShotsToTrigger");
			}
		}
		return Component.translatable("hud.goety_unique.fused_shot").getString() + "" + (new java.text.DecimalFormat("##.##").format(fusedshot) + "" + ("/" + new java.text.DecimalFormat("##.##").format(limit)));
	}
}