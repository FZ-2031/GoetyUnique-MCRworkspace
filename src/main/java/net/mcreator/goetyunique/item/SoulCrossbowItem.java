
package net.mcreator.goetyunique.item;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.network.chat.Component;

import net.mcreator.goetyunique.procedures.SoulCrossbowShootProcedure;
import net.mcreator.goetyunique.procedures.SoulCrossbowPullProcedure;
import net.mcreator.goetyunique.procedures.SoulCrossbowGetSoulsProcedure;
import net.mcreator.goetyunique.procedures.GUItemLoresProcedure;

import java.util.List;

public class SoulCrossbowItem extends CrossbowItem {
	public SoulCrossbowItem() {
		super(new Item.Properties().durability(400).rarity(Rarity.UNCOMMON));
	}

	@Override
	public UseAnim getUseAnimation(ItemStack itemstack) {
		return UseAnim.CROSSBOW;
	}

	@Override
	public int getEnchantmentValue() {
		return 20;
	}

	@Override
	public int getUseDuration(ItemStack itemstack) {
		return 72000;
	}

	@Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
    ItemStack itemstack = entity.getItemInHand(hand);
    entity.startUsingItem(hand);
    SoulCrossbowShootProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
    return InteractionResultHolder.consume(itemstack);
   }


	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		SoulCrossbowPullProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
	}

	// 管松开右键（MCreator"停止使用物品"触发器生成的原方法，恢复它）
@Override
public void releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
    super.releaseUsing(itemstack, world, entity, time);
    if (!world.isClientSide() && entity instanceof Player && CrossbowItem.isCharged(itemstack)) {
        SoulCrossbowGetSoulsProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
    }
}

// 管滚轮切换等强制中断（Forge 1.20.1 三参数签名）
@Override
public void onStopUsing(ItemStack itemstack, LivingEntity entity, int time) {
    super.onStopUsing(itemstack, entity, time);
    if (!entity.level().isClientSide() && entity instanceof Player && CrossbowItem.isCharged(itemstack)) {
        SoulCrossbowGetSoulsProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
    }
}


	    @Override
    public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        Entity entity = itemstack.getEntityRepresentation();
        String hoverText = GUItemLoresProcedure.execute(itemstack);
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add(Component.literal(line));
            }
        }
    }
}