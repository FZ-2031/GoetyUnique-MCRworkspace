package net.mcreator.goetyunique.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;

import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

public class CallOfTheVoidChargesProcedure {
	public static double execute(LevelAccessor world, ItemStack itemstack) {
		return (5 - Math.min(3, itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()))) - itemstack.getOrCreateTag().getDouble("FusedShots");
	}
}