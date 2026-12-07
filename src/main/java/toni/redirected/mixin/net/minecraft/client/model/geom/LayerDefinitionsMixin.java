package toni.redirected.mixin.net.minecraft.client.model.geom;

//? if <26.1 {
/*import toni.redirected.utils.special.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.model.geom.LayerDefinitions.class)
public abstract class LayerDefinitionsMixin {
    @Redirect(method = "createRoots()Ljava/util/Map;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/vehicle/Boat$Type;values()[Lnet/minecraft/world/entity/vehicle/Boat$Type;"))
    private static net.minecraft.world.entity.vehicle.Boat.Type[] redirectBoatTypes() {
        return CommonValues.BOAT_TYPES;
    }
}
*///?}
