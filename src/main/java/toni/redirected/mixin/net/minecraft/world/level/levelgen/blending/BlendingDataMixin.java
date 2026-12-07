package toni.redirected.mixin.net.minecraft.world.level.levelgen.blending;

//? if <26.3 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.levelgen.blending.BlendingData.class)
public abstract class BlendingDataMixin {
    @Redirect(method = "sideByGenerationAge(Lnet/minecraft/world/level/WorldGenLevel;IIZ)Ljava/util/Set;", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction8;values()[Lnet/minecraft/core/Direction8;"))
    private static net.minecraft.core.Direction8[] redirectDirection8s() {
        return CommonValues.DIRECTION_8_S;
    }
}
*///?}
