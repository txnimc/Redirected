package toni.redirected.mixin.net.minecraft.world.level.block;

//? if >=26.1 {
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.block.RedstoneTorchBlock.class)
public abstract class RedstoneTorchBlockMixin {
    @Redirect(method = "notifyNeighbors(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }
}
//?}
//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.block.RedstoneTorchBlock.class)
public abstract class RedstoneTorchBlockMixin {
    @Redirect(method = {"onPlace(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Z)V", "onRemove(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Z)V"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }
}
*///?}
