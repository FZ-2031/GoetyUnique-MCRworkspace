/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.goetyunique.client.particle.VoidArrowParticleParticle;
import net.mcreator.goetyunique.client.particle.SoulTrailParticle;
import net.mcreator.goetyunique.client.particle.ObsidianBeamParticle;
import net.mcreator.goetyunique.client.particle.EchoStrikeParticle;
import net.mcreator.goetyunique.client.particle.BlockingParticle;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GoetyUniqueModParticles {
	@SubscribeEvent
	public static void registerParticles(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(GoetyUniqueModParticleTypes.SOUL_TRAIL.get(), SoulTrailParticle::provider);
		event.registerSpriteSet(GoetyUniqueModParticleTypes.ECHO_STRIKE.get(), EchoStrikeParticle::provider);
		event.registerSpriteSet(GoetyUniqueModParticleTypes.VOID_ARROW_PARTICLE.get(), VoidArrowParticleParticle::provider);
		event.registerSpriteSet(GoetyUniqueModParticleTypes.OBSIDIAN_BEAM.get(), ObsidianBeamParticle::provider);
		event.registerSpriteSet(GoetyUniqueModParticleTypes.BLOCKING.get(), BlockingParticle::provider);
	}
}