package net.mcreator.goetyunique;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GoetyUniqueMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SoulBoltMagicDamage {

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        DamageSource src = event.getSource();

        // ① 必须首先是"弹射物伤害"，这条同时是防递归的关键
        if (!src.is(DamageTypeTags.IS_PROJECTILE)) {
            return;
        }
        // ② 直接源实体必须是灵魂弩箭（换成你实际的实体类名）
        if (!(src.getDirectEntity() instanceof net.mcreator.goetyunique.entity.SoulBoltEntity)) {
            return;
        }

        Entity owner = src.getEntity();          // 发射者，可能为 null
        LivingEntity target = event.getEntity();
        float amount = event.getAmount();        // 护甲减免前的原始伤害

        event.setCanceled(true);                 // 取消物理伤害
        target.invulnerableTime = 0;             // 清无敌帧，确保下面这刀一定落地
        target.hurt(target.damageSources().indirectMagic(src.getDirectEntity(), owner), amount);
    }
}
