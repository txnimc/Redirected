package toni.redirected.mixin.forge.net.minecraft.client.renderer.block.model;

//? if !fabric && <26.1 {
/*import toni.redirected.forge.utils.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.renderer.block.model.BlockModel.class)
public abstract class BlockModelMixin {
    @Redirect(method = "getTransforms()Lnet/minecraft/client/renderer/block/model/ItemTransforms;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemDisplayContext;values()[Lnet/minecraft/world/item/ItemDisplayContext;"))
    private net.minecraft.world.item.ItemDisplayContext[] redirectItemTransformsTransformTypes() {
        return ClientValues.ITEM_DISPLAY_CONTEXTS;
    }
}
*///?}
