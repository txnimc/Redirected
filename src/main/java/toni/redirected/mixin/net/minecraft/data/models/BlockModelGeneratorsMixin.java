package toni.redirected.mixin.net.minecraft.data.models;

//? if >=26.1 <26.3 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@dev.kikugie.fletching_table.mixin.MixinEnvironment(type = dev.kikugie.fletching_table.mixin.MixinEnvironment.Env.CLIENT)
@Mixin(net.minecraft.client.data.models.BlockModelGenerators.class)
public abstract class BlockModelGeneratorsMixin {
    @Redirect(method = "createPointedDripstone()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/properties/DripstoneThickness;values()[Lnet/minecraft/world/level/block/state/properties/DripstoneThickness;"))
    private net.minecraft.world.level.block.state.properties.DripstoneThickness[] redirectDripstoneThickness() {
        return CommonValues.DRIPSTONE_THICKNESSES;
    }
}
*///?}
//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.data.models.BlockModelGenerators.class)
public abstract class BlockModelGeneratorsMixin {
    @Redirect(method = "createPointedDripstone()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/properties/DripstoneThickness;values()[Lnet/minecraft/world/level/block/state/properties/DripstoneThickness;"))
    private net.minecraft.world.level.block.state.properties.DripstoneThickness[] redirectDripstoneThickness() {
        return CommonValues.DRIPSTONE_THICKNESSES;
    }
}
*///?}
