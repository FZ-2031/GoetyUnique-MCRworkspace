package net.mcreator.goetyunique.client.renderer;

import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.ClipContext;
import net.mcreator.goetyunique.entity.MiniCorruptionBeamEntity;
import net.mcreator.goetyunique.client.model.Modelminicorruptionbeam;
import com.mojang.math.Axis;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class MiniCorruptionBeamRenderer extends EntityRenderer<MiniCorruptionBeamEntity> {
	private static final ResourceLocation texture = new ResourceLocation("goety_unique", "textures/entities/minibeam.png");

	/** 视线截断的最大距离（格），与实体侧 BEAM_RANGE 保持一致 */
	private static final double BEAM_RANGE = 16.0D;
	/** 模型自带的长度（格）：= Blockbench 里 beam 段总高度（单位数）÷ 16，用于把模型缩放到实际截断距离 */
	private static final float MODEL_NATIVE_LENGTH = 16.0F;
	/** 横截面放大倍数：模型横截面只有 2×2 单位（1/8 格），太细看不见，这里把粗细放大 */
	private static final float THICKNESS_SCALE = 1.0F;
	/** 整体不透明度：0~1，越小越透 */
	private static final float BEAM_ALPHA = 0.7F;
	/**
	 * 模型轴向补偿（格）：模型类里 PartPose.offset 把整根光束沿轴推开了若干格，
	 * 这里补回来。数值 = −(模型基部在自身坐标系里的轴向坐标)，单位是格。
	 * 必须配合下面的「先 scale 再 translate」顺序使用，否则光束长度一变，基部就会漂。
	 */
	private static final float MODEL_AXIAL_FIX = -0.75F;

	private final Modelminicorruptionbeam model;

	public MiniCorruptionBeamRenderer(EntityRendererProvider.Context context) {
		super(context);
		model = new Modelminicorruptionbeam(context.bakeLayer(Modelminicorruptionbeam.LAYER_LOCATION));
	}

	@Override
	public void render(MiniCorruptionBeamEntity entityIn, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn) {
		// 半透明 + 不剔背面：entityTranslucentEmissive 开背面剔除，第一人称贴在光束根部看内面会被剔成隐形；
		// entityTranslucent 双面渲染，自发光靠下面传入的 FULL_BRIGHT 光照维持
		VertexConsumer vb = bufferIn.getBuffer(RenderType.entityTranslucent(this.getTextureLocation(entityIn)));
		poseStack.pushPose();
		poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entityIn.yRotO, entityIn.getYRot()) - 90));
		poseStack.mulPose(Axis.ZP.rotationDegrees(90 + Mth.lerp(partialTicks, entityIn.xRotO, entityIn.getXRot())));
		// 沿光束轴（模型 +Y）缩放到截断距离；X/Z 放大横截面粗细
		float lengthScale = (float) (this.getBeamLength(entityIn) / MODEL_NATIVE_LENGTH);
		poseStack.scale(THICKNESS_SCALE, lengthScale, THICKNESS_SCALE);
		// 轴向补偿必须在 scale 之后：这样平移量会跟着 lengthScale 一起被缩放，
		// 模型基部的偏移才能被精确抵消（放 scale 之前的话补偿量恒定，长度一变基部就漂）
		poseStack.translate(0.0D, MODEL_AXIAL_FIX, 0.0D);
		model.renderToBuffer(poseStack, vb, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, BEAM_ALPHA);
		poseStack.popPose();
		super.render(entityIn, entityYaw, partialTicks, poseStack, bufferIn, packedLightIn);
	}

	/** 客户端本地计算光束应显示的长度：沿弹射物注视方向射线，被第一个方块截断 */
	private double getBeamLength(MiniCorruptionBeamEntity entity) {
		Vec3 start = entity.position();
		Vec3 delta = entity.getDeltaMovement();
		Vec3 dir = delta.lengthSqr() > 1.0E-6D ? delta.normalize() : entity.getViewVector(1.0F).normalize();
		Vec3 end = start.add(dir.scale(BEAM_RANGE));
		BlockHitResult hit = entity.level().clip(new ClipContext(start, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity));
		if (hit.getType() == HitResult.Type.MISS) {
			return BEAM_RANGE;
		}
		// 保底 0.5 格，避免贴墙时缩放到 0 出现渲染异常
		return Math.max(0.5D, hit.getLocation().distanceTo(start));
	}

	@Override
	public ResourceLocation getTextureLocation(MiniCorruptionBeamEntity entity) {
		return texture;
	}
}
