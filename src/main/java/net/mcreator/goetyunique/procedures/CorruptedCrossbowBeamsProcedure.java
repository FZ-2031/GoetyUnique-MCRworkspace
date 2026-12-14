package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;

public class CorruptedCrossbowBeamsProcedure {
	public static double execute(ItemStack itemstack) {
		return itemstack.getOrCreateTag().getDouble("beams");
	}
}