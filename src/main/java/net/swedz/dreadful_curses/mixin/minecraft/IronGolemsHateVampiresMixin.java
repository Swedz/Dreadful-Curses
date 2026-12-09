package net.swedz.dreadful_curses.mixin.minecraft;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulGeasa;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(IronGolem.class)
public class IronGolemsHateVampiresMixin
{
	@Inject(
			method = "registerGoals",
			at = @At("TAIL")
	)
	private void registerGoals(CallbackInfo callback)
	{
		var self = (IronGolem) (Object) this;
		self.goalSelector.addGoal(
				3,
				new NearestAttackableTargetGoal<>(
						self,
						Player.class,
						10,
						true,
						false,
						(other) ->
								GeasEffectHandler.hasGeasEffect(other, DreadfulGeasa.UMBRAL_CURSE)
				)
		);
	}
}
