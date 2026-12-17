package com.jerrylu086.oooh_pinky.compat.vanillabackport;

import com.blackgear.platform.client.GameRendering;
import com.blackgear.platform.client.v2.render.ItemRendererRegistry;
import com.blackgear.platform.core.util.event.ResultHolder;
import com.jerrylu086.oooh_pinky.OoohPinky;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import java.util.Set;

public class VBClientCompat {
    private static final ModelResourceLocation SPEAR_IN_HAND =
            new ModelResourceLocation(OoohPinky.asResource("rose_gold_spear_in_hand"), "inventory");

    public static void init() {
        GameRendering.registerItemLikeRenderers(event -> event.simple(new SpearInHandRenderer(), VBCompat.ROSE_GOLD_SPEAR.get()));
    }

    private static class SpearInHandRenderer implements ItemRendererRegistry.Renderer {
        @Override
        public ResultHolder<BakedModel> renderFirstPerson(ItemStack stack, ItemDisplayContext context, ItemModelShaper shaper) {
            return context != ItemDisplayContext.GUI && context != ItemDisplayContext.FIXED && context != ItemDisplayContext.GROUND
                    ? ResultHolder.submit(shaper.getModelManager().getModel(SPEAR_IN_HAND))
                    : ResultHolder.pass();
        }

        @Override
        public ResultHolder<BakedModel> renderThirdPerson(ItemStack stack, ItemModelShaper shaper) {
            return ResultHolder.pass();
        }

        @Override
        public Set<ModelResourceLocation> registerModels() {
            return Set.of(SPEAR_IN_HAND);
        }
    }
}
