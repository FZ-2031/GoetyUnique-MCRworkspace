package net.mcreator.goetyunique.client.particle;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Quaternionf;

@OnlyIn(Dist.CLIENT)
public class ObsidianBeamParticle extends TextureSheetParticle {
	public static ObsidianBeamParticleProvider provider(SpriteSet spriteSet) {
		return new ObsidianBeamParticleProvider(spriteSet);
	}

	public static class ObsidianBeamParticleProvider implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteSet;

		public ObsidianBeamParticleProvider(SpriteSet spriteSet) {
			this.spriteSet = spriteSet;
		}

		public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
			return new ObsidianBeamParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
		}
	}

	private final SpriteSet spriteSet;

	protected ObsidianBeamParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
		super(world, x, y, z);
		this.spriteSet = spriteSet;
		this.setSize(0.2f, 0.2f);
		this.quadSize *= 20f;
		this.lifetime = 52;
		this.gravity = 0f;
		this.hasPhysics = true;
		this.xd = vx * 1;
		this.yd = vy * 1;
		this.zd = vz * 1;
		this.setSpriteFromAge(spriteSet);
	}

	@Override
	public int getLightColor(float partialTick) {
		return 15728880;
	}

	@Override
	public ParticleRenderType getRenderType() {
		return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
	}

@Override
public void tick() {
    super.tick();
    if (!this.removed) {
        this.setSprite(this.spriteSet.get(Math.min(this.age + 1, 32), 32));
    }
}


		@Override
	public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {
		Quaternionf camRot = renderInfo.rotation();
		// 备份原四元数
		float ox = camRot.x, oy = camRot.y, oz = camRot.z, ow = camRot.w;
		// 提取绕 Y 轴的分量（水平朝向），丢弃绕 X 轴的俯仰分量
		float yawHalf = 2.0F * (float) Math.atan2(oy, ow) / 2.0F;  // 即 atan2(oy, ow)
		camRot.set(0.0F, (float) Math.sin(yawHalf), 0.0F, (float) Math.cos(yawHalf));
		super.render(buffer, renderInfo, partialTicks);
		// 还原，避免污染其他粒子的渲染
		camRot.set(ox, oy, oz, ow);
	}
}