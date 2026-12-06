package net.swedz.dreadful_curses.geas.vampirism;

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

public final class SanguineCurseGeas extends VampirismGeas
{
	public SanguineCurseGeas()
	{
		super(DreadfulGeasa.SANGUINE_CURSE.get());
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
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.POSITIVE);
		
		lines.accept(DreadfulCurses.text().effect().negative().burnInSunlight());
		lines.accept(DreadfulCurses.text().effect().negative().onlyBloodFood());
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
	protected float getLifeStealScale()
	{
		return 0.15f;
	}
	
	@Override
	protected float getLifeFeedScale()
	{
		return 0.05f;
	}
	
	@Override
	protected boolean burnsInSunlight(LivingEntity entity)
	{
		return true;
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
		return Color.RED;
	}
	
	@Override
	public Color getParticlesSecondaryColor()
	{
		return Color.BLACK;
	}
}
