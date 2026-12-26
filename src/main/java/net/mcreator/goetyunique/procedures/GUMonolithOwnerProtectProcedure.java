package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Mod.EventBusSubscriber
public class GUMonolithOwnerProtectProcedure {

    /** 巨柱搜索/保护半径（范围内有主人的柱子即触发保护） */
    private static final double RANGE = 128.0D;
    /** 32 格内已有自己的柱子 → 不传送 */
    private static final double CLOSE = 32.0D;
    /** 传送后停在玩家 8 格外 */
    private static final double STANDOFF = 8.0D;

    private static final String MONOLITH_ID = "goety:obsidian_monolith";

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        LivingEntity victim = event.getEntity();
        Level level = victim.level();
        if (level.isClientSide())
            return;
        // 三类伤害穿透保护，与本体一致
        if (event.getSource().is(DamageTypes.GENERIC_KILL) || event.getSource().is(DamageTypes.FELL_OUT_OF_WORLD))
            return;

        // 一次性收集玩家名下、范围内的巨柱
        List<Entity> owned = new ArrayList<>();
        for (Entity monolith : level.getEntities(victim, victim.getBoundingBox().inflate(RANGE),
                e -> e.isAlive() && MONOLITH_ID.equals(ForgeRegistries.ENTITY_TYPES.getKey(e.getType()).toString()))) {
            if (monolith instanceof OwnableEntity ownable) {
                UUID ownerId = ownable.getOwnerUUID();
                if (ownerId != null && ownerId.equals(victim.getUUID())) {
                    owned.add(monolith);
                }
            }
        }
        if (owned.isEmpty())
            return;

        event.setCanceled(true);

        // 只有被保护的是玩家才考虑传送
        if (!(victim instanceof Player))
            return;

        // 最近的柱子已在 32 格内 → 就地保护，不动
        Entity nearest = null;
        double best = Double.MAX_VALUE;
        for (Entity m : owned) {
            double d = m.distanceTo(victim);
            if (d < best) {
                best = d;
                nearest = m;
            }
        }
        if (nearest == null || best < CLOSE)
            return;

        teleportTowards(nearest, (Player)victim, best);
    }

    /** 把柱子沿玩家方向传送 (距离 - 8) 格，落到地面方块中心，面朝玩家 */
    private static void teleportTowards(Entity monolith, Player owner, double dist) {
        if (monolith.level().isClientSide() || dist <= STANDOFF)
            return;
        Vec3 from = monolith.position();
        Vec3 dir = owner.position().subtract(from);
        if (dir.lengthSqr() < 1.0E-4D)
            return;
        Vec3 target = from.add(dir.normalize().scale(dist - STANDOFF));

        // 落到方块中心：XZ 取整 +0.5，Y 用高度图找地表，避免嵌进方块或悬空
        int bx = (int) Math.floor(target.x);
        int bz = (int) Math.floor(target.z);
        int by = monolith.level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, bx, bz);

        monolith.fallDistance = 0.0F;
        // 面朝主人
        float yRot = (float) (Math.atan2(dir.z, dir.x) * (180.0D / Math.PI)) - 90.0F;
        monolith.moveTo(bx + 0.5D, by, bz + 0.5D, yRot, 0.0F);
    }
}

