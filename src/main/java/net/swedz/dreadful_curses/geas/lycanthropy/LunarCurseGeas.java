package net.swedz.dreadful_curses.geas.lycanthropy;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.TooltipFlag;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;

import java.awt.Color;
import java.util.function.Consumer;

public final class LunarCurseGeas extends LycanthropyGeas
{
	public LunarCurseGeas()
	{
		super(DreadfulGeasa.LUNAR_CURSE.get());
	}
	
	@Override
	public void addTooltipComponents(
			LivingEntity entity,
			Consumer<Component> lines,
			TooltipFlag flag
	)
	{
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEUTRAL);
		
		lines.accept(DreadfulCurses.text().effect().positive().darkVision());
		lines.accept(DreadfulCurses.text().effect().positive().noMovementExhaustion());
		lines.accept(DreadfulCurses.text().effect().positive().moonlightVitality());
		lines.accept(DreadfulCurses.text().effect().positive().packTactics());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.POSITIVE);
		
		lines.accept(DreadfulCurses.text().effect().negative().addictionToSlaughter());
		lines.accept(DreadfulCurses.text().effect().negative().onlyRawMeatFood());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEGATIVE);
	}
	
	@Override
	public boolean isCompatibleWith(GeasEffectType other)
	{
		return !other.is(DreadfulTags.Geasa.INCOMPATIBLE_WITH_CURSES);
	}
	
	@Override
	public boolean isDarkVisionColorless()
	{
		return true;
	}
	
	@Override
	protected float getMoonlightVitalityScale(LivingEntity entity)
	{
		return 1;
	}
	
	@Override
	public Color getPrimaryColor()
	{
		return Color.WHITE;
	}
	
	@Override
	public Color getSecondaryColor()
	{
		return null;
	}
	
	@Override
	public Color getParticlesPrimaryColor()
	{
		return Color.CYAN;
	}
	
	@Override
	public Color getParticlesSecondaryColor()
	{
		return Color.BLACK;
	}
}
