package toni.redirected.mixin.net.minecraft.client.resources.model;

//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.resources.model.SimpleBakedModel.Builder.class)
public abstract class SimpleBakedModelBuilderMixin {
    @Redirect(method = "<init>(ZZZLnet/minecraft/client/renderer/block/model/ItemTransforms;Lnet/minecraft/client/renderer/block/model/ItemOverrides;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Direction;values()[Lnet/minecraft/core/Direction;"))
    private net.minecraft.core.Direction[] redirectDirections() {
        return CommonValues.DIRECTIONS;
    }
}
*///?}
