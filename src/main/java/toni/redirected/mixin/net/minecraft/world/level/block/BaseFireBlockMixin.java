package toni.redirected.mixin.net.minecraft.world.level.block;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.block.BaseFireBlock.class)
public abstract class BaseFireBlockMixin {
    @Redirect(method = "isPortal(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private static net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }
}
