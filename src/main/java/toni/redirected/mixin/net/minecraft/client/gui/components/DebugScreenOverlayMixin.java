package toni.redirected.mixin.net.minecraft.client.gui.components;

//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.components.DebugScreenOverlay.class)
public abstract class DebugScreenOverlayMixin {
    @Redirect(method = "getGameInformation()Ljava/util/List;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/Heightmap$Types;values()[Lnet/minecraft/world/level/levelgen/Heightmap$Types;"))
    private net.minecraft.world.level.levelgen.Heightmap.Types[] redirectHeightmapTypes() {
        return CommonValues.HEIGHT_MAP_TYPES;
    }

    @Redirect(method = "getGameInformation()Ljava/util/List;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/MobCategory;values()[Lnet/minecraft/world/entity/MobCategory;"))
    private net.minecraft.world.entity.MobCategory[] redirectMobCategories() {
        return CommonValues.MOB_CATEGORIES;
    }
}
*///?}
