package net.mcreator.goetyunique.client.renderer;

import net.minecraft.client.model.HorseModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.AbstractHorseRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.HorseArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.mcreator.goetyunique.entity.HauntedHorseArmorEntity;

@SuppressWarnings({"unchecked", "rawtypes"})
public class HauntedHorseArmorRenderer extends AbstractHorseRenderer<HauntedHorseArmorEntity, HorseModel<HauntedHorseArmorEntity>> {
	public HauntedHorseArmorRenderer(EntityRendererProvider.Context context) {
		super(context, new HorseModel<>(context.bakeLayer(ModelLayers.HORSE)), 1.1F);
		// HorseArmorLayer 泛型写死为 <Horse, HorseModel<Horse>>，自定义马实体必须擦除强转
		this.addLayer((RenderLayer) new HorseArmorLayer((RenderLayerParent) this, context.getModelSet()));
	}

	@Override
	public ResourceLocation getTextureLocation(HauntedHorseArmorEntity entity) {
		return ResourceLocation.parse("goety_unique:textures/entities/hauntedhorsearmor.png");
	}
}
