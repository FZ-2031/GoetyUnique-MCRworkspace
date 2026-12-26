package net.mcreator.goetyunique.enchantment;

import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.EquipmentSlot;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;

public class ReinforcementEnchantment extends Enchantment {
	private static final EnchantmentCategory ENCHANTMENT_CATEGORY = EnchantmentCategory.create("goety_unique_reinforcement",
			item -> Ingredient.of(new ItemStack(GoetyUniqueModItems.ELITE_POWER_BOW.get()), new ItemStack(GoetyUniqueModItems.SOUL_CROSSBOW.get()), new ItemStack(GoetyUniqueModItems.LIGHTNING_QUIVER.get()),
					new ItemStack(GoetyUniqueModItems.VOID_QUIVER.get()), new ItemStack(GoetyUniqueModItems.CORRUPTED_CROSSBOW.get()), new ItemStack(GoetyUniqueModItems.CACAPHONOUS_CLEAVER.get()), new ItemStack(GoetyUniqueModItems.DARKSHARD.get()),
					new ItemStack(GoetyUniqueModItems.CURSED_RANGER_CHESTPLATE.get()), new ItemStack(GoetyUniqueModItems.CLOSE_RANGER.get()), new ItemStack(GoetyUniqueModItems.CALL_OF_THE_VOID.get()),
					new ItemStack(GoetyUniqueModItems.SINISTER_SWORD.get()), new ItemStack(GoetyUniqueModItems.LULLABY_BLADE.get())).test(new ItemStack(item)));

	public ReinforcementEnchantment() {
		super(Enchantment.Rarity.COMMON, ENCHANTMENT_CATEGORY, EquipmentSlot.values());
	}

	@Override
	public int getMinCost(int level) {
		return 1 + level * 10;
	}

	@Override
	public int getMaxCost(int level) {
		return 6 + level * 10;
	}

	@Override
	public int getMaxLevel() {
		return 3;
	}
}