package com.jerrylu086.oooh_pinky.compat.vanillabackport;

import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.jerrylu086.oooh_pinky.items.tiers.ModItemTier;
import com.jerrylu086.oooh_pinky.registry.ModArmorMaterials;
import com.jerrylu086.oooh_pinky.registry.ModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;

public class VBCompat {
    public static final DeferredItem<SpearItem> ROSE_GOLD_SPEAR = ModItems.ITEMS.register("rose_gold_spear",
            () -> new SpearItem(ModItemTier.ROSE_GOLD, 0.95F, 0.95F, 0.6F, 2.5F, 8.0F, 6.75F, 5.1F, 11.25F, 4.6F,
                    new Item.Properties()));
    public static final DeferredItem<NautilusArmorItem> ROSE_GOLD_NAUTILUS_ARMOR = ModItems.ITEMS.register("rose_gold_nautilus_armor",
            () -> new NautilusArmorItem(ModArmorMaterials.ROSE_GOLD, new Item.Properties().stacksTo(1)));

    public static void addToTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            insertAfter(event, com.blackgear.vanillabackport.common.registries.items.ModItems.GOLDEN_SPEAR.get(), ROSE_GOLD_SPEAR.get());
            insertAfter(event, com.blackgear.vanillabackport.common.registries.items.ModItems.GOLDEN_NAUTILUS_ARMOR.get(), ROSE_GOLD_NAUTILUS_ARMOR.get());
        }
    }

    private static void insertAfter(BuildCreativeModeTabContentsEvent event, Item anchor, Item item) {
        boolean present = event.getParentEntries().stream().anyMatch(stack -> stack.is(anchor));
        if (present) {
            event.insertAfter(new ItemStack(anchor), new ItemStack(item), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        } else {
            event.accept(item);
        }
    }

    public static void init() {}
}
