package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;

public class ItemsActivatedProcedure {
	public static double execute(ItemStack itemstack) {
		if (itemstack.getOrCreateTag().getBoolean("activated")) {
			return 1;
		}
		return 0;
	}
}