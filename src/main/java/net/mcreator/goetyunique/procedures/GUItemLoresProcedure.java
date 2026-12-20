package net.mcreator.goetyunique.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;

public class GUItemLoresProcedure {
	public static String execute(ItemStack itemstack) {
		String crchestplate1 = "";
		if (itemstack.getItem() == GoetyUniqueModItems.POWER_BOW.get()) {
			return "\u00A78" + Component.translatable("info.goety_unique.power_bow").getString();
		}
		if (itemstack.getItem() == GoetyUniqueModItems.ELITE_POWER_BOW.get()) {
			return "\u00A76" + Component.translatable("info.goety_unique.elite_power_bow").getString();
		}
		if (itemstack.getItem() == GoetyUniqueModItems.SOUL_CROSSBOW.get()) {
			return "\u00A78" + Component.translatable("info.goety_unique.soul_crossbow").getString();
		}
		if (itemstack.getItem() == GoetyUniqueModItems.VOIDED_ARROW.get()) {
			return "\u00A78" + (Component.translatable("info.goety_unique.voided_arrow").getString() + ""
					+ ("\n" + ("\u00A79" + (Component.translatable("info.goety_unique.thundering_arrow_amplifier").getString() + "" + (new java.text.DecimalFormat("##.##").format(1 + itemstack.getOrCreateTag().getDouble("amplifier")) + "" + ("\n"
							+ ("\u00A79" + (Component.translatable("info.goety_unique.thundering_arrow_duration").getString() + "" + new java.text.DecimalFormat("##.##").format(5 + 2 * itemstack.getOrCreateTag().getDouble("duration"))))))))));
		}
		if (itemstack.getItem() == GoetyUniqueModItems.LIGHTNING_QUIVER.get()) {
			return Component.translatable("info.goety_unique.quiver_arrows").getString() + "" + new java.text.DecimalFormat("##.##").format(itemstack.getOrCreateTag().getDouble("arrows"));
		}
		if (itemstack.getItem() == GoetyUniqueModItems.VOID_QUIVER.get()) {
			return Component.translatable("info.goety_unique.quiver_arrows").getString() + "" + new java.text.DecimalFormat("##.##").format(itemstack.getOrCreateTag().getDouble("arrows"));
		}
		if (itemstack.getItem() == GoetyUniqueModItems.THUNDERING_ARROW.get()) {
			return "\u00A78" + (Component.translatable("info.goety_unique.thundering_arrow").getString() + ""
					+ ("\n" + ("\u00A79" + (Component.translatable("info.goety_unique.thundering_arrow_amplifier").getString() + "" + (new java.text.DecimalFormat("##.##").format(1 + itemstack.getOrCreateTag().getDouble("amplifier")) + ""
							+ ("\n" + ("\u00A79" + (Component.translatable("info.goety_unique.thundering_arrow_duration").getString() + "" + new java.text.DecimalFormat("##.##").format(2 + itemstack.getOrCreateTag().getDouble("duration"))))))))));
		}
		if (itemstack.getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()) {
			return ("\u00A75" + Component.translatable("info.goety_unique.call_of_the_void1").getString()) + ""
					+ ("\n" + (Component.translatable("info.goety_unique.call_of_the_void2").getString() + "" + new java.text.DecimalFormat("##.##").format(itemstack.getOrCreateTag().getDouble("ShotsToTrigger"))));
		}
		return "";
	}
}