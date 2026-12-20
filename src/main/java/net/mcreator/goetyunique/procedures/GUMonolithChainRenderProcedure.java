package net.mcreator.goetyunique.procedures;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.phys.Vec3;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class GUMonolithChainRenderProcedure {

    /** 与本体渲染器同款贴图和渲染类型 */
    private static final ResourceLocation CHAIN_TEXTURE =
        new ResourceLocation("goety", "textures/entity/monolith/obsidian_monolith_chain.png");
    private static final RenderType CHAIN_RENDER_TYPE = RenderType.entityCutoutNoCull(CHAIN_TEXTURE, false);

    private static final String MONOLITH_ID = "goety:obsidian_monolith";

    /** 主人是使徒时不画——本体渲染器永远会给使徒画锁链，避免重复 */
    private static final String APOSTLE_ID = "goety:apostle";

    private static final double MAX_DIST = 128.0D;

    // ============ Goety 本体锁链渲染的"接管检测"（反射，避免编译期依赖） ============
    // 本体渲染器只在 客户端 clientId 已回填(>-1) 且 !isEmerging() 时才画链。
    // 我们只在它画不了的情况下补画：钻出期间、以及主人进世界超 1 秒后
    // 才生成的巨柱（回填窗口永久关闭，clientId 保持 -1，重进存档也不会画）。
    private static volatile boolean hooksChecked = false;
    private static Class<?> ioOwnedClass, monolithClass;
    private static Method mGetOwnerClientId, mIsEmerging;

    private static void initGoetyHooks() {
        if (hooksChecked)
            return;
        synchronized (GUMonolithChainRenderProcedure.class) {
            if (hooksChecked)
                return;
            try {
                ioOwnedClass = Class.forName("com.Polarice3.Goety.api.entities.IOwned");
                mGetOwnerClientId = ioOwnedClass.getMethod("getOwnerClientId");
            } catch (Throwable ignored) {
            }
            try {
                monolithClass = Class.forName("com.Polarice3.Goety.common.entities.neutral.AbstractMonolith");
                mIsEmerging = monolithClass.getMethod("isEmerging");
            } catch (Throwable ignored) {
            }
            hooksChecked = true;
        }
    }

    /** 返回 true = Goety 本体会画这条链，我们跳过；false = 本体画不了，我们补位 */
    private static boolean goetyWillDraw(Entity e) {
        initGoetyHooks();
        if (ioOwnedClass != null && ioOwnedClass.isInstance(e)) {
            try {
                int clientId = (Integer) mGetOwnerClientId.invoke(e);
                if (clientId <= -1)
                    return false; // clientId 未回填：本体这个会话永远不画 → 我们画
                // clientId 已回填：钻出期间本体还不画 → 我们画；钻出后本体接管 → 跳过
                if (monolithClass != null && monolithClass.isInstance(e))
                    return !(Boolean) mIsEmerging.invoke(e);
                return true;
            } catch (Throwable ignored) {
                return false;
            }
        }
        return false;
    }

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES)
            return;
        // 贴图在 Goety jar 里，没装就不画（避免紫黑棋盘格）
        if (ModList.get() == null || !ModList.get().isLoaded("goety"))
            return;
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null || mc.player == null)
            return;
        Vec3 camPos = mc.gameRenderer.getMainCamera().getPosition();
        PoseStack.Pose pose = event.getPoseStack().last();
        MultiBufferSource.BufferSource buffer = mc.renderBuffers().bufferSource();
        float pt = event.getPartialTick();

        // ClientLevel 没有 getEntity(UUID)，手动建 UUID -> 实体索引
        Map<UUID, Entity> byUuid = new HashMap<>();
        for (Entity ent : level.entitiesForRendering())
            byUuid.put(ent.getUUID(), ent);

        for (Entity e : byUuid.values()) {
            if (!(e instanceof OwnableEntity ownable))
                continue;
            if (!MONOLITH_ID.equals(ForgeRegistries.ENTITY_TYPES.getKey(e.getType()).toString()))
                continue;
            UUID ownerId = ownable.getOwnerUUID();
            if (ownerId == null)
                continue;
            Entity owner = byUuid.get(ownerId);
            if (!(owner instanceof LivingEntity) || !owner.isAlive())
                continue;
            // 主人是使徒时不画——本体渲染器已经会给使徒画锁链，避免重复
            if (APOSTLE_ID.equals(ForgeRegistries.ENTITY_TYPES.getKey(owner.getType()).toString()))
                continue;
            // Goety 本体会画的情况交给本体，我们只补它画不了的窗口
            if (goetyWillDraw(e))
                continue;

            // 与本体渲染器完全一致的几何：两端锚身体中心，面向摄像机，半宽 0.25
            Vec3 start = e.getPosition(pt).add(0.0D, e.getBbHeight() / 2.0D, 0.0D);
            if (camPos.distanceToSqr(start) > MAX_DIST * MAX_DIST)
                continue;
            Vec3 end = owner.getPosition(pt).add(0.0D, owner.getBbHeight() / 2.0D, 0.0D);
            Vec3 offset = end.subtract(start);
            Vec3 sight = start.subtract(camPos);
            Vec3 side = offset.cross(sight).normalize().scale(0.25D);

            // UV 流动：u 随年龄滚动，v 按距离 ×2 拉伸
            float age = e.tickCount + pt;
            float uOffset = -age * 0.06F;
            float uEnd = (float) (offset.length() * 2.0D) + uOffset;

            VertexConsumer vc = buffer.getBuffer(CHAIN_RENDER_TYPE);
            vertex(vc, pose, start.add(side), uOffset, 0.0F);
            vertex(vc, pose, start.subtract(side), uOffset, 1.0F);
            vertex(vc, pose, end.subtract(side), uEnd, 1.0F);
            vertex(vc, pose, end.add(side), uEnd, 0.0F);
        }
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, Vec3 worldPos, float u, float v) {
        Vec3 rel = worldPos.subtract(Minecraft.getInstance().gameRenderer.getMainCamera().getPosition());
        consumer.vertex(pose.pose(), (float) rel.x, (float) rel.y, (float) rel.z)
            .color(255, 255, 255, 255)
            .uv(u, v)
            .overlayCoords(OverlayTexture.NO_OVERLAY)
            .uv2(15728880)
            .normal(pose.normal(), 0.0F, 1.0F, 0.0F)
            .endVertex();
    }
}
