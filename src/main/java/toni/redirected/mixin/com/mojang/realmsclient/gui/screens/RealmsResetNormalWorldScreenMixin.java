package toni.redirected.mixin.com.mojang.realmsclient.gui.screens;

//? if <26.1 {
/*import toni.redirected.utils.values.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(com.mojang.realmsclient.gui.screens.RealmsResetNormalWorldScreen.class)
public abstract class RealmsResetNormalWorldScreenMixin {
    @Redirect(method = "init()V", at = @At(value = "INVOKE", target = "Lcom/mojang/realmsclient/util/LevelType;values()[Lcom/mojang/realmsclient/util/LevelType;"))
    private com.mojang.realmsclient.util.LevelType[] redirectLevelTypes() {
        return ClientValues.LEVEL_TYPES;
    }
}
*///?}
