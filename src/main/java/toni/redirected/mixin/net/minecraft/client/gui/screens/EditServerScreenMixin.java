package toni.redirected.mixin.net.minecraft.client.gui.screens;

//? if >=26.1 {
import toni.redirected.utils.values.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.ManageServerScreen.class)
public abstract class EditServerScreenMixin {
    @Redirect(method = "init()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ServerData$ServerPackStatus;values()[Lnet/minecraft/client/multiplayer/ServerData$ServerPackStatus;"))
    private net.minecraft.client.multiplayer.ServerData.ServerPackStatus[] redirectServerDataServerPackStatus() {
        return ClientValues.SERVER_PACK_STATUSES;
    }
}
//?}
//? if <26.1 {
/*import toni.redirected.utils.values.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.EditServerScreen.class)
public abstract class EditServerScreenMixin {
    @Redirect(method = "init()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ServerData$ServerPackStatus;values()[Lnet/minecraft/client/multiplayer/ServerData$ServerPackStatus;"))
    private net.minecraft.client.multiplayer.ServerData.ServerPackStatus[] redirectServerDataServerPackStatus() {
        return ClientValues.SERVER_PACK_STATUSES;
    }
}
*///?}
