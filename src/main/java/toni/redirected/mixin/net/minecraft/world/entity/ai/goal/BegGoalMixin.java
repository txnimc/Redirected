package toni.redirected.mixin.net.minecraft.world.entity.ai.goal;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.entity.ai.goal.BegGoal.class)
public abstract class BegGoalMixin {
    @Redirect(method = "playerHoldingInteresting(Lnet/minecraft/world/entity/player/Player;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/InteractionHand;values()[Lnet/minecraft/world/InteractionHand;"))
    private net.minecraft.world.InteractionHand[] redirectInteractionHands() {
        return CommonValues.INTERACTION_HANDS;
    }
}
