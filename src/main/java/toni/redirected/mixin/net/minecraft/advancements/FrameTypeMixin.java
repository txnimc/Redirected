package toni.redirected.mixin.net.minecraft.advancements;

//? if <1.21 {
/*import toni.redirected.utils.map.CommonMaps;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import net.minecraft.advancements.FrameType;

@Mixin(FrameType.class)
public abstract class FrameTypeMixin {
    
    @Overwrite
    public static FrameType byName(String name) {
        FrameType found = CommonMaps.FRAME_TYPE_NAME_MAP.get(name);
        // other mods catch this exception, like the original method throws
        if (found == null) throw new IllegalArgumentException("Unknown frame type '" + name + "'");
        return found;
    }
}
*///?}
