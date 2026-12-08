package net.swedz.dreadful_curses.geas.vampirism;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.client.GeasClientEffects;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import team.lodestar.lodestone.registry.common.LodestoneAttributes;

import java.awt.Color;
import java.util.function.Consumer;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class UmbralCurseGeas extends VampirismGeas implements TransformationGeas
{
	public UmbralCurseGeas()
	{
		super(DreadfulGeasa.UMBRAL_CURSE.get());
	}
	
	@Override
	public void addEarlyTooltipComponent(Consumer<Component> lines)
	{
		lines.accept(Component.empty());
		lines.accept(DreadfulCurses.text().supersedesGeas(DreadfulGeasa.SANGUINE_CURSE.get()));
	}
	
	@Override
	public void addTooltipComponents(
			LivingEntity entity,
			Consumer<Component> lines,
			TooltipFlag flag
	)
	{
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEUTRAL);
		
		lines.accept(DreadfulCurses.text().effect().positive().darkVisionImproved());
		lines.accept(DreadfulCurses.text().effect().positive().canTransform(this.getTransformationEntityType()));
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.POSITIVE);
		
		lines.accept(DreadfulCurses.text().effect().negative().burnInSunlight());
		lines.accept(DreadfulCurses.text().effect().negative().onlyBloodFood());
		lines.accept(DreadfulCurses.text().effect().negative().undead());
		lines.accept(DreadfulCurses.text().effect().negative().hungerForBloodGrows());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEGATIVE);
		
		lines.accept(Component.empty());
		lines.accept(DreadfulCurses.text().effect().when().transformed());
		lines.accept(DreadfulCurses.text().effect().positive().protectedFromSunlight());
		for(var entry : this.createTransformationAttributeModifiers(null, LinkedHashMultimap.create()).entries())
		{
			this.addTooltipComponent(entry, lines, flag);
		}
	}
	
	@Override
	public boolean isCompatibleWith(GeasEffectType other)
	{
		return !other.is(DreadfulTags.Geasa.INCOMPATIBLE_WITH_CURSES) ||
			   other == DreadfulGeasa.SANGUINE_CURSE.get();
	}
	
	@Override
	public boolean canSwear(LivingEntity entity)
	{
		return GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.SANGUINE_CURSE);
	}
	
	@Override
	public void beforeAdd(LivingEntity entity)
	{
		GeasEffectHandler.removeGeasEffect(entity, DreadfulGeasa.SANGUINE_CURSE.get());
	}
	
	private Multimap<Holder<Attribute>, AttributeModifier> createTransformationAttributeModifiers(
			LivingEntity entity,
			Multimap<Holder<Attribute>, AttributeModifier> modifiers
	)
	{
		this.addAttributeModifier(modifiers, NeoForgeMod.CREATIVE_FLIGHT, 1, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(modifiers, Attributes.MAX_HEALTH, -0.7, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(modifiers, Attributes.ATTACK_DAMAGE, -0.7, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		this.addAttributeModifier(modifiers, LodestoneAttributes.MAGIC_DAMAGE, -0.7, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		if(entity != null)
		{
			this.addAttributeModifier(modifiers, Attributes.SCALE, -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
		}
		return modifiers;
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(
			LivingEntity entity,
			Multimap<Holder<Attribute>, AttributeModifier> modifiers
	)
	{
		super.createAttributeModifiers(entity, modifiers);
		if(entity != null && entity.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			this.createTransformationAttributeModifiers(entity, modifiers);
		}
		return modifiers;
	}
	
	@Override
	public boolean isDarkVisionColorless()
	{
		return false;
	}
	
	@Override
	protected float getLifeStealScale()
	{
		return 0.25f;
	}
	
	@Override
	protected float getLifeFeedScale()
	{
		return 0.1f;
	}
	
	@Override
	protected boolean burnsInSunlight(LivingEntity entity)
	{
		return entity == null || !entity.hasData(DreadfulAttachments.TRANSFORMATION);
	}
	
	@Override
	public EntityType<?> getTransformationEntityType()
	{
		return EntityType.BAT;
	}
	
	@Override
	public SoundEvent getTransformationHurtSound()
	{
		return SoundEvents.BAT_HURT;
	}
	
	@Override
	public long getTransformationCooldown()
	{
		return 20;
	}
	
	@Override
	public void onTransform(
			LivingEntity entity,
			boolean state
	)
	{
		if(state &&
		   entity instanceof Player player &&
		   !player.onGround() &&
		   !player.getAbilities().flying)
		{
			player.getAbilities().flying = true;
			player.onUpdateAbilities();
		}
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
		GeasClientEffects.transformationBat(entity, state);
	}
	
	@SubscribeEvent
	private static void onUndeadTarget(LivingChangeTargetEvent event)
	{
		var attacker = event.getEntity();
		var target = event.getNewAboutToBeSetTarget();
		if(!attacker.level().isClientSide() &&
		   target != null &&
		   attacker.getType().is(EntityTypeTags.UNDEAD) &&
		   attacker.getLastAttacker() != target &&
		   GeasEffectHandler.hasGeasEffect(target, DreadfulGeasa.UMBRAL_CURSE))
		{
			event.setCanceled(true);
		}
	}
	
	@Override
	protected void applyAttributeModifiers(LivingEntity entity)
	{
		float healthPercentage = entity.getHealth() / entity.getMaxHealth();
		super.applyAttributeModifiers(entity);
		entity.setHealth(healthPercentage * entity.getMaxHealth());
	}
	
	public static int accelerateHunger(
			LivingEntity entity,
			int foodLevel
	)
	{
		if(GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.UMBRAL_CURSE))
		{
			return foodLevel == 0 ? 3 : 1;
		}
		return 0;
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
