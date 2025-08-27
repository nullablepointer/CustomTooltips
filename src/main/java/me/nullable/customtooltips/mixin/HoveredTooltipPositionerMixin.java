package me.nullable.customtooltips.mixin;

import me.nullable.customtooltips.Config;
import net.minecraft.client.gui.tooltip.HoveredTooltipPositioner;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HoveredTooltipPositioner.class)
public class HoveredTooltipPositionerMixin {
    @Inject(method = "getPosition", at = @At("RETURN"), cancellable = true)
    private void getPositionPatch(int screenWidth, int screenHeight, int x, int y, int width, int height, CallbackInfoReturnable<Vector2ic> cir) {
        int padX = Config.HANDLER.instance().paddingX;
        int padY = Config.HANDLER.instance().paddingY;

        switch (Config.HANDLER.instance().mode) {
            case TOPLEFT -> cir.setReturnValue(new Vector2i(padX, padY));
            case TOPRIGHT -> cir.setReturnValue(new Vector2i(screenWidth - width - padX, padY));
            case BOTTOMLEFT -> cir.setReturnValue(new Vector2i(padX, screenHeight - height - padY));
            case BOTTOMRIGHT ->
                    cir.setReturnValue(new Vector2i(screenWidth - width - padX, screenHeight - height - padY));
        }
    }
}
