package toni.redirected.mixin.net.minecraft.world.level.storage.loot.functions;

//? if <1.21 {
/*import toni.redirected.utils.map.CommonMaps;
import net.minecraft.world.level.storage.loot.functions.CopyNameFunction;
import net.minecraft.world.level.storage.loot.functions.CopyNbtFunction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

public class CopyNbtFunctionMixin {
    @Mixin(CopyNbtFunction.MergeStrategy.class)
    public abstract static class MergeStrategyMixin {
        
        @Overwrite
        public static CopyNbtFunction.MergeStrategy getByName(String name) {
            return CommonMaps.COPY_NBT_FUNCTION_MERGE_STRATEGY_NAME_MAP.get(name);
        }
    }

@Mixin(CopyNameFunction.NameSource.class)
    public abstract static class NameSourceMixin {
        
        @Overwrite
        public static CopyNameFunction.NameSource getByName(String name) {
            return CommonMaps.NAME_SOURCE_NAME_MAP.get(name);
        }
    }
}
*///?}
