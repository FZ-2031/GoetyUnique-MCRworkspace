package net.mcreator.goetyunique.client.renderer;

import net.mcreator.goetyunique.entity.ThunderArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class ThunderArrowRenderer extends ArrowRenderer<ThunderArrowEntity> {

    public ThunderArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(ThunderArrowEntity entity) {
        return new ResourceLocation("goety_unique:textures/entities/thunderarrow.png");
    }
}
