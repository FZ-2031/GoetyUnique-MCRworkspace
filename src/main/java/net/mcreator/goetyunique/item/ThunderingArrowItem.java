package net.mcreator.goetyunique.item;

import net.mcreator.goetyunique.entity.ThunderArrowEntity;
import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.goetyunique.procedures.GUItemLoresProcedure;

import java.util.List;



public class ThunderingArrowItem extends ArrowItem {

    /** 效果等级：0 = I，1 = II，2 = III */
    public static final String NBT_AMPLIFIER = "amplifier";
    /** 效果持续秒数（注意是秒，不是 tick，配合 effect give 用） */
    public static final String NBT_DURATION = "duration";

    public static final int DEFAULT_AMPLIFIER = 0;
    public static final int DEFAULT_DURATION = 10;

    public ThunderingArrowItem() {
        super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter) {
        ThunderArrowEntity arrow = new ThunderArrowEntity(
                GoetyUniqueModEntities.THUNDER_ARROW.get(), shooter, level);

        CompoundTag data = arrow.getPersistentData();
        data.putInt(NBT_AMPLIFIER, getAmplifier(stack));
        data.putInt(NBT_DURATION, getDuration(stack));

        return arrow;
    }

    public static int getAmplifier(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? DEFAULT_AMPLIFIER
                : (tag.contains(NBT_AMPLIFIER) ? tag.getInt(NBT_AMPLIFIER) : DEFAULT_AMPLIFIER);
    }

    public static int getDuration(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        int value = tag == null ? DEFAULT_DURATION
                : (tag.contains(NBT_DURATION) ? tag.getInt(NBT_DURATION) : DEFAULT_DURATION);
        return value > 0 ? value : DEFAULT_DURATION;
    }

    /** 造一支带等级的箭 */
    public static ItemStack makeArrow(int amplifier) {
        return makeArrow(amplifier, DEFAULT_DURATION);
    }

    /** 造一支带等级 + 时长的箭（箭袋就用这个） */
    public static ItemStack makeArrow(int amplifier, int durationSeconds) {
        ItemStack stack = new ItemStack(GoetyUniqueModItems.THUNDERING_ARROW.get());
        CompoundTag tag = stack.getOrCreateTag();
        if (amplifier != DEFAULT_AMPLIFIER) {
            tag.putInt(NBT_AMPLIFIER, amplifier);
        }
        if (durationSeconds != DEFAULT_DURATION) {
            tag.putInt(NBT_DURATION, durationSeconds);
        }
        return stack;
    }
        @Override
	public void appendHoverText(ItemStack itemstack, Level level, List<net.minecraft.network.chat.Component> list, TooltipFlag flag) {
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