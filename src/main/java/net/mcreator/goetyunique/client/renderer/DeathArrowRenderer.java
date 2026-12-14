package net.mcreator.goetyunique.client.renderer;

import net.mcreator.goetyunique.entity.DeathArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class DeathArrowRenderer extends ArrowRenderer<DeathArrowEntity> {

    public DeathArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(DeathArrowEntity entity) {
        return new ResourceLocation("goety_unique:textures/entities/deatharrow.png");
    }
}
