package net.swedz.dreadful_curses.mixin.minecraft;

import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanthropyGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/// The implementation here is a bit fuzzy so I figure I should explain a little.
///
/// First, just adding the {@link AvoidEntityGoal} for lycanthrope entities does not prevent the skeleton from
/// targeting them. The target selector takes precedent here.
///
/// Second, in order to ensure maximum compatibility when possible, I find the existing
/// {@link NearestAttackableTargetGoal} for {@link Player}s and carry over all data and append my own predicate. So it
/// looks a little silly, but that's why I have to do that search and replace nonsense.
@Mixin(AbstractSkeleton.class)
public class SkeletonsFearWerewolvesMixin
{
	@Inject(
			method = "registerGoals",
			at = @At("TAIL")
	)
	private void registerGoals(CallbackInfo callback)
	{
		var self = (AbstractSkeleton) (Object) this;
		
		self.goalSelector.addGoal(
				3,
				new AvoidEntityGoal<>(
						self,
						LivingEntity.class,
						LycanthropyGeas::isLycan,
						6,
						1,
						1.2,
						EntitySelector.NO_CREATIVE_OR_SPECTATOR::test
				)
		);
		
		WrappedGoal removed = null;
		for(var entry : self.targetSelector.getAvailableGoals())
		{
			if(entry.getGoal() instanceof NearestAttackableTargetGoal<?> goal &&
			   goal.getClass() == NearestAttackableTargetGoal.class &&
			   goal.targetType == Player.class)
			{
				removed = entry;
				break;
			}
		}
		if(removed != null)
		{
			var originalGoal = (NearestAttackableTargetGoal<?>) removed.getGoal();
			self.targetSelector.removeGoal(originalGoal);
			self.targetSelector.addGoal(
					removed.getPriority(),
					new NearestAttackableTargetGoal<>(
							self,
							Player.class,
							originalGoal.randomInterval,
							originalGoal.mustSee,
							originalGoal.mustReach,
							(entity) ->
									originalGoal.targetConditions.test(self, entity) &&
									!LycanthropyGeas.isLycan(entity)
					)
			);
		}
	}
}
