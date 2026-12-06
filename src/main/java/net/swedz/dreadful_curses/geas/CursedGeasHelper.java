package net.swedz.dreadful_curses.geas;

import com.google.common.collect.Lists;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.registry.common.MalumDamageTypes;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Enemy;
import net.swedz.dreadful_curses.DreadfulTags;
import team.lodestar.lodestone.helpers.DamageTypeHelper;

import java.util.List;

public final class CursedGeasHelper
{
	public static boolean isCursed(LivingEntity entity)
	{
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(geas.type.is(DreadfulTags.Geasa.IS_CURSE))
			{
				return true;
			}
		}
		return false;
	}
	
	public static boolean isMonstrous(LivingEntity entity)
	{
		return entity.getType().getCategory() == MobCategory.MONSTER ||
			   entity instanceof Enemy ||
			   CursedGeasHelper.isCursed(entity);
	}
	
	public static <T> List<T> getAllGeasaOf(
			LivingEntity entity,
			Class<T> type
	)
	{
		if(entity == null)
		{
			return List.of();
		}
		List<T> matches = Lists.newArrayList();
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(type.isAssignableFrom(geas.getClass()))
			{
				matches.add(type.cast(geas));
			}
		}
		return matches;
	}
	
	public static <T> T getGeasOf(
			LivingEntity entity,
			Class<T> type
	)
	{
		if(entity == null)
		{
			return null;
		}
		for(var geas : GeasEffectHandler.getGeasEffects(entity))
		{
			if(type.isAssignableFrom(geas.getClass()))
			{
				return type.cast(geas);
			}
		}
		return null;
	}
	
	public static <T> boolean hasGeasOf(
			LivingEntity entity,
			Class<T> type
	)
	{
		return getGeasOf(entity, type) != null;
	}
	
	public static void bestowEffect(
			LivingEntity entity,
			Holder<MobEffect> effect,
			int duration,
			int maxDuration,
			int maxAmplifier,
			boolean increment
	)
	{
		int amplifier = 0;
		if(entity.hasEffect(effect))
		{
			var instance = entity.getEffect(effect);
			if(increment)
			{
				duration += instance.getDuration();
				duration = Mth.clamp(duration, 0, maxDuration);
				amplifier = instance.getAmplifier() + 1;
				amplifier = Mth.clamp(amplifier, 0, maxAmplifier);
			}
			else
			{
				amplifier = instance.getAmplifier();
			}
		}
		entity.addEffect(new MobEffectInstance(
				effect,
				duration,
				amplifier,
				true,
				true
		));
	}
	
	public static void karma(LivingEntity entity, float damage)
	{
		entity.hurt(DamageTypeHelper.create(entity.level(), MalumDamageTypes.KARMIC), damage);
	}
}
