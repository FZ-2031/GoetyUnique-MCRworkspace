package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;

public class CrossbowChargedProcedure {
	public static double execute(ItemStack itemstack) {
		double charge = 0;
		if (itemstack.getOrCreateTag().getBoolean("Charged")) {
			charge = 1;
		} else {
			charge = 0;
		}
		return charge;
	}
}