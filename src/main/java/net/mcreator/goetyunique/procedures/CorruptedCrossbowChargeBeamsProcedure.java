package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.ModList;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.goetyunique.GetSouls;

public class CorruptedCrossbowChargeBeamsProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double soul = 0;
		double cost = 0;
		double souleater = 0;
		double maxsouleater = 0;
		if (entity.isShiftKeyDown()) {
			if (ModList.get().isLoaded("goety")) {
				if (entity instanceof Player) {
					cost = 175;
					for (int index0 = 0; index0 < 3; index0++) {
						if (GetSouls.tryConsumeSoulEnergy((Player) entity, cost)) {
							itemstack.getOrCreateTag().putDouble("beams", (itemstack.getOrCreateTag().getDouble("beams") + 1));
						}
					}
				} else {
					itemstack.getOrCreateTag().putDouble("beams", 3);
				}
			} else {
				itemstack.getOrCreateTag().putDouble("beams", 3);
			}
		}
	}
}