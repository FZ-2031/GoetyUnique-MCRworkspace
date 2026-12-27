package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;

public class IsHelmetSlotItemProcedure {
	public static double execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return 0;
		double stages = 0;
		ItemStack currentitem = ItemStack.EMPTY;
		{
			ItemStack _helmet = entity instanceof LivingEntity _e ? _e.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY;
			System.out
					.println("[HelmetTest] same=" + (itemstack == _helmet) + " contentSame=" + ItemStack.isSameItemSameTags(itemstack, _helmet) + " entity=" + (entity == null ? "null" : entity.getName().getString()) + " item=" + itemstack.getItem());
		}
		if (itemstack.getItem() == (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem()
				&& itemstack == (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY)) {
			return 1;
		}
		return 0;
	}
}