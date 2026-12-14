package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMenus;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.QuiverRepairRecipes;

public class FletchingTableButtonProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double cost = 0;
		ItemStack quiver = ItemStack.EMPTY;
		ItemStack left = ItemStack.EMPTY;
		ItemStack right = ItemStack.EMPTY;
		quiver = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(1).getItem() : ItemStack.EMPTY).copy();
		left = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu1 ? _menu1.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
		right = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(2).getItem() : ItemStack.EMPTY).copy();
		if (QuiverRepairRecipes.matchStacked(world, quiver, left) && QuiverRepairRecipes.matchSingle(world, quiver, right)) {
			if (quiver.isDamageableItem() && quiver.isDamaged()) {
				cost = Math.min(left.getCount(), quiver.getDamageValue());
				if (cost > 0) {
					(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu7 ? _menu7.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) cost);
					(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu9 ? _menu9.getSlots().get(2).getItem() : ItemStack.EMPTY).shrink(1);
					(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu12 ? _menu12.getSlots().get(1).getItem() : ItemStack.EMPTY)
							.setDamageValue((int) (quiver.getDamageValue() - cost));
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
				}
			} else {
				if (quiver.is(ItemTags.create(ResourceLocation.parse("goety_unique:quivers")))) {
					cost = Math.min(left.getCount(), 16 * (1 + quiver.getEnchantmentLevel(GoetyUniqueModEnchantments.CAPACITY.get())) - quiver.getOrCreateTag().getDouble("arrows"));
					if (cost > 0) {
						(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu19 ? _menu19.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) cost);
						(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu21 ? _menu21.getSlots().get(2).getItem() : ItemStack.EMPTY).shrink(1);
						(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu24 ? _menu24.getSlots().get(1).getItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("arrows",
								(quiver.getOrCreateTag().getDouble("arrows") + cost));
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
							} else {
								_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
							}
						}
					}
				}
			}
		}
	}
}