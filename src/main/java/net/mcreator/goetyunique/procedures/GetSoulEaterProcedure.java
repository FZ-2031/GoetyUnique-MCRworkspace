package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;

public class GetSoulEaterProcedure {
	public static double execute(ItemStack itemstack) {
		ItemStack dependency = ItemStack.EMPTY;
		double result = 0;
		dependency = itemstack.copy();
		result = 0;
		if (dependency != null && !dependency.isEmpty()) {
			var tag = dependency.getTag();
			if (tag != null) {
				var enchList = tag.getList("Enchantments", 10);
				for (int i = 0; i < enchList.size(); i++) {
					var cmp = enchList.getCompound(i);
					if ("goety:soul_eater".equals(cmp.getString("id"))) {
						result = cmp.getInt("lvl");
						break;
					}
				}
			}
		}
		return result;
	}
}