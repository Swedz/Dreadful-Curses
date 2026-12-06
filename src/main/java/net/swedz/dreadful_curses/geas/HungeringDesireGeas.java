package net.swedz.dreadful_curses.geas;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface HungeringDesireGeas
{
	boolean canFoodSatiate(
			LivingEntity entity,
			ItemStack stack
	);
}
