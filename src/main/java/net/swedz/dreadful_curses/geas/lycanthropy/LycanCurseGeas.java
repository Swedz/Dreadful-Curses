package net.swedz.dreadful_curses.geas.lycanthropy;

import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.MalumAttributes;
import com.sammy.malum.registry.common.MalumParticleEffectTypes;
import com.sammy.malum.registry.common.magic.MalumSpiritTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.WolfVariants;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulDamageTypes;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulSounds;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.client.GeasClientEffects;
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
		lines.accept(DreadfulCurses.text().effect().negative().malignantWeaponsCritYou());
		this.addAttributeTooltipComponents(lines, flag, Attribute.Sentiment.NEGATIVE);
		
		lines.accept(Component.empty());
		lines.accept(DreadfulCurses.text().effect().when().transformed());
		lines.accept(DreadfulCurses.text().effect().positive().clawAttacks());
		// TODO implement air lunge
		lines.accept(DreadfulCurses.text().effect().positive().airLunge());
		for(var entry : this.createTransformationAttributeModifiers(entity, LinkedHashMultimap.create()).entries())
		{
			this.addTooltipComponent(entry, lines, flag);
		}
		lines.accept(DreadfulCurses.text().effect().negative().weaponsLessEffective());
	}
	
	private Multimap<Holder<Attribute>, AttributeModifier> createTransformationAttributeModifiers(
			LivingEntity entity,
			Multimap<Holder<Attribute>, AttributeModifier> modifiers
	)
	{
		this.addAttributeModifier(modifiers, MalumAttributes.SPIRIT_SPOILS, 1, AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(modifiers, Attributes.MOVEMENT_SPEED, 0.4, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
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
	protected float getMoonlightVitalityScale(LivingEntity entity)
	{
		return 1.5f;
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
		GeasClientEffects.transformationWolf(entity, state);
	}
	
	@Override
	public void outgoingDamageEvent(
			LivingIncomingDamageEvent event,
			LivingEntity attacker,
			LivingEntity target,
			ItemStack stack
	)
	{
		var level = attacker.level();
		
		if(!(level instanceof ServerLevel serverLevel) ||
		   !attacker.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			return;
		}
		
		if(attacker.getMainHandItem().isEmpty())
		{
			if(!event.getSource().is(DamageTypeTags.IS_PLAYER_ATTACK))
			{
				return;
			}
			
			target.hurt(
					DreadfulDamageTypes.lycanClaws(attacker),
					7
			);
			target.invulnerableTime = 0;
			
			attacker.level().playSound(
					null,
					attacker.getX(),
					attacker.getY(),
					attacker.getZ(),
					DreadfulSounds.LYCANTHROPY_CLAWS.get(),
					SoundSource.PLAYERS,
					1,
					1
			);
			
			playSlashParticle(serverLevel, attacker, target, 0.1f);
			playSlashParticle(serverLevel, attacker, target, 0.3f);
			playSlashParticle(serverLevel, attacker, target, 0.5f);
			
			if(target.isDeadOrDying())
			{
				event.setCanceled(true);
			}
		}
		else
		{
			event.setAmount(event.getAmount() * 0.3f);
		}
	}
	
	private static void playSlashParticle(
			ServerLevel level,
			LivingEntity attacker,
			LivingEntity target,
			float offset
	)
	{
		MalumParticleEffectTypes.SCYTHE_SLASH.createEffect()
				.originatesFrom(attacker)
				.targets(target)
				.color(MalumSpiritTypes.AQUEOUS_SPIRIT)
				.upwardOffset(-0.4f)
				.forwardOffset(0.8f)
				.verticalSlashRotation()
				.horizontalOffset(offset)
				.spawn(level);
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
