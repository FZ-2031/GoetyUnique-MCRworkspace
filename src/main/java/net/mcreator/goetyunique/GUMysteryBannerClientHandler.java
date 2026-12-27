package net.mcreator.goetyunique;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;

/**
 * 神秘旗帜客户端渲染缩放：与服务端碰撞箱倍率严格一致（1.5 × (1 + 强化等级)），
 * 保证"看起来能过就真能过"。必须与 MysteryBannerHandler 分文件——
 * 渲染事件类在客户端包，专用服务器加载该类会崩溃。
 */
@Mod.EventBusSubscriber(modid = "goety_unique", value = Dist.CLIENT)
public class GUMysteryBannerClientHandler {

	@SubscribeEvent
	public static void onRender(RenderLivingEvent.Pre<?, ?> event) {
		ItemStack head = event.getEntity().getItemBySlot(EquipmentSlot.HEAD);
		if (head.getItem() == GoetyUniqueModItems.MYSTERY_BANNER.get()) {
			float s = 1.5F * (1 + head.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()));
			event.getPoseStack().scale(s, s, s);
		}
	}
}
