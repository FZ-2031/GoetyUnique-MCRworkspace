package net.mcreator.goetyunique.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeMod;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.goetyunique.procedures.DarkshardGiveEffectProcedure;


import java.util.List;

import javax.annotation.Nullable;

import java.util.UUID;

public class DarkshardItem extends SwordItem {

	private static final UUID REACH_UUID = UUID.fromString("b3a1c2d4-5e6f-4a7b-8c9d-0e1f2a3b4c5d");

	public DarkshardItem() {
		super(new Tier() {
			public int getUses() {
				return 600;
			}

			public float getSpeed() {
				return 4f;
			}

			public float getAttackDamageBonus() {
				return 4f;
			}

			public int getLevel() {
				return 0;
			}

			public int getEnchantmentValue() {
				return 15;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(Blocks.AMETHYST_CLUSTER));
			}
		}, 3, -3.4f, new Item.Properties());
	}

	@Override
	public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, level, tooltip, flag);
		tooltip.add(Component.translatable("info.goety_unique.darkshard"));
		tooltip.add(Component.translatable("info.goety_unique.darkshard2"));
	}

	@Override
	public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
		Multimap<Attribute, AttributeModifier> map = super.getAttributeModifiers(slot, stack);
		if (slot == EquipmentSlot.MAINHAND) {
			HashMultimap<Attribute, AttributeModifier> copy = HashMultimap.create(map);
			copy.put(ForgeMod.ENTITY_REACH.get(),
					new AttributeModifier(REACH_UUID, "Darkshard entity reach", 1.0D, AttributeModifier.Operation.ADDITION));
			return copy;
		}
		return map;
	}
		@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		Level world = entity.level();
		net.mcreator.goetyunique.procedures.DarkshardGiveEffectProcedure.execute(world, x, y, z, entity, sourceentity, itemstack);
		return retval;
	}

}
