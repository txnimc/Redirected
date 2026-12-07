package toni.redirected.mixin.net.minecraft.client.gui.screens;

//? if >=1.21 <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.options.OptionsScreen.class)
public abstract class OptionsScreenMixin {
    @Redirect(method = "createDifficultyButton(IILjava/lang/String;Lnet/minecraft/client/Minecraft;)Lnet/minecraft/client/gui/components/CycleButton;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/Difficulty;values()[Lnet/minecraft/world/Difficulty;"))
    private static net.minecraft.world.Difficulty[] redirectDifficulties() {
        return CommonValues.DIFFICULTIES;
    }
}
*///?}
//? if <1.21 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.OptionsScreen.class)
public abstract class OptionsScreenMixin {
    @Redirect(method = "createDifficultyButton(IILjava/lang/String;Lnet/minecraft/client/Minecraft;)Lnet/minecraft/client/gui/components/CycleButton;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/Difficulty;values()[Lnet/minecraft/world/Difficulty;"))
    private static net.minecraft.world.Difficulty[] redirectDifficulties() {
        return CommonValues.DIFFICULTIES;
    }
}
*///?}
