package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;

public class NoArrowsProcedure {
	public static double execute(ItemStack itemstack) {
		if (itemstack.getOrCreateTag().getDouble("arrows") <= 0) {
			return 1;
		}
		return 0;
	}
}