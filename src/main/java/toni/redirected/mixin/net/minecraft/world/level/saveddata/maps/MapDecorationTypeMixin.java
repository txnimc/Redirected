package toni.redirected.mixin.net.minecraft.world.level.saveddata.maps;

//? if <1.21 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.saveddata.maps.MapDecoration.Type.class)
public abstract class MapDecorationTypeMixin {
    @Redirect(method = "byIcon(B)Lnet/minecraft/world/level/saveddata/maps/MapDecoration$Type;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/saveddata/maps/MapDecoration$Type;values()[Lnet/minecraft/world/level/saveddata/maps/MapDecoration$Type;"))
    private static net.minecraft.world.level.saveddata.maps.MapDecoration.Type[] redirectMapDecorationTypes() {
        return CommonValues.MAP_DECORATION_TYPES;
    }
}
*///?}
