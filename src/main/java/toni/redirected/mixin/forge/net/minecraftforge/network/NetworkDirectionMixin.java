package toni.redirected.mixin.forge.net.minecraftforge.network;

//? if !fabric && <1.21 {
/*import toni.redirected.forge.utils.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = net.minecraftforge.network.NetworkDirection.class, remap = false)
public abstract class NetworkDirectionMixin {
    @Redirect(method = "reply()Lnet/minecraftforge/network/NetworkDirection;", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/network/NetworkDirection;values()[Lnet/minecraftforge/network/NetworkDirection;"))
    private net.minecraftforge.network.NetworkDirection[] redirectNetworkDirections() {
        return CommonValues.NETWORK_DIRECTIONS;
    }
}
*///?}
