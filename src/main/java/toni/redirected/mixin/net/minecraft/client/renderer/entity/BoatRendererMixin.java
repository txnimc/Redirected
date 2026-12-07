package toni.redirected.mixin.net.minecraft.client.renderer.entity;

//? if <26.1 {
/*import toni.redirected.utils.special.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.renderer.entity.BoatRenderer.class)
public abstract class BoatRendererMixin {
    @Redirect(method = "<init>(Lnet/minecraft/client/renderer/entity/EntityRendererProvider$Context;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/Boat$Type;values()[Lnet/minecraft/world/entity/vehicle/Boat$Type;"))
    private net.minecraft.world.entity.vehicle.Boat.Type[] redirectBoatTypes() {
        return CommonValues.BOAT_TYPES;
    }
}
*///?}
