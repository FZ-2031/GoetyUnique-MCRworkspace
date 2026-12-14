package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;

public class OneDurabilityProcedure {
	public static double execute(ItemStack itemstack) {
		if (itemstack.getMaxDamage() - itemstack.getDamageValue() <= 1) {
			return 1;
		}
		return 0;
	}
}