package toni.redirected.mixin.net.minecraft.client.gui.screens;

//? if >=26.1 {
import toni.redirected.utils.values.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.options.SkinCustomizationScreen.class)
public abstract class SkinCustomizationScreenMixin {
    @Redirect(method = "addOptions()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/PlayerModelPart;values()[Lnet/minecraft/world/entity/player/PlayerModelPart;"))
    private net.minecraft.world.entity.player.PlayerModelPart[] redirectPlayerModelParts() {
        return ClientValues.PLAYER_MODEL_PARTS;
    }
}
//?}
//? if <1.21 {
/*import toni.redirected.utils.values.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.SkinCustomizationScreen.class)
public abstract class SkinCustomizationScreenMixin {
    @Redirect(method = "init()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/PlayerModelPart;values()[Lnet/minecraft/world/entity/player/PlayerModelPart;"))
    private net.minecraft.world.entity.player.PlayerModelPart[] redirectPlayerModelParts() {
        return ClientValues.PLAYER_MODEL_PARTS;
    }
}
*///?}
