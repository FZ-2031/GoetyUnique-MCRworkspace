/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.goetyunique.client.renderer.VoidGolemRenderer;
import net.mcreator.goetyunique.client.renderer.VoidArrowRenderer;
import net.mcreator.goetyunique.client.renderer.ThunderArrowRenderer;
import net.mcreator.goetyunique.client.renderer.SoulBoltRenderer;
import net.mcreator.goetyunique.client.renderer.MiniCorruptionBeamRenderer;
import net.mcreator.goetyunique.client.renderer.HauntedHorseArmorRenderer;
import net.mcreator.goetyunique.client.renderer.GiantFireworkRenderer;
import net.mcreator.goetyunique.client.renderer.DeathArrowRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GoetyUniqueModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(GoetyUniqueModEntities.SOUL_BOLT.get(), SoulBoltRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.GIANT_FIREWORK.get(), GiantFireworkRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.THUNDER_ARROW.get(), ThunderArrowRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.VOID_ARROW.get(), VoidArrowRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.MINI_CORRUPTION_BEAM.get(), MiniCorruptionBeamRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.DEATH_ARROW.get(), DeathArrowRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.SOUL_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.HAUNTED_HORSE_ARMOR.get(), HauntedHorseArmorRenderer::new);
		event.registerEntityRenderer(GoetyUniqueModEntities.VOID_GOLEM.get(), VoidGolemRenderer::new);
	}
}