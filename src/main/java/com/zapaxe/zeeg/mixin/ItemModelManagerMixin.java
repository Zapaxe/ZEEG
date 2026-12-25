package com.zapaxe.zeeg.mixin;

import com.zapaxe.zeeg.NamedColorAccess;
import com.zapaxe.zeeg.config.GlintConfig;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModelResolver.class)
public class ItemModelManagerMixin {
    @Inject(method = "updateForTopItem", at = @At("RETURN"))
    private void zeeg$captureNamedColor(ItemStackRenderState state, ItemStack stack, ItemDisplayContext displayContext, Level world, ItemOwner owner, int seed, CallbackInfo ci) {
        int[] color = GlintConfig.resolveItemColor(stack);
        if (color == null) {
            ((NamedColorAccess) state).zeeg$setNamedColor(-1, -1, -1, 255, false, 25, 0, 255, 255, 255);
            return;
        }
        ((NamedColorAccess) state).zeeg$setNamedColor(
            color[0], color[1], color[2], color[3], color[4] == 1, color[5], color[6], color[7], color[8], color[9]
        );
        state.appendModelIdentityElement(java.util.List.of(color[0], color[1], color[2], color[7], color[8], color[9], color[6]));
    }
}
