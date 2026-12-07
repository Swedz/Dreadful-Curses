package net.swedz.dreadful_curses.mixin.malum;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
		value = GeasEffectHandler.class,
		remap = false
)
public class GeasRemoveMixin
{
	@Inject(
			method = "removeGeasEffect",
			at = @At("RETURN")
	)
	private static void removeGeasEffect(
			LivingEntity entity,
			GeasEffectType geasType,
			CallbackInfoReturnable<Boolean> callback
	)
	{
		boolean removed = callback.getReturnValue();
		if(removed)
		{
			if(geasType.getDefaultInstance() instanceof TransformationGeas geas)
			{
				var state = entity.removeData(DreadfulAttachments.TRANSFORMATION);
				if(state != null)
				{
					entity.refreshDimensions();
				}
			}
			if(geasType.getDefaultInstance() instanceof ExtendedGeasEffect geasEffect)
			{
				geasEffect.afterRemove(entity);
			}
		}
	}
}
