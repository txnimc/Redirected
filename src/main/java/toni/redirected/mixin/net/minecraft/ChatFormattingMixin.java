package toni.redirected.mixin.net.minecraft;

//? if <26.1 {
/*import toni.redirected.utils.map.CommonMaps;
import net.minecraft.ChatFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.util.Collection;
import java.util.Locale;

@Mixin(ChatFormatting.class)
public class ChatFormattingMixin {
    
    @Overwrite
    public static ChatFormatting getById(int index) {
        if (index < 0) return ChatFormatting.RESET;
        return CommonMaps.CHAT_FORMATTING_INDEX_MAP.get(index);
    }

@Overwrite
    public static Collection<String> getNames(boolean getColor, boolean getFancyStyling) {
        if (getColor) {
            if (getFancyStyling) {
                return CommonMaps.CHAT_FORMATTING_LIST_WITH_IS_FORMAT_OR_COLOR;
            } else {
                return CommonMaps.CHAT_FORMATTING_LIST_WITH_IS_COLOR;
            }
        } else {
            return CommonMaps.CHAT_FORMATTING_LIST_WITH_IS_FORMAT;
        }
    }

@Overwrite
    public static ChatFormatting getByCode(char formattingCode) {
        return CommonMaps.CHAT_FORMATTING_CODE_MAP.get(Character.toString(formattingCode).toLowerCase(Locale.ROOT).charAt(0));
    }
}
*///?}
