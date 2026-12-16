package net.mcreator.goetyunique.procedures;

import net.minecraftforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

public class GiveThunderArrowsProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		ItemStack arrow = ItemStack.EMPTY;
		if (itemstack.getOrCreateTag().getBoolean("activated")) {
			itemstack.getOrCreateTag().putDouble("ticks", (itemstack.getOrCreateTag().getDouble("ticks") + 1));
			if (itemstack.getOrCreateTag().getDouble("ticks") == 100) {
				itemstack.getOrCreateTag().putDouble("ticks", 0);
				if (NoArrowsProcedure.execute(itemstack) == 0) {
					itemstack.getOrCreateTag().putDouble("arrows", (itemstack.getOrCreateTag().getDouble("arrows") - 1));
					if (itemstack.getItem() == GoetyUniqueModItems.LIGHTNING_QUIVER.get()) {
						arrow = (new ItemStack(GoetyUniqueModItems.THUNDERING_ARROW.get()).copy()).copy();
					} else {
						if (itemstack.getItem() == GoetyUniqueModItems.VOID_QUIVER.get()) {
							arrow = (new ItemStack(GoetyUniqueModItems.VOIDED_ARROW.get()).copy()).copy();
						}
					}
					arrow.getOrCreateTag().putDouble("amplifier", (0 + itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get())));
					arrow.getOrCreateTag().putDouble("duration", (itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get())));
					if (entity instanceof Player _player) {
						ItemStack _setstack = arrow.copy();
						_setstack.setCount(1);
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
				}
			}
		}
	}
}