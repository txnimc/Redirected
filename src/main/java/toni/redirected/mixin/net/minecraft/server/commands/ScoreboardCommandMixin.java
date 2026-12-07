package toni.redirected.mixin.net.minecraft.server.commands;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.server.commands.ScoreboardCommand.class)
public abstract class ScoreboardCommandMixin {
    @Redirect(method = "createRenderTypeModify()Lcom/mojang/brigadier/builder/LiteralArgumentBuilder;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/scores/criteria/ObjectiveCriteria$RenderType;values()[Lnet/minecraft/world/scores/criteria/ObjectiveCriteria$RenderType;"))
    private static net.minecraft.world.scores.criteria.ObjectiveCriteria.RenderType[] redirectObjectiveCriteriaRenderTypes() {
        return CommonValues.OBJECTIVE_CRITERIA_RENDER_TYPES;
    }
}
