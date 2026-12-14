package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.damagesource.DamageTypes;


import java.util.UUID;

@Mod.EventBusSubscriber
public class GUMonolithOwnerProtectProcedure {

    /** 保护半径改为 32 格 */
    private static final double RANGE = 32.0D;

    private static final String MONOLITH_ID = "goety:obsidian_monolith";

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        // 启示录已加载时不生效（保护逻辑让给它）
        if (ModList.get() != null && ModList.get().isLoaded("goety_revelation"))
            return;
        LivingEntity victim = event.getEntity();
        Level level = victim.level();
        if (level.isClientSide())
            return;
        // 三类伤害穿透保护，与本体一致
        if (event.getSource().is(DamageTypes.GENERIC_KILL) || event.getSource().is(DamageTypes.FELL_OUT_OF_WORLD))
            return;
        for (Entity monolith : level.getEntities(victim, victim.getBoundingBox().inflate(RANGE),
                e -> e.isAlive() && MONOLITH_ID.equals(ForgeRegistries.ENTITY_TYPES.getKey(e.getType()).toString()))) {
            if (monolith instanceof OwnableEntity ownable) {
                UUID ownerId = ownable.getOwnerUUID();
                if (ownerId != null && ownerId.equals(victim.getUUID())) {
                    event.setCanceled(true);
                    return;
                }
            }
        }
    }
}
