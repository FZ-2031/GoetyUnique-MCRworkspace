/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.goetyunique.potion.OverchargeMobEffect;
import net.mcreator.goetyunique.potion.HypnotismMobEffect;
import net.mcreator.goetyunique.potion.EchoStrokeMobEffect;
import net.mcreator.goetyunique.potion.DoubleDamageMobEffect;
import net.mcreator.goetyunique.potion.DeepFearMobEffect;
import net.mcreator.goetyunique.GoetyUniqueMod;

public class GoetyUniqueModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, GoetyUniqueMod.MODID);
	public static final RegistryObject<MobEffect> OVERCHARGE = REGISTRY.register("overcharge", () -> new OverchargeMobEffect());
	public static final RegistryObject<MobEffect> ECHO_STROKE = REGISTRY.register("echo_stroke", () -> new EchoStrokeMobEffect());
	public static final RegistryObject<MobEffect> DOUBLE_DAMAGE = REGISTRY.register("double_damage", () -> new DoubleDamageMobEffect());
	public static final RegistryObject<MobEffect> DEEP_FEAR = REGISTRY.register("deep_fear", () -> new DeepFearMobEffect());
	public static final RegistryObject<MobEffect> HYPNOTISM = REGISTRY.register("hypnotism", () -> new HypnotismMobEffect());
}