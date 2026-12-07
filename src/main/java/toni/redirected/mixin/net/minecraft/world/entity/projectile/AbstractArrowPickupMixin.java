package toni.redirected.mixin.net.minecraft.world.entity.projectile;

//? if >=26.1 {
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup.class)
public abstract class AbstractArrowPickupMixin {
    @Redirect(method = "byOrdinal(I)Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow$Pickup;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow$Pickup;values()[Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow$Pickup;"))
    private static net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup[] redirectAbstractArrowPickup() {
        return CommonValues.PICKUPS;
    }
}
//?}
//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.entity.projectile.AbstractArrow.Pickup.class)
public abstract class AbstractArrowPickupMixin {
    @Redirect(method = "byOrdinal(I)Lnet/minecraft/world/entity/projectile/AbstractArrow$Pickup;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/AbstractArrow$Pickup;values()[Lnet/minecraft/world/entity/projectile/AbstractArrow$Pickup;"))
    private static net.minecraft.world.entity.projectile.AbstractArrow.Pickup[] redirectAbstractArrowPickup() {
        return CommonValues.PICKUPS;
    }
}
*///?}
