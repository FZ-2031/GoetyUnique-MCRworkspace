package net.mcreator.goetyunique.client.renderer;

import net.mcreator.goetyunique.entity.VoidArrowEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class VoidArrowRenderer extends ArrowRenderer<VoidArrowEntity> {

    public VoidArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(VoidArrowEntity entity) {
        return new ResourceLocation("goety_unique:textures/entities/voidarrow.png");
    }
}
