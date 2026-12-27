/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.goetyunique.GoetyUniqueMod;

public class GoetyUniqueModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GoetyUniqueMod.MODID);
	public static final RegistryObject<CreativeModeTab> GOETY_UNIQUE = REGISTRY.register("goety_unique",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.goety_unique.goety_unique")).icon(() -> new ItemStack(GoetyUniqueModItems.GOETY_UNIQUE_ICON.get())).displayItems((parameters, tabData) -> {
				tabData.accept(GoetyUniqueModItems.FORGING_CORE.get());
				tabData.accept(GoetyUniqueModItems.DUPLICATION_CORE.get());
				tabData.accept(GoetyUniqueModItems.SINISTER_SWORD.get());
				tabData.accept(GoetyUniqueModItems.LULLABY_BLADE.get());
				tabData.accept(GoetyUniqueModItems.BROADSWORD.get());
				tabData.accept(GoetyUniqueModItems.DARKSHARD.get());
				tabData.accept(GoetyUniqueModItems.WHIRLWIND_AXE.get());
				tabData.accept(GoetyUniqueModItems.CACAPHONOUS_CLEAVER.get());
				tabData.accept(GoetyUniqueModItems.POWER_BOW.get());
				tabData.accept(GoetyUniqueModItems.ELITE_POWER_BOW.get());
				tabData.accept(GoetyUniqueModItems.CALL_OF_THE_VOID.get());
				tabData.accept(GoetyUniqueModItems.SOUL_CROSSBOW.get());
				tabData.accept(GoetyUniqueModItems.CLOSE_RANGER.get());
				tabData.accept(GoetyUniqueModItems.CORRUPTED_CROSSBOW.get());
				tabData.accept(GoetyUniqueModItems.LIGHTNING_QUIVER.get());
				tabData.accept(GoetyUniqueModItems.THUNDERING_ARROW.get());
				tabData.accept(GoetyUniqueModItems.VOID_QUIVER.get());
				tabData.accept(GoetyUniqueModItems.VOIDED_ARROW.get());
				tabData.accept(GoetyUniqueModItems.GIANT_FIREWORK_ROCKET.get());
				tabData.accept(GoetyUniqueModItems.MYSTERY_BANNER.get());
				tabData.accept(GoetyUniqueModBlocks.POLISHED_OBSIDIAN.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.POLISHED_OBSIDIAN_STAIRS.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.POLISHED_OBSIDIAN_SLAB.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.POLISHED_OBSIDIAN_WALL.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.CHISELED_POLISHED_OBSIDIAN.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.HALO_PATTERN_OBSIDIAN_LIGHT.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.MONSTROSITY_PATTERN_OBSIDIAN_LIGHT.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.SPIKE_PATTERN_OBSIDIAN_LIGHT.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.HUNGER_PATTERN_OBSIDIAN_LIGHT.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.SNOUT_PATTERN_OBSIDIAN_LIGHT.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.OBSIDIAN_LIGHT.get().asItem());
				tabData.accept(GoetyUniqueModBlocks.OBSIDIAN_BEACON.get().asItem());
				tabData.accept(GoetyUniqueModItems.CURSED_RANGER_CHESTPLATE.get());
				tabData.accept(GoetyUniqueModItems.HAUNTED_HORSE_ARMOR_SPAWN_EGG.get());
				tabData.accept(GoetyUniqueModItems.VOID_GOLEM_SPAWN_EGG.get());
				tabData.accept(GoetyUniqueModItems.CAPTAIN_SPAWNER.get());
			}).withSearchBar().build());
}