package net.mcreator.goetyunique.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.goetyunique.entity.VoidGolemEntity;
import net.mcreator.goetyunique.client.model.animations.grave_golemAnimation;
import net.mcreator.goetyunique.client.model.Modelgrave_golem;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class VoidGolemRenderer extends MobRenderer<VoidGolemEntity, Modelgrave_golem<VoidGolemEntity>> {
	public VoidGolemRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelgrave_golem.LAYER_LOCATION)), 2.7f);
		// glow 图层：alpha 取实体的 getGlow（0~1，技能期间恒亮，停手后每刻 -0.05 约 1 秒淡出）
		this.addLayer(new RenderLayer<VoidGolemEntity, Modelgrave_golem<VoidGolemEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = ResourceLocation.parse("goety_unique:textures/entities/vgglow.png");

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, VoidGolemEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				if (!entity.isInvisible()) {
					// entityTranslucentEmissive 才支持顶点 alpha（grave_golem 的 GGEmissiveLayer 同款）；
					// RenderType.eyes 的 shader 不读顶点 alpha，之前闪烁失效就是因为它
					VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityTranslucentEmissive(LAYER_TEXTURE));
					this.getParentModel().renderToBuffer(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1, 1, 1, entity.getGlow);
				}
			}
		});
		this.addLayer(new RenderLayer<VoidGolemEntity, Modelgrave_golem<VoidGolemEntity>>(this) {
			final ResourceLocation LAYER_TEXTURE = ResourceLocation.parse("goety_unique:textures/entities/vgeyes.png");

			@Override
			public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, VoidGolemEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
				VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.eyes(LAYER_TEXTURE));
				this.getParentModel().renderToBuffer(poseStack, vertexConsumer, light, LivingEntityRenderer.getOverlayCoords(entity, 0), 1, 1, 1, 1);
			}
		});
	}

	@Override
	public ResourceLocation getTextureLocation(VoidGolemEntity entity) {
		return ResourceLocation.parse("goety_unique:textures/entities/vgbase.png");
	}

	private static final class AnimatedModel extends Modelgrave_golem<VoidGolemEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<VoidGolemEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(VoidGolemEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, grave_golemAnimation.IDLE, ageInTicks, 1f);
				// 行走动画：由 limbSwing/limbSwingAmount 驱动（grave_golem 同款），步频/幅度跟随真实移动速度，不占动画槽位
				// 步频参数 6.0F 照抄旧版 grave_golem（2.5.56.4，模型来源版本）——该版本 WALK 循环同为 2.5417s，步幅调校可直接复用
				if (entity.canAnimateWalk()) {
					this.animateWalk(grave_golemAnimation.WALK, limbSwing, limbSwingAmount, 6.0F, 20.0F);
				}
				this.animate(entity.animationState2, grave_golemAnimation.SMASH, ageInTicks, 1f);
				this.animate(entity.animationState3, grave_golemAnimation.SUMMON, ageInTicks, 1f);
				this.animate(entity.animationState4, grave_golemAnimation.ACTIVATE, ageInTicks, 1f);
				this.animate(entity.animationState5, grave_golemAnimation.SHOOT, ageInTicks, 1f);
				this.animate(entity.animationState6, grave_golemAnimation.DEATH, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(VoidGolemEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}
