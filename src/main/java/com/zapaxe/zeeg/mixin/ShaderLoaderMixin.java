package com.zapaxe.zeeg.mixin;

import com.google.common.collect.ImmutableMap;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import java.io.IOException;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ShaderManager.class)
public class ShaderLoaderMixin {
    @Redirect(
        method = "loadShader",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/packs/resources/Resource;readAllAsString()Ljava/lang/String;"
        )
    )
    private static String zeeg$redirectReadSource(
        Resource target,
        Identifier id,
        Resource resource,
        ShaderType type,
        ImmutableMap.Builder builder
    ) throws IOException {
        return zeeg$patchGlintSource(id.getPath(), target.readAllAsString());
    }

    @Unique
    private static String zeeg$patchGlintSource(String path, String source) {
        // 26.3 has a legacy standalone glint shader plus the glint block embedded in the
        // item/entity shaders. In both cases the tint arrives in ModelOffset.rgb (see
        // RenderLayerMixin); ColorModulator is left alone so the base texture keeps its color.
        if (path.contains("glint.fsh")) {
            // BlendFunction.GLINT squares the fragment color, so sqrt compensates for it.
            source = source.replace(
                "vec4 color = texture(Sampler0, texCoord0) * ColorModulator;",
                "vec4 _t = texture(Sampler0, texCoord0); float _l = max(_t.r, max(_t.g, _t.b)); vec4 color = vec4(_l * sqrt(ModelOffset.rgb), _t.a);"
            );
        }
        if (path.contains("entity.fsh") || path.contains("item.fsh")) {
            source = source.replace(
                "vec4 glintColor = GlintAlpha * texture(GlintSampler, texCoordGlint);",
                "vec4 _glintTex = GlintAlpha * texture(GlintSampler, texCoordGlint); float _glintLum = max(_glintTex.r, max(_glintTex.g, _glintTex.b));"
            );
            source = source.replace(
                "color.rgb += glintColor.rgb * glintColor.rgb;",
                "color.rgb += vec3(_glintLum * _glintLum) * ModelOffset.rgb;"
            );
        }
        return source;
    }
}
