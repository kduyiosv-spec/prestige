package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import dev.zprestige.prestige.client.event.impl.LightEvent;
import dev.zprestige.prestige.client.event.impl.NametagRenderEvent;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={EntityRenderer.class}, priority=999)
public abstract class MixinEntityRenderer {

    @Inject(method={"hasLabel"}, at={@At(value="RETURN")}, cancellable=true)
    void onHasLabel(Entity entity, double d, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (Prestige.Companion.getSelfDestructed()) {
            return;
        }
        if (new NametagRenderEvent(entity, Text.empty()).invoke()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    @Inject(method={"getSkyLight"}, at={@At(value="RETURN")}, cancellable=true)
    void onGetSkyLight(Entity entity, BlockPos blockPos, CallbackInfoReturnable callbackInfoReturnable) {
        if (Prestige.Companion.getSelfDestructed()) {
            return;
        }
        if (new LightEvent().invoke()) {
            callbackInfoReturnable.setReturnValue(15);
        }
    }
}
