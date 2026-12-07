package toni.redirected.mixin.forge.net.minecraft.client.renderer.block.model;

//? if !fabric && >=26.1 {
/*import toni.redirected.forge.utils.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.resources.model.cuboid.ItemTransforms.Deserializer.class)
public abstract class ItemTransformsDeserializerMixin {
    @Redirect(method = "deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/minecraft/client/resources/model/cuboid/ItemTransforms;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemDisplayContext;values()[Lnet/minecraft/world/item/ItemDisplayContext;"))
    private net.minecraft.world.item.ItemDisplayContext[] redirectItemDisplayContexts() {
        return ClientValues.ITEM_DISPLAY_CONTEXTS;
    }
}
*///?}
//? if !fabric && <26.1 {
/*import toni.redirected.forge.utils.ClientValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.renderer.block.model.ItemTransforms.Deserializer.class)
public abstract class ItemTransformsDeserializerMixin {
    @Redirect(method = "deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/minecraft/client/renderer/block/model/ItemTransforms;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemDisplayContext;values()[Lnet/minecraft/world/item/ItemDisplayContext;"))
    private net.minecraft.world.item.ItemDisplayContext[] redirectItemDisplayContexts() {
        return ClientValues.ITEM_DISPLAY_CONTEXTS;
    }
}
*///?}
