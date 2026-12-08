package net.swedz.dreadful_curses.mixin.minecraft;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class TransformationHurtSoundMixin
{
	@Inject(
			method = "getHurtSound",
			at = @At("HEAD"),
			cancellable = true
	)
	private void getHurtSound(
			DamageSource damageSource,
			CallbackInfoReturnable<SoundEvent> callback
	)
	{
		var player = (Player) (Object) this;
		if(player.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			var geas = CursedGeasHelper.getGeasOf(player, TransformationGeas.class);
			if(geas != null)
			{
				callback.setReturnValue(geas.getTransformationHurtSound());
			}
		}
	}
}
