package com.jerrylu086.oooh_pinky.registry;

import com.jerrylu086.oooh_pinky.OoohPinky;
import com.jerrylu086.oooh_pinky.compat.farmersdelight.FDCompat;
import com.jerrylu086.oooh_pinky.compat.vanillabackport.VBCompat;
import com.jerrylu086.oooh_pinky.items.PiglinNeutralArmor;
import com.jerrylu086.oooh_pinky.items.SimpleBarterItem;
import com.jerrylu086.oooh_pinky.items.tiers.ModItemTier;
import net.minecraft.world.item.*;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OoohPinky.MOD_ID);

    // Blocks
    public static final DeferredItem<BlockItem> ROSE_GOLD_BLOCK = ITEMS.register("rose_gold_block",
            () -> new BlockItem(ModBlocks.ROSE_GOLD_BLOCK.get(), new Item.Properties()));

    // Essentials
    public static final DeferredItem<Item> ROSE_GOLD_INGOT = ITEMS.register("rose_gold_ingot",
            () -> new SimpleBarterItem(new Item.Properties()));
    public static final DeferredItem<Item> ROSE_GOLD_NUGGET = ITEMS.register("rose_gold_nugget",
            () -> new Item(new Item.Properties()));

    // Tools & armor
    public static final DeferredItem<SwordItem> ROSE_GOLD_SWORD = ITEMS.register("rose_gold_sword",
            () -> new SwordItem(ModItemTier.ROSE_GOLD,
                    new Item.Properties().attributes(SwordItem.createAttributes(ModItemTier.ROSE_GOLD, 3.0F, -2.2F))));
    public static final DeferredItem<ShovelItem> ROSE_GOLD_SHOVEL = ITEMS.register("rose_gold_shovel",
            () -> new ShovelItem(ModItemTier.ROSE_GOLD,
                    new Item.Properties().attributes(DiggerItem.createAttributes(ModItemTier.ROSE_GOLD, 1.5F, -3.0F))));
    public static final DeferredItem<PickaxeItem> ROSE_GOLD_PICKAXE = ITEMS.register("rose_gold_pickaxe",
            () -> new PickaxeItem(ModItemTier.ROSE_GOLD,
                    new Item.Properties().attributes(DiggerItem.createAttributes(ModItemTier.ROSE_GOLD, 1.0F, -2.8F))));
    public static final DeferredItem<AxeItem> ROSE_GOLD_AXE = ITEMS.register("rose_gold_axe",
            () -> new AxeItem(ModItemTier.ROSE_GOLD,
                    new Item.Properties().attributes(DiggerItem.createAttributes(ModItemTier.ROSE_GOLD, 6.0F, -3.1F))));
    public static final DeferredItem<HoeItem> ROSE_GOLD_HOE = ITEMS.register("rose_gold_hoe",
            () -> new HoeItem(ModItemTier.ROSE_GOLD,
                    new Item.Properties().attributes(DiggerItem.createAttributes(ModItemTier.ROSE_GOLD, -2.0F, -1.0F))));

    public static final DeferredItem<Item> ROSE_GOLD_HELMET = ITEMS.register("rose_gold_helmet",
            () -> new PiglinNeutralArmor(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(21))));
    public static final DeferredItem<Item> ROSE_GOLD_CHESTPLATE = ITEMS.register("rose_gold_chestplate",
            () -> new PiglinNeutralArmor(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(21))));
    public static final DeferredItem<Item> ROSE_GOLD_LEGGINGS = ITEMS.register("rose_gold_leggings",
            () -> new PiglinNeutralArmor(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(21))));
    public static final DeferredItem<Item> ROSE_GOLD_BOOTS = ITEMS.register("rose_gold_boots",
            () -> new PiglinNeutralArmor(ModArmorMaterials.ROSE_GOLD, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(21))));

    public static final DeferredItem<AnimalArmorItem> ROSE_GOLD_HORSE_ARMOR = ITEMS.register("rose_gold_horse_armor",
            () -> new AnimalArmorItem(ModArmorMaterials.ROSE_GOLD, AnimalArmorItem.BodyType.EQUESTRIAN, false,
                    new Item.Properties().stacksTo(1)));

    public static void addToTabs(BuildCreativeModeTabContentsEvent event) {
        // Man this is soo freaking long
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.insertAfter(new ItemStack(Items.GOLD_BLOCK), new ItemStack(ROSE_GOLD_BLOCK.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.insertAfter(new ItemStack(Items.GOLDEN_HOE), new ItemStack(ROSE_GOLD_HOE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_HOE), new ItemStack(ROSE_GOLD_AXE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_HOE), new ItemStack(ROSE_GOLD_SHOVEL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_HOE), new ItemStack(ROSE_GOLD_PICKAXE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.insertAfter(new ItemStack(Items.GOLDEN_SWORD), new ItemStack(ROSE_GOLD_SWORD.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(ROSE_GOLD_BOOTS.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(ROSE_GOLD_LEGGINGS.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(ROSE_GOLD_CHESTPLATE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_BOOTS), new ItemStack(ROSE_GOLD_HELMET.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLDEN_HORSE_ARMOR), new ItemStack(ROSE_GOLD_HORSE_ARMOR.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (ModList.get().isLoaded("vanillabackport")) {
            VBCompat.addToTabs(event);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.insertAfter(new ItemStack(Items.GOLD_NUGGET), new ItemStack(ROSE_GOLD_NUGGET.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(Items.GOLD_INGOT), new ItemStack(ROSE_GOLD_INGOT.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (ModList.get().isLoaded("farmersdelight")) {
            FDCompat.addToFDTab(event);
        }
    }
}
