package net.mcreator.goetyunique.item;

import com.Polarice3.Goety.api.items.armor.ISoulDiscount;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.ChatFormatting;                       // ← 新增
import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;          // ← 新增
import net.minecraft.world.entity.ai.attributes.AttributeModifier;  // ← 新增
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.Minecraft;

import net.mcreator.goetyunique.client.model.ModelCursedKnightArmorNewModel;

import java.util.function.Consumer;                        // ← 新增（改动用途）
import java.util.Map;
import java.util.List;
import java.util.Collections;

public abstract class CursedRangerItem extends ArmorItem implements ISoulDiscount {
	public CursedRangerItem(ArmorItem.Type type, Item.Properties properties) {
		super(new ArmorMaterial() {
			@Override
			public int getDurabilityForType(ArmorItem.Type type) {
				return new int[]{13, 15, 16, 11}[type.getSlot().getIndex()] * 15;
			}

			@Override
			public int getDefenseForType(ArmorItem.Type type) {
				return new int[]{2, 5, 11, 2}[type.getSlot().getIndex()];
			}

			@Override
			public int getEnchantmentValue() {
				return 20;
			}

			@Override
			public SoundEvent getEquipSound() {
				return ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.armor.equip_iron"));
			}

			@Override
			public Ingredient getRepairIngredient() {
				return Ingredient.of(ForgeRegistries.ITEMS.getValue(new ResourceLocation("goety", "cursed_ingot")));
			}

			@Override
			public String getName() {
				return "cursed_ranger";
			}

			@Override
			public float getToughness() {
				return 3f;
			}

			@Override
			public float getKnockbackResistance() {
				return 0.4f;
			}
		}, type, properties);
	}

	// ===== 永不损坏：耐久将尽时钉死在 1，并播放一次损坏反馈 =====
	@Override
	public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, T entity, Consumer<T> onBroken) {
		if (stack.getDamageValue() + amount >= stack.getMaxDamage()) {
			if (stack.getDamageValue() != stack.getMaxDamage() - 1) {
				stack.setDamageValue(stack.getMaxDamage() - 1);
				onBroken.accept(entity);
			}
			return 0;
		}
		return amount;
	}

	// ===== 损坏判定：剩余耐久 = 1 =====
	public boolean isBroken(ItemStack stack) {
		return stack.getDamageValue() >= stack.getMaxDamage() - 1;
	}

	// ===== 损坏时失去全部属性（护甲/韧性/击退抗性）——照抄 Goety 原版 =====
	@Override
	public Multimap<Attribute, AttributeModifier> getAttributeModifiers(EquipmentSlot slot, ItemStack stack) {
		if (isBroken(stack)) {
			return ImmutableMultimap.of();
		}
		return super.getAttributeModifiers(slot, stack);
	}

	// ===== 灵魂折扣：每刻刷新套装缓存 =====
	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
		if (entity instanceof LivingEntity living && LivingEntity.getEquipmentSlotForItem(stack) == EquipmentSlot.CHEST) {
			boolean set = isId(living, EquipmentSlot.HEAD, "goety:cursed_knight_helmet")
					&& isId(living, EquipmentSlot.LEGS, "goety:cursed_knight_leggings")
					&& isId(living, EquipmentSlot.FEET, "goety:cursed_knight_boots");
			stack.getOrCreateTag().putBoolean("GUSetBonus", set);
		}
	}

	private static boolean isId(LivingEntity living, EquipmentSlot slot, String id) {
		return ForgeRegistries.ITEMS.getKey(living.getItemBySlot(slot).getItem()).toString().equals(id);
	}

	// ===== 灵魂折扣：损坏时也视为"失去技能"，不给折扣 =====
	@Override
	public int getSoulDiscount(EquipmentSlot equipmentSlot, ItemStack stack) {
		if (equipmentSlot == EquipmentSlot.CHEST && !isBroken(stack)
				&& stack.getTag() != null && stack.getTag().getBoolean("GUSetBonus")) {
			return 16;
		}
		return 0;
	}

	public static class Chestplate extends CursedRangerItem {
		public Chestplate() {
			super(ArmorItem.Type.CHESTPLATE, new Item.Properties());
		}

		@Override
		public void initializeClient(Consumer<IClientItemExtensions> consumer) {
			consumer.accept(new IClientItemExtensions() {
				@Override
				@OnlyIn(Dist.CLIENT)
				public HumanoidModel getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel defaultModel) {
					HumanoidModel armorModel = new HumanoidModel(new ModelPart(Collections.emptyList(),
							Map.of("body", new ModelCursedKnightArmorNewModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelCursedKnightArmorNewModel.LAYER_LOCATION)).body, "left_arm",
									new ModelCursedKnightArmorNewModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelCursedKnightArmorNewModel.LAYER_LOCATION)).left_arm, "right_arm",
									new ModelCursedKnightArmorNewModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelCursedKnightArmorNewModel.LAYER_LOCATION)).right_arm, "head",
									new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
									"left_leg", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
					armorModel.crouching = living.isShiftKeyDown();
					armorModel.riding = defaultModel.riding;
					armorModel.young = living.isBaby();
					return armorModel;
				}
			});
		}

		@Override
		public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
			super.appendHoverText(itemstack, level, list, flag);
			if (this.isBroken(itemstack)) {
				list.add(Component.translatable("info.goety_unique.damaged").withStyle(ChatFormatting.DARK_RED));
			}
			list.add(Component.translatable("info.goety_unique.cursed_ranger_chestplate1"));
			list.add(Component.translatable("info.goety_unique.cursed_ranger_chestplate2"));
			if (net.minecraft.client.gui.screens.Screen.hasShiftDown()) {
				for (int i = 4; i <= 7; i++) {
					list.add(Component.translatable("info.goety_unique.cursed_ranger_chestplate" + i));
				}
			} else {
				list.add(Component.translatable("info.goety_unique.cursed_ranger_chestplate3"));
			}
		}

		@Override
		public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
			return "goety_unique:textures/entities/cursedchestplate.png";
		}
	}
}
