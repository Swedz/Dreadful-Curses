package net.swedz.dreadful_curses.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;

public final class BolsteringMightMobEffect extends MobEffect
{
	public static void bestow(
			LivingEntity entity,
			boolean increment
	)
	{
		CursedGeasHelper.bestowEffect(
				entity,
				DreadfulMobEffects.BOLSTERING_MIGHT,
				30 * 20,
				10 * 60 * 20,
				4,
				increment
		);
	}
	
	public BolsteringMightMobEffect()
	{
		super(MobEffectCategory.BENEFICIAL, 0xFFC858);
		
		this.addAttributeModifier(
				Attributes.ATTACK_DAMAGE,
				DreadfulCurses.id("effect.bolstering_might.attack_damage"),
				AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL,
				this::curve
		);
	}
	
	private double curve(int amplifier)
	{
		return (amplifier + 1) * 0.1f;
	}
	
	@Override
	public boolean applyEffectTick(
			LivingEntity entity,
			int amplifier
	)
	{
		if(entity.getHealth() < entity.getMaxHealth())
		{
			entity.heal(1);
		}
		return true;
	}
	
	@Override
	public boolean shouldApplyEffectTickThisTick(
			int duration,
			int amplifier
	)
	{
		int interval = 25 >> amplifier;
		return interval == 0 || duration % interval == 0;
	}
}
