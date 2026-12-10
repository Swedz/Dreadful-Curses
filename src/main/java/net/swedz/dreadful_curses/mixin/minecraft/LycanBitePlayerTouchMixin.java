package net.swedz.dreadful_curses.mixin.minecraft;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanCurseGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class LycanBitePlayerTouchMixin
{
	@Inject(
			method = "touch",
			at = @At("HEAD")
	)
	private void touch(
			Entity entity,
			CallbackInfo callback
	)
	{
		var player = (Player) (Object) this;
		if(player.level().isClientSide() &&
		   entity instanceof LivingEntity target &&
		   !target.isAlliedTo(player) &&
		   player.hasData(DreadfulAttachments.LYCAN_LUNGE))
		{
			LycanCurseGeas.lungeHit(player, target);
		}
	}
}
