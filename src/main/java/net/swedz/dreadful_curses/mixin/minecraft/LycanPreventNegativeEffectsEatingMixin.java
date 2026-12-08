package net.swedz.dreadful_curses.mixin.minecraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanthropyGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class LycanPreventNegativeEffectsEatingMixin
{
	@WrapOperation(
			method = "addEatEffect",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/LivingEntity;addEffect(Lnet/minecraft/world/effect/MobEffectInstance;)Z"
			)
	)
	private boolean addEatEffect(
			LivingEntity entity,
			MobEffectInstance effect,
			Operation<Boolean> original
	)
	{
		if(effect.getEffect().is(DreadfulTags.MobEffects.WEREWOLF_IMMUNE_FROM_EATING) &&
		   LycanthropyGeas.isLycan(entity))
		{
			return false;
		}
		return original.call(entity, effect);
	}
}
