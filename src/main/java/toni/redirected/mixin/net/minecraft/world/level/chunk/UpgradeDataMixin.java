package toni.redirected.mixin.net.minecraft.world.level.chunk;

//? if >=26.3 {
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.chunk.UpgradeData.class)
public abstract class UpgradeDataMixin {
    @Redirect(method = "upgradeInside(Lnet/minecraft/world/level/chunk/LevelChunk;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }

    @Redirect(method = "upgradeSides(Lnet/minecraft/world/level/chunk/LevelChunk;Lnet/minecraft/core/CompositeDirection$Direction8;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private static net.minecraft.core.Direction[] redirectDirectionsStatic() {
        return CommonValues.DIRECTIONS;
    }
}
//?}
//? if <26.3 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.chunk.UpgradeData.class)
public abstract class UpgradeDataMixin {
    @Redirect(method = "<init>(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/world/level/LevelHeightAccessor;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction8;values()[Lnet/minecraft/core/Direction8;"))
    private net.minecraft.core.Direction8[] redirectDirection8s() {
        return CommonValues.DIRECTION_8_S;
    }

    @Redirect(method = "upgradeInside(Lnet/minecraft/world/level/chunk/LevelChunk;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }

    @Redirect(method = "upgradeSides(Lnet/minecraft/world/level/chunk/LevelChunk;Lnet/minecraft/core/Direction8;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private static net.minecraft.core.Direction[] redirectDirectionsStatic() {
        return CommonValues.DIRECTIONS;
    }
}
*///?}
