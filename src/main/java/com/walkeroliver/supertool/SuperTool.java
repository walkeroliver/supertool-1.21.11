package com.walkeroliver.supertool;

import java.util.Map;
import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(SuperTool.MODID)
public class SuperTool {
    public static final String MODID = "supertool";

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    private static final TagKey<Item> SUPER_INGOT_TOOL_MATERIALS = itemTag("super_ingot_tool_materials");
    private static final TagKey<Item> X_RAY_TOOL_MATERIALS = itemTag("x_ray_tool_materials");
    private static final TagKey<Item> SUPER_X_RAY_TOOL_MATERIALS = itemTag("super_x_ray_tool_materials");
    private static final TagKey<Item> ULTRA_TOOL_MATERIALS = itemTag("ultra_tool_materials");
    private static final TagKey<Block> PAXEL_MINEABLE = TagKey.create(Registries.BLOCK, id("mineable/paxel"));

    private static final ToolMaterial X_RAY_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 3000, 8.0F, 5.0F, 14, X_RAY_TOOL_MATERIALS);
    private static final ToolMaterial SUPER_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 5000, 10.0F, 6.0F, 18, SUPER_INGOT_TOOL_MATERIALS);
    private static final ToolMaterial SUPER_X_RAY_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 7500, 12.0F, 7.0F, 22, SUPER_X_RAY_TOOL_MATERIALS);
    private static final ToolMaterial ULTRA_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 10000, 14.0F, 8.0F, 25, ULTRA_TOOL_MATERIALS);

    private static final ArmorMaterial X_RAY_ARMOR = armorMaterial("x_ray_armor", X_RAY_TOOL_MATERIALS, 55, 6, 14, 4.0F);
    private static final ArmorMaterial SUPER_ARMOR = armorMaterial("super_ingot_armor", SUPER_INGOT_TOOL_MATERIALS, 72, 8, 18, 5.0F);
    private static final ArmorMaterial SUPER_X_RAY_ARMOR = armorMaterial("super_x_ray_armor", SUPER_X_RAY_TOOL_MATERIALS, 88, 9, 22, 6.0F);
    private static final ArmorMaterial ULTRA_ARMOR = armorMaterial("ultra_armor", ULTRA_TOOL_MATERIALS, 110, 10, 25, 8.0F);

    public static final DeferredBlock<Block> SUPER_INGOT_BLOCK = BLOCKS.registerSimpleBlock("super_ingot_block", SuperTool::metalBlockProperties);
    public static final DeferredBlock<Block> SUPER_INGOT_ORE = BLOCKS.registerSimpleBlock("super_ingot_ore", SuperTool::oreBlockProperties);
    public static final DeferredBlock<Block> X_RAY_BLOCK = BLOCKS.registerSimpleBlock("x_ray_block", SuperTool::metalBlockProperties);
    public static final DeferredBlock<Block> X_RAY_ORE = BLOCKS.registerSimpleBlock("x_ray_ore", SuperTool::oreBlockProperties);
    public static final DeferredBlock<Block> SUPER_X_RAY_BLOCK = BLOCKS.registerSimpleBlock("super_x_ray_block", SuperTool::metalBlockProperties);
    public static final DeferredBlock<Block> ULTRA_BLOCK = BLOCKS.registerSimpleBlock("ultra_block", SuperTool::metalBlockProperties);

    public static final DeferredItem<BlockItem> SUPER_INGOT_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("super_ingot_block", SUPER_INGOT_BLOCK);
    public static final DeferredItem<BlockItem> SUPER_INGOT_ORE_ITEM = ITEMS.registerSimpleBlockItem("super_ingot_ore", SUPER_INGOT_ORE);
    public static final DeferredItem<BlockItem> X_RAY_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("x_ray_block", X_RAY_BLOCK);
    public static final DeferredItem<BlockItem> X_RAY_ORE_ITEM = ITEMS.registerSimpleBlockItem("x_ray_ore", X_RAY_ORE);
    public static final DeferredItem<BlockItem> SUPER_X_RAY_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("super_x_ray_block", SUPER_X_RAY_BLOCK);
    public static final DeferredItem<BlockItem> ULTRA_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("ultra_block", ULTRA_BLOCK);

    public static final DeferredItem<Item> SUPER_INGOT = ITEMS.registerSimpleItem("super_ingot", Item.Properties::new);
    public static final DeferredItem<Item> X_RAY = ITEMS.registerSimpleItem("x_ray", Item.Properties::new);
    public static final DeferredItem<Item> SUPER_X_RAY = ITEMS.registerSimpleItem("super_x_ray", Item.Properties::new);
    public static final DeferredItem<Item> ULTRA = ITEMS.registerSimpleItem("ultra", Item.Properties::new);
    public static final DeferredItem<Item> SUPERTOOL_TAB_ICON = ITEMS.registerSimpleItem("supertool_tab_icon", Item.Properties::new);

    public static final DeferredItem<Item> SUPER_INGOT_PICKAXE = pickaxe("super_ingot_pickaxe", SUPER_MATERIAL);
    public static final DeferredItem<Item> SUPER_INGOT_AXE = axe("super_ingot_axe", SUPER_MATERIAL);
    public static final DeferredItem<Item> SUPER_INGOT_SHOVEL = shovel("super_ingot_shovel", SUPER_MATERIAL);
    public static final DeferredItem<Item> SUPER_INGOT_HOE = hoe("super_ingot_hoe", SUPER_MATERIAL);
    public static final DeferredItem<Item> SUPER_INGOT_SWORD = sword("super_ingot_sword", SUPER_MATERIAL);

    public static final DeferredItem<Item> X_RAY_PICKAXE = pickaxe("x_ray_pickaxe", X_RAY_MATERIAL);
    public static final DeferredItem<Item> X_RAY_AXE = axe("x_ray_axe", X_RAY_MATERIAL);
    public static final DeferredItem<Item> X_RAY_SHOVEL = shovel("x_ray_shovel", X_RAY_MATERIAL);
    public static final DeferredItem<Item> X_RAY_HOE = hoe("x_ray_hoe", X_RAY_MATERIAL);
    public static final DeferredItem<Item> X_RAY_SWORD = sword("x_ray_sword", X_RAY_MATERIAL);

    public static final DeferredItem<Item> SUPER_X_RAY_PICKAXE = pickaxe("super_x_ray_pickaxe", SUPER_X_RAY_MATERIAL);
    public static final DeferredItem<Item> SUPER_X_RAY_AXE = axe("super_x_ray_axe", SUPER_X_RAY_MATERIAL);
    public static final DeferredItem<Item> SUPER_X_RAY_SHOVEL = shovel("super_x_ray_shovel", SUPER_X_RAY_MATERIAL);
    public static final DeferredItem<Item> SUPER_X_RAY_HOE = hoe("super_x_ray_hoe", SUPER_X_RAY_MATERIAL);
    public static final DeferredItem<Item> SUPER_X_RAY_SWORD = sword("super_x_ray_sword", SUPER_X_RAY_MATERIAL);

    public static final DeferredItem<Item> ULTRA_PICKAXE = pickaxe("ultra_pickaxe", ULTRA_MATERIAL);
    public static final DeferredItem<Item> ULTRA_AXE = axe("ultra_axe", ULTRA_MATERIAL);
    public static final DeferredItem<Item> ULTRA_SHOVEL = shovel("ultra_shovel", ULTRA_MATERIAL);
    public static final DeferredItem<Item> ULTRA_HOE = hoe("ultra_hoe", ULTRA_MATERIAL);
    public static final DeferredItem<Item> ULTRA_SWORD = sword("ultra_sword", ULTRA_MATERIAL);

    public static final DeferredItem<PaxelItem> X_RAY_PAXEL = paxel("x_ray_paxel", X_RAY_MATERIAL, 9.0F);
    public static final DeferredItem<PaxelItem> SUPER_PAXEL = paxel("super_paxel", SUPER_MATERIAL, 12.0F);
    public static final DeferredItem<PaxelItem> SUPER_X_RAY_PAXEL = paxel("super_xray_paxel", SUPER_X_RAY_MATERIAL, 15.0F);
    public static final DeferredItem<PaxelItem> ULTRA_PAXEL = paxel("ultra_paxel", ULTRA_MATERIAL, 18.0F);
    public static final DeferredItem<PaxelItem> HYPER_PAXEL = paxel("hyper_paxel", ULTRA_MATERIAL, 24.0F);

    public static final DeferredItem<Item> SUPER_INGOT_ARMOR_HELMET = armor("super_ingot_armor_helmet", SUPER_ARMOR, ArmorType.HELMET);
    public static final DeferredItem<Item> SUPER_INGOT_ARMOR_CHESTPLATE = armor("super_ingot_armor_chestplate", SUPER_ARMOR, ArmorType.CHESTPLATE);
    public static final DeferredItem<Item> SUPER_INGOT_ARMOR_LEGGINGS = armor("super_ingot_armor_leggings", SUPER_ARMOR, ArmorType.LEGGINGS);
    public static final DeferredItem<Item> SUPER_INGOT_ARMOR_BOOTS = armor("super_ingot_armor_boots", SUPER_ARMOR, ArmorType.BOOTS);

    public static final DeferredItem<Item> X_RAY_ARMOR_HELMET = armor("x_ray_armor_helmet", X_RAY_ARMOR, ArmorType.HELMET);
    public static final DeferredItem<Item> X_RAY_ARMOR_CHESTPLATE = armor("x_ray_armor_chestplate", X_RAY_ARMOR, ArmorType.CHESTPLATE);
    public static final DeferredItem<Item> X_RAY_ARMOR_LEGGINGS = armor("x_ray_armor_leggings", X_RAY_ARMOR, ArmorType.LEGGINGS);
    public static final DeferredItem<Item> X_RAY_ARMOR_BOOTS = armor("x_ray_armor_boots", X_RAY_ARMOR, ArmorType.BOOTS);

    public static final DeferredItem<Item> SUPER_X_RAY_ARMOR_HELMET = armor("super_x_ray_armor_helmet", SUPER_X_RAY_ARMOR, ArmorType.HELMET);
    public static final DeferredItem<Item> SUPER_X_RAY_ARMOR_CHESTPLATE = armor("super_x_ray_armor_chestplate", SUPER_X_RAY_ARMOR, ArmorType.CHESTPLATE);
    public static final DeferredItem<Item> SUPER_X_RAY_ARMOR_LEGGINGS = armor("super_x_ray_armor_leggings", SUPER_X_RAY_ARMOR, ArmorType.LEGGINGS);
    public static final DeferredItem<Item> SUPER_X_RAY_ARMOR_BOOTS = armor("super_x_ray_armor_boots", SUPER_X_RAY_ARMOR, ArmorType.BOOTS);

    public static final DeferredItem<Item> ULTRA_ARMOR_HELMET = armor("ultra_armor_helmet", ULTRA_ARMOR, ArmorType.HELMET);
    public static final DeferredItem<Item> ULTRA_ARMOR_CHESTPLATE = armor("ultra_armor_chestplate", ULTRA_ARMOR, ArmorType.CHESTPLATE);
    public static final DeferredItem<Item> ULTRA_ARMOR_LEGGINGS = armor("ultra_armor_leggings", ULTRA_ARMOR, ArmorType.LEGGINGS);
    public static final DeferredItem<Item> ULTRA_ARMOR_BOOTS = armor("ultra_armor_boots", ULTRA_ARMOR, ArmorType.BOOTS);

    public static final DeferredItem<Item> SUPER_APPLE = food("super_apple", 8, 1.0F,
            () -> new MobEffectInstance(MobEffects.REGENERATION, 200, 1),
            () -> new MobEffectInstance(MobEffects.ABSORPTION, 2400, 1));
    public static final DeferredItem<Item> SUPER_BEEF = food("super_beef", 8, 1.2F,
            () -> new MobEffectInstance(MobEffects.STRENGTH, 2400, 1),
            () -> new MobEffectInstance(MobEffects.RESISTANCE, 1200, 0));
    public static final DeferredItem<Item> SUPER_CHICKEN = food("super_chicken", 7, 1.0F,
            () -> new MobEffectInstance(MobEffects.SPEED, 2400, 1),
            () -> new MobEffectInstance(MobEffects.JUMP_BOOST, 1200, 1));
    public static final DeferredItem<Item> SUPER_PORK = food("super_pork", 8, 1.2F,
            () -> new MobEffectInstance(MobEffects.RESISTANCE, 1800, 1),
            () -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 3600, 0));

    @SuppressWarnings("unused")
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SUPERTOOL_TAB = CREATIVE_MODE_TABS.register("supertool", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.supertool"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> SUPERTOOL_TAB_ICON.get().getDefaultInstance())
            .displayItems(SuperTool::addCreativeTabItems)
            .build());

    public SuperTool(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    private static TagKey<Item> itemTag(String path) {
        return TagKey.create(Registries.ITEM, id(path));
    }

    private static BlockBehaviour.Properties metalBlockProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(5.0F, 6.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.METAL);
    }

    private static BlockBehaviour.Properties oreBlockProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(3.0F, 3.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);
    }

    private static DeferredItem<Item> pickaxe(String name, ToolMaterial material) {
        return ITEMS.registerItem(name, properties -> new Item(properties.pickaxe(material, 2.0F, -3.0F)));
    }

    private static DeferredItem<Item> axe(String name, ToolMaterial material) {
        return ITEMS.registerItem(name, properties -> new Item(properties.axe(material, 8.0F, -3.0F)));
    }

    private static DeferredItem<Item> shovel(String name, ToolMaterial material) {
        return ITEMS.registerItem(name, properties -> new Item(properties.shovel(material, 2.5F, -3.0F)));
    }

    private static DeferredItem<Item> hoe(String name, ToolMaterial material) {
        return ITEMS.registerItem(name, properties -> new Item(properties.hoe(material, 1.0F, -3.0F)));
    }

    private static DeferredItem<Item> sword(String name, ToolMaterial material) {
        return ITEMS.registerItem(name, properties -> new Item(properties.sword(material, 5.0F, -2.4F)));
    }

    private static DeferredItem<PaxelItem> paxel(String name, ToolMaterial material, float attackDamage) {
        return ITEMS.registerItem(name, properties -> new PaxelItem(properties.tool(material, PAXEL_MINEABLE, attackDamage, -3.0F, 0.0F)));
    }

    private static DeferredItem<Item> armor(String name, ArmorMaterial material, ArmorType type) {
        return ITEMS.registerItem(name, properties -> new Item(properties.humanoidArmor(material, type)));
    }

    @SafeVarargs
    private static DeferredItem<Item> food(String name, int nutrition, float saturationModifier,
            Supplier<MobEffectInstance>... effects) {
        return ITEMS.registerSimpleItem(name, () -> {
            FoodProperties food = new FoodProperties.Builder()
                    .alwaysEdible()
                    .nutrition(nutrition)
                    .saturationModifier(saturationModifier)
                    .build();
            Consumable.Builder consumable = Consumable.builder();
            for (Supplier<MobEffectInstance> effect : effects) {
                consumable.onConsume(new ApplyStatusEffectsConsumeEffect(effect.get(), 1.0F));
            }
            return new Item.Properties().food(food, consumable.build());
        });
    }

    @SuppressWarnings("unused")
    private static void addCreativeTabItems(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        // Ingots by tier
        output.accept(X_RAY);
        output.accept(SUPER_INGOT);
        output.accept(SUPER_X_RAY);
        output.accept(ULTRA);

        // Ores
        output.accept(X_RAY_ORE_ITEM);
        output.accept(SUPER_INGOT_ORE_ITEM);

        // Blocks by tier
        output.accept(X_RAY_BLOCK_ITEM);
        output.accept(SUPER_INGOT_BLOCK_ITEM);
        output.accept(SUPER_X_RAY_BLOCK_ITEM);
        output.accept(ULTRA_BLOCK_ITEM);

        // Light tools
        output.accept(X_RAY_PICKAXE);
        output.accept(X_RAY_AXE);
        output.accept(X_RAY_SHOVEL);
        output.accept(X_RAY_HOE);
        output.accept(X_RAY_SWORD);

        // Super tools
        output.accept(SUPER_INGOT_PICKAXE);
        output.accept(SUPER_INGOT_AXE);
        output.accept(SUPER_INGOT_SHOVEL);
        output.accept(SUPER_INGOT_HOE);
        output.accept(SUPER_INGOT_SWORD);

        // Super Light tools
        output.accept(SUPER_X_RAY_PICKAXE);
        output.accept(SUPER_X_RAY_AXE);
        output.accept(SUPER_X_RAY_SHOVEL);
        output.accept(SUPER_X_RAY_HOE);
        output.accept(SUPER_X_RAY_SWORD);

        // Ultra tools
        output.accept(ULTRA_PICKAXE);
        output.accept(ULTRA_AXE);
        output.accept(ULTRA_SHOVEL);
        output.accept(ULTRA_HOE);
        output.accept(ULTRA_SWORD);

        // Paxels by tier
        output.accept(X_RAY_PAXEL);
        output.accept(SUPER_PAXEL);
        output.accept(SUPER_X_RAY_PAXEL);
        output.accept(ULTRA_PAXEL);
        output.accept(HYPER_PAXEL);

        // Light armor
        output.accept(X_RAY_ARMOR_HELMET);
        output.accept(X_RAY_ARMOR_CHESTPLATE);
        output.accept(X_RAY_ARMOR_LEGGINGS);
        output.accept(X_RAY_ARMOR_BOOTS);

        // Super armor
        output.accept(SUPER_INGOT_ARMOR_HELMET);
        output.accept(SUPER_INGOT_ARMOR_CHESTPLATE);
        output.accept(SUPER_INGOT_ARMOR_LEGGINGS);
        output.accept(SUPER_INGOT_ARMOR_BOOTS);

        // Super Light armor
        output.accept(SUPER_X_RAY_ARMOR_HELMET);
        output.accept(SUPER_X_RAY_ARMOR_CHESTPLATE);
        output.accept(SUPER_X_RAY_ARMOR_LEGGINGS);
        output.accept(SUPER_X_RAY_ARMOR_BOOTS);

        // Ultra armor
        output.accept(ULTRA_ARMOR_HELMET);
        output.accept(ULTRA_ARMOR_CHESTPLATE);
        output.accept(ULTRA_ARMOR_LEGGINGS);
        output.accept(ULTRA_ARMOR_BOOTS);

        // Food
        output.accept(SUPER_APPLE);
        output.accept(SUPER_BEEF);
        output.accept(SUPER_CHICKEN);
        output.accept(SUPER_PORK);
    }

    private static ArmorMaterial armorMaterial(String assetName, TagKey<Item> repairItems, int durabilityMultiplier, int defense, int enchantment, float toughness) {
        return new ArmorMaterial(
                durabilityMultiplier,
                Map.of(
                        ArmorType.BOOTS, defense,
                        ArmorType.LEGGINGS, defense,
                        ArmorType.CHESTPLATE, defense,
                        ArmorType.HELMET, defense,
                        ArmorType.BODY, defense),
                enchantment,
                SoundEvents.ARMOR_EQUIP_DIAMOND,
                toughness,
                0.0F,
                repairItems,
                ResourceKey.create(EquipmentAssets.ROOT_ID, id(assetName)));
    }

}
