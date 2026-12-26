package net.mcreator.goetyunique.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.network.chat.Component;

import net.minecraftforge.common.ForgeMod;

import net.mcreator.goetyunique.procedures.DarkshardGiveEffectProcedure;

import java.util.List;
import java.util.UUID;

public class BroadswordItem extends SwordItem {

	/** 固定 UUID：保证重复装备/卸下时修饰符正确叠加与移除，不要每次运行随机生成 */
	private static final UUID ENTITY_REACH_UUID = UUID.fromString("7c2d9b41-3e5a-4f86-9d10-2b6c8a4e1f73");

	private final Multimap<Attribute, AttributeModifier> reachModifiers;

	public BroadswordItem() {
		super(new Tier() {
			public int getUses() {
				return 1561;
			}
			public float getSpeed() {
				return 4f;
			}
			public float getAttackDamageBonus() {
				return 6f;
			}
			public int getLevel() {
				return 3;
			}
			public int getEnchantmentValue() {
				return 15;
			}
			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(Items.IRON_INGOT));
			}
		}, 3, -3.4f, new Item.Properties());

		ImmutableMultimap.Builder<Attribute, AttributeModifier> _builder = ImmutableMultimap.builder();
		_builder.put(ForgeMod.ENTITY_REACH.get(),
				new AttributeModifier(ENTITY_REACH_UUID, "Broadsword entity reach", 1.0D, AttributeModifier.Operation.ADDITION));
		this.reachModifiers = _builder.build();
	}

	@Override
	public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
		if (slot == EquipmentSlot.MAINHAND) {
			ImmutableMultimap.Builder<Attribute, AttributeModifier> _builder = ImmutableMultimap.builder();
			_builder.putAll(super.getDefaultAttributeModifiers(slot));  // 保留原有的攻击力/攻击速度
			_builder.putAll(this.reachModifiers);                       // 追加 +1 实体交互距离
			return _builder.build();
		}
		return super.getDefaultAttributeModifiers(slot);
	}

	@Override
	public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
		DarkshardGiveEffectProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity, sourceentity, itemstack);
		return retval;
	}

	@Override
	public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, level, list, flag);
		list.add(Component.translatable("info.goety_unique.darkshard"));
	}
}
