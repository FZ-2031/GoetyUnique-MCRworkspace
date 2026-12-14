/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

import net.mcreator.goetyunique.enchantment.ReinforcementEnchantment;
import net.mcreator.goetyunique.enchantment.CapacityEnchantment;
import net.mcreator.goetyunique.GoetyUniqueMod;

public class GoetyUniqueModEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, GoetyUniqueMod.MODID);
	public static final RegistryObject<Enchantment> CAPACITY = REGISTRY.register("capacity", () -> new CapacityEnchantment());
	public static final RegistryObject<Enchantment> REINFORCEMENT = REGISTRY.register("reinforcement", () -> new ReinforcementEnchantment());
}