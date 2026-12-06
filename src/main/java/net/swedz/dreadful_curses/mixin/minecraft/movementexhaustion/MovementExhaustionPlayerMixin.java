package net.swedz.dreadful_curses.mixin.minecraft.movementexhaustion;

import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Player.class)
public class MovementExhaustionPlayerMixin
{
	@ModifyArg(
			method = "jumpFromGround",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/player/Player;causeFoodExhaustion(F)V"
			)
	)
	private float modifyExhaustion(float exhaustion)
	{
		var player = (Player) (Object) this;
		return exhaustion * (float) player.getAttributeValue(DreadfulAttributes.MOVEMENT_EXHAUSTION);
	}
}
