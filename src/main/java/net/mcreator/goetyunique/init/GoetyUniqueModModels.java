/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.mcreator.goetyunique.client.model.Modelsoulbolt;
import net.mcreator.goetyunique.client.model.Modelobsidianbeacon;
import net.mcreator.goetyunique.client.model.Modelminicorruptionbeam;
import net.mcreator.goetyunique.client.model.Modelgrave_golem;
import net.mcreator.goetyunique.client.model.ModelGiantFirework;
import net.mcreator.goetyunique.client.model.ModelCursedKnightArmorNewModel;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = {Dist.CLIENT})
public class GoetyUniqueModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(Modelsoulbolt.LAYER_LOCATION, Modelsoulbolt::createBodyLayer);
		event.registerLayerDefinition(Modelgrave_golem.LAYER_LOCATION, Modelgrave_golem::createBodyLayer);
		event.registerLayerDefinition(Modelminicorruptionbeam.LAYER_LOCATION, Modelminicorruptionbeam::createBodyLayer);
		event.registerLayerDefinition(ModelGiantFirework.LAYER_LOCATION, ModelGiantFirework::createBodyLayer);
		event.registerLayerDefinition(ModelCursedKnightArmorNewModel.LAYER_LOCATION, ModelCursedKnightArmorNewModel::createBodyLayer);
		event.registerLayerDefinition(Modelobsidianbeacon.LAYER_LOCATION, Modelobsidianbeacon::createBodyLayer);
	}
}