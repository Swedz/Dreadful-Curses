package net.swedz.dreadful_curses.mixin.minecraft.movementexhaustion;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(ServerPlayer.class)
public class MovementExhaustionServerPlayerMixin
{
	@ModifyArg(
			method = "checkMovementStatistics",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/server/level/ServerPlayer;causeFoodExhaustion(F)V"
			)
	)
	private float modifyExhaustion(float exhaustion)
	{
		var player = (Player) (Object) this;
		return exhaustion * (float) player.getAttributeValue(DreadfulAttributes.MOVEMENT_EXHAUSTION);
	}
}
