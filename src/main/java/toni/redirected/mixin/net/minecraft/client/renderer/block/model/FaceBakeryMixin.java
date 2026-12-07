package toni.redirected.mixin.net.minecraft.client.renderer.block.model;

//? if >=26.1 {
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.resources.model.cuboid.FaceBakery.class)
public abstract class FaceBakeryMixin {
    @Redirect(method = "findClosestDirection(Lorg/joml/Vector3f;)Lnet/minecraft/core/Direction;", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private static net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }
}
//?}
//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.renderer.block.model.FaceBakery.class)
public abstract class FaceBakeryMixin {
    @Redirect(method = {"recalculateWinding([ILnet/minecraft/core/Direction;)V", "setupShape(Lorg/joml/Vector3f;Lorg/joml/Vector3f;)[F"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }

    @Redirect(method = "calculateFacing([I)Lnet/minecraft/core/Direction;", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private static net.minecraft.core.Direction[] redirectDirectionsStatic() {
        return CommonValues.DIRECTIONS;
    }
}
*///?}
