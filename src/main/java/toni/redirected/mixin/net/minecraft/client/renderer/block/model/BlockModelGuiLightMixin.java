package toni.redirected.mixin.net.minecraft.client.renderer.block.model;

//? if <26.1 {
/*import toni.redirected.utils.map.ClientMaps;
import net.minecraft.client.renderer.block.model.BlockModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(BlockModel.GuiLight.class)
public abstract class BlockModelGuiLightMixin {
    
    @Overwrite
    public static BlockModel.GuiLight getByName(String name) {
        BlockModel.GuiLight found = ClientMaps.GUI_LIGHT_NAME_MAP.get(name);
        // other mods catch this exception, like the original method throws
        if (found == null) throw new IllegalArgumentException("Invalid gui light: " + name);
        return found;
    }
}
*///?}
