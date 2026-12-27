package net.mcreator.goetyunique.item;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.tags.ITag;
import net.mcreator.goetyunique.procedures.GURaidCaptainPromotionProcedure;




public class CaptainSpawnerItem extends Item {

	private static final TagKey<EntityType<?>> CAPABLE_TAG = TagKey.create(
			Registries.ENTITY_TYPE,
			new ResourceLocation("goety_unique", "raid_captain_capable_illagers"));

	public CaptainSpawnerItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));
	}

	@Override
	@OnlyIn(Dist.CLIENT)
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}

@Override
	public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
		super.appendHoverText(itemstack, level, list, flag);
		list.add(Component.translatable("item.goety_unique.captain_spawner.description_0"));
		list.add(Component.translatable("item.goety_unique.captain_spawner.description_1"));
	}


	/** 右键方块：在点击面外侧生成随机合格实体，并当场升级 */
	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		Player player = context.getPlayer();
		if (!level.isClientSide() && player != null) {
			BlockPos spawnPos = context.getClickedPos().relative(context.getClickedFace());
			Entity spawned = spawnRandomCapable(level, spawnPos);
			if (spawned == null)
				return InteractionResult.FAIL;
			GURaidCaptainPromotionProcedure.execute((ServerLevel) level, spawned);
			if (!player.getAbilities().instabuild)
				context.getItemInHand().shrink(1);
		}
		return InteractionResult.SUCCESS;
	}

	/** 右键实体：标签匹配且未升级过，则直接升级 */
		/** 右键实体：标签匹配且头上没戴神秘旗帜，则直接升级 */
	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
		if (!player.level().isClientSide()) {
			if (target.getType().is(CAPABLE_TAG)
					&& !(target.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof MysteryBannerItem)) {
				GURaidCaptainPromotionProcedure.execute((ServerLevel) player.level(), target);
				if (!player.getAbilities().instabuild)
					stack.shrink(1);
				return InteractionResult.SUCCESS;
			}
			return InteractionResult.PASS;
		}
		return InteractionResult.SUCCESS;
	}


	private Entity spawnRandomCapable(Level level, BlockPos pos) {
		if (!(level instanceof ServerLevel serverLevel))
			return null;
		ITag<EntityType<?>> tag = ForgeRegistries.ENTITY_TYPES.tags().getTag(CAPABLE_TAG);
		if (!tag.isBound() || tag.isEmpty())
			return null;
		EntityType<?> type = tag.getRandomElement(serverLevel.random).orElse(null);
		if (type == null)
			return null;
		return type.spawn(serverLevel, pos, MobSpawnType.COMMAND);
	}

}
