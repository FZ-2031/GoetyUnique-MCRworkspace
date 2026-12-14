/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleType;

import net.mcreator.goetyunique.GoetyUniqueMod;

public class GoetyUniqueModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, GoetyUniqueMod.MODID);
	public static final RegistryObject<SimpleParticleType> SOUL_TRAIL = REGISTRY.register("soul_trail", () -> new SimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> ECHO_STRIKE = REGISTRY.register("echo_strike", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> VOID_ARROW_PARTICLE = REGISTRY.register("void_arrow_particle", () -> new SimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> OBSIDIAN_BEAM = REGISTRY.register("obsidian_beam", () -> new SimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> BLOCKING = REGISTRY.register("blocking", () -> new SimpleParticleType(false));
}