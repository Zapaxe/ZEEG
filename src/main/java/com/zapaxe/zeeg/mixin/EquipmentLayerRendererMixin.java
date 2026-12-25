package com.zapaxe.zeeg.mixin;

import com.zapaxe.zeeg.ZeegRenderHooks;
import com.zapaxe.zeeg.config.GlintConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EquipmentLayerRenderer.class)
public class EquipmentLayerRendererMixin {
    @Unique
    private static final String zeeg$RENDER_LAYERS =
        "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V";

    @Unique
    private static final ThreadLocal<int[]> zeeg$PREVIOUS_COLOR = new ThreadLocal<>();

    @Inject(method = zeeg$RENDER_LAYERS, at = @At("HEAD"))
    private void zeeg$setWornGlintColor(
        EquipmentClientInfo.LayerType layerType,
        ResourceKey<EquipmentAsset> asset,
        Model<?> model,
        Object state,
        ItemStack stack,
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int light,
        Identifier layerTexture,
        int initialOrder,
        int outlineColor,
        CallbackInfo ci
    ) {
        int[] previous = ZeegRenderHooks.GLINT_COLOR.get();
        if (previous != null) {
            zeeg$PREVIOUS_COLOR.set(previous);
        } else {
            zeeg$PREVIOUS_COLOR.remove();
        }
        int[] color = GlintConfig.resolveItemColor(stack);
        if (color != null) {
            ZeegRenderHooks.GLINT_COLOR.set(color);
        } else {
            ZeegRenderHooks.GLINT_COLOR.remove();
        }
    }

    @Inject(method = zeeg$RENDER_LAYERS, at = @At("RETURN"))
    private void zeeg$restoreWornGlintColor(
        EquipmentClientInfo.LayerType layerType,
        ResourceKey<EquipmentAsset> asset,
        Model<?> model,
        Object state,
        ItemStack stack,
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int light,
        Identifier layerTexture,
        int initialOrder,
        int outlineColor,
        CallbackInfo ci
    ) {
        int[] previous = zeeg$PREVIOUS_COLOR.get();
        zeeg$PREVIOUS_COLOR.remove();
        if (previous != null) {
            ZeegRenderHooks.GLINT_COLOR.set(previous);
        } else {
            ZeegRenderHooks.GLINT_COLOR.remove();
        }
    }
}
