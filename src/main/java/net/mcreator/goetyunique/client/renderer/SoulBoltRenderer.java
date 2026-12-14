package net.mcreator.goetyunique.client.renderer;

import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.goetyunique.entity.SoulBoltEntity;
import net.mcreator.goetyunique.client.model.Modelsoulbolt;

import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class SoulBoltRenderer extends EntityRenderer<SoulBoltEntity> {
	private static final ResourceLocation texture = new ResourceLocation("goety_unique:textures/entities/soulbolts.png");
	private final Modelsoulbolt model;

	public SoulBoltRenderer(EntityRendererProvider.Context context) {
		super(context);
		model = new Modelsoulbolt(context.bakeLayer(Modelsoulbolt.LAYER_LOCATION));
	}

	@Override
	public void render(SoulBoltEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
		VertexConsumer vb = bufferIn.getBuffer(RenderType.entityTranslucent(this.getTextureLocation(entityIn)));
		poseStack.pushPose();
		poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90));
		poseStack.mulPose(Axis.ZP.rotationDegrees(90 + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
		model.renderToBuffer(poseStack, vb, 0xF000F0, OverlayTexture.NO_OVERLAY, 1f,1f,1f,1f);;
		poseStack.popPose();
		super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
	}

	@Override
	public ResourceLocation getTextureLocation(SoulBoltEntity entity) {
		return texture;
	}
}
