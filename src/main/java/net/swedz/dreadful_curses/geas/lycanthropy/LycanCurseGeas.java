package net.swedz.dreadful_curses.geas.lycanthropy;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.WolfVariants;
import net.minecraft.world.item.TooltipFlag;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.geas.TransformationGeas;

import java.awt.Color;
import java.util.function.Consumer;

public final class LycanCurseGeas extends LycanthropyGeas implements TransformationGeas
{
	public LycanCurseGeas()
	{
		super(DreadfulGeasa.LYCAN_CURSE.get());
	}
	
	@Override
	public void addEarlyTooltipComponent(Consumer<Component> lines)
	{
		lines.accept(Component.empty());
		lines.accept(DreadfulCurses.text().supersedesGeas(DreadfulGeasa.LUNAR_CURSE.get()));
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
		lines.accept(DreadfulCurses.text().effect().positive().canTransform(this.getTransformationEntityType()));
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
		return !other.is(DreadfulTags.Geasa.INCOMPATIBLE_WITH_CURSES) ||
			   other == DreadfulGeasa.LUNAR_CURSE.get();
	}
	
	@Override
	public boolean canSwear(LivingEntity entity)
	{
		return GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.LUNAR_CURSE);
	}
	
	@Override
	public void beforeAdd(LivingEntity entity)
	{
		GeasEffectHandler.removeGeasEffect(entity, DreadfulGeasa.LUNAR_CURSE.get());
	}
	
	@Override
	public boolean isDarkVisionColorless()
	{
		return true;
	}
	
	@Override
	public EntityType<?> getTransformationEntityType()
	{
		return EntityType.WOLF;
	}
	
	@Override
	public void applyTransformationEntityProperties(Entity entity)
	{
		if(entity instanceof Wolf wolf)
		{
			var variants = entity.level().registryAccess().lookupOrThrow(Registries.WOLF_VARIANT);
			variants.get(WolfVariants.BLACK).ifPresent(wolf::setVariant);
			
			wolf.setRemainingPersistentAngerTime(1);
		}
	}
	
	@Override
	public long getTransformationCooldown()
	{
		return 20;
	}
	
	@Override
	public boolean hasTransformationEffect(
			LivingEntity entity,
			boolean state
	)
	{
		return true;
	}
	
	@Override
	public void onTransformEffect(
			LivingEntity entity,
			boolean state
	)
	{
		// TODO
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
