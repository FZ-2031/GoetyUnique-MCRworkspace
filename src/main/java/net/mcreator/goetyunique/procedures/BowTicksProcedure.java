package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class BowTicksProcedure {
	public static double execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return 0;
		double stages = 0;
		ItemStack currentitem = ItemStack.EMPTY;
		if (itemstack.getItem() == (entity instanceof LivingEntity _entUseItem1 ? _entUseItem1.getUseItem() : ItemStack.EMPTY).getItem()) {
			if (itemstack == (entity instanceof LivingEntity _entUseItem1 ? _entUseItem1.getUseItem() : ItemStack.EMPTY)) {
				stages = Math.ceil((entity instanceof LivingEntity _entUseTicks3 ? _entUseTicks3.getTicksUsingItem() : 0) / 5);
			} else {
				stages = 0;
			}
		} else {
			stages = 0;
		}
		return stages;
	}
}