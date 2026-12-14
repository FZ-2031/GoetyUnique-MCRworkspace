package net.mcreator.goetyunique;

import com.google.gson.JsonObject;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

import javax.annotation.Nullable;
import java.util.List;

/**
 * 箭袋修补配方：自定义配方类型 goetyunique:quiver_repair
 * JSON 放在 data/goetyunique/recipes/*.json，格式：
 * {
 *   "type": "goetyunique:quiver_repair",
 *   "quiver":       { "item": "goetyunique:void_quiver" },
 *   "stacked_item": { "tag": "minecraft:arrows" },
 *   "single_item":  { "item": "minecraft:leather" }
 * }
 * 三项都支持 "item"（精确物品）和 "tag"（物品标签）。
 * 本类不 import 任何 MCreator 元素类，重新生成代码不会影响它。
 */
@Mod.EventBusSubscriber(modid = "goety_unique", bus = Mod.EventBusSubscriber.Bus.MOD)
public class QuiverRepairRecipes {

    public static final RecipeType<QuiverRepair> TYPE = new RecipeType<>() {};
    public static final Serializer SERIALIZER = new Serializer();

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.RECIPE_TYPES,
                helper -> helper.register(new ResourceLocation("goety_unique", "quiver_repair"), TYPE));
        event.register(ForgeRegistries.Keys.RECIPE_SERIALIZERS,
                helper -> helper.register(new ResourceLocation("goety_unique", "quiver_repair"), SERIALIZER));
    }

    // ==================== 配方本体 ====================

    public static class QuiverRepair implements Recipe<Container> {
        private final ResourceLocation id;
        public final Ingredient quiver;
        public final Ingredient stackedItem;
        public final Ingredient singleItem;

        public QuiverRepair(ResourceLocation id, JsonObject json) {
            this(id,
                    Ingredient.fromJson(json.get("quiver")),
                    Ingredient.fromJson(json.get("stacked_item")),
                    Ingredient.fromJson(json.get("single_item")));
        }

        public QuiverRepair(ResourceLocation id, Ingredient quiver, Ingredient stacked, Ingredient single) {
            this.id = id;
            this.quiver = quiver;
            this.stackedItem = stacked;
            this.singleItem = single;
        }

        public boolean quiverMatches(ItemStack stack)  { return quiver.test(stack); }
        public boolean stackedMatches(ItemStack stack) { return stackedItem.test(stack); }
        public boolean singleMatches(ItemStack stack)  { return singleItem.test(stack); }

        /** 用于展示的"样例"物品（tag 取第一个注册项）。判定请用 matches 系列，别和样例做相等比较 */
        public ItemStack stackedSample() { ItemStack[] s = stackedItem.getItems(); return s.length > 0 ? s[0] : ItemStack.EMPTY; }
        public ItemStack singleSample()  { ItemStack[] s = singleItem.getItems();  return s.length > 0 ? s[0] : ItemStack.EMPTY; }

        // ---- Recipe 接口的空实现（我们不通过合成台使用它）----

        @Override public boolean matches(Container container, Level level) { return false; }
        @Override public ItemStack assemble(Container container, RegistryAccess access) { return ItemStack.EMPTY; }
        @Override public boolean canCraftInDimensions(int width, int height) { return true; }
        @Override public ItemStack getResultItem(RegistryAccess access) { return ItemStack.EMPTY; }
        @Override public RecipeSerializer<?> getSerializer() { return SERIALIZER; }
        @Override public RecipeType<?> getType() { return TYPE; }
        @Override public ResourceLocation getId() { return id; }
        @Override public boolean isSpecial() { return true; }
    }

    // ==================== 序列化器 ====================

    public static class Serializer implements RecipeSerializer<QuiverRepair> {
        @Override
        public QuiverRepair fromJson(ResourceLocation id, JsonObject json) {
            return new QuiverRepair(id, json);
        }

        @Override
        public QuiverRepair fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            return new QuiverRepair(id,
                    Ingredient.fromNetwork(buf),
                    Ingredient.fromNetwork(buf),
                    Ingredient.fromNetwork(buf));
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, QuiverRepair recipe) {
            recipe.quiver.toNetwork(buf);
            recipe.stackedItem.toNetwork(buf);
            recipe.singleItem.toNetwork(buf);
        }
    }

    // ==================== 给流程片段调用的静态工具 ====================

    /** 找到中间物品（箭袋）对应的修补配方，找不到返回 null */
    @Nullable
    public static QuiverRepair find(LevelAccessor world, ItemStack quiverStack) {
        if (quiverStack == null || quiverStack.isEmpty()) return null;
        RecipeManager manager = null;
        if (world instanceof Level level) {
            manager = level.getRecipeManager();
        } else if (world instanceof ServerLevelAccessor serverLevel) {
            manager = serverLevel.getServer().getRecipeManager();
        }
        if (manager == null) return null;
        List<QuiverRepair> recipes = manager.getAllRecipesFor(TYPE);
        for (QuiverRepair recipe : recipes) {
            if (recipe.quiverMatches(quiverStack)) return recipe;
        }
        return null;
    }

    /** 值片段：stacked_item 的样例物品（未匹配返回空堆） */
    public static ItemStack getStackedItem(LevelAccessor world, ItemStack quiverStack) {
        QuiverRepair r = find(world, quiverStack);
        return r != null ? r.stackedSample() : ItemStack.EMPTY;
    }

    /** 值片段：single_item 的样例物品（未匹配返回空堆） */
    public static ItemStack getSingleItem(LevelAccessor world, ItemStack quiverStack) {
        QuiverRepair r = find(world, quiverStack);
        return r != null ? r.singleSample() : ItemStack.EMPTY;
    }

    /** 判定片段：候选物品是否符合该箭袋的 stacked_item（支持 tag，推荐用这个判定） */
    public static boolean matchStacked(LevelAccessor world, ItemStack quiverStack, ItemStack candidate) {
        QuiverRepair r = find(world, quiverStack);
        return r != null && r.stackedMatches(candidate);
    }

    /** 判定片段：候选物品是否符合该箭袋的 single_item */
    public static boolean matchSingle(LevelAccessor world, ItemStack quiverStack, ItemStack candidate) {
        QuiverRepair r = find(world, quiverStack);
        return r != null && r.singleMatches(candidate);
    }
}
