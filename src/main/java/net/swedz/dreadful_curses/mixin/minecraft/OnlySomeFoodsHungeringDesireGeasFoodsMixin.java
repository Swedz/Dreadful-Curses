package net.swedz.dreadful_curses.mixin.minecraft;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.HungeringDesireGeas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public class OnlySomeFoodsHungeringDesireGeasFoodsMixin
{
	@WrapOperation(
			method = "eat",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/food/FoodData;eat(Lnet/minecraft/world/food/FoodProperties;)V"
			)
	)
	private void preventFood(
			FoodData instance,
			FoodProperties foodProperties,
			Operation<Void> original,
			@Local(argsOnly = true) ItemStack stack
	)
	{
		var player = (Player) (Object) this;
		var geas = CursedGeasHelper.getGeasOf(player, HungeringDesireGeas.class);
		if(geas != null &&
		   !geas.canFoodSatiate(player, stack))
		{
			return;
		}
		
		original.call(instance, foodProperties);
	}
}
