package net.swedz.dreadful_curses.geas.lycanthropy;

import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.MalumAttributes;
import com.sammy.malum.registry.common.MalumParticleEffectTypes;
import com.sammy.malum.visual_effects.networked.wind_gust.WindTrailParticleEffect;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulAttributes;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.DreadfulSounds;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.geas.CustomColoredGeas;
import net.swedz.dreadful_curses.geas.DarkVisionGeas;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;
import net.swedz.dreadful_curses.geas.HungeringDesireGeas;
import net.swedz.dreadful_curses.proxy.DreadfulProxy;
import net.swedz.tesseract.neoforge.proxy.Proxies;

import java.awt.Color;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public abstract class LycanthropyGeas extends ExtendedGeasEffect implements DarkVisionGeas, HungeringDesireGeas, CustomColoredGeas
{
	public static boolean isLycan(LivingEntity entity)
	{
		return entity != null &&
			   (GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.LUNAR_CURSE) ||
				GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.LYCAN_CURSE));
	}
	
	public LycanthropyGeas(GeasEffectType type)
	{
		super(type);
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(
			LivingEntity entity,
			Multimap<Holder<Attribute>, AttributeModifier> modifiers
	)
	{
		if(entity != null)
		{
			this.addAttributeModifier(modifiers, DreadfulAttributes.MOVEMENT_EXHAUSTION, -1, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
			
			float moonlight = this.getMoonlightLevel(entity);
			if(moonlight > 0)
			{
				this.addAttributeModifier(modifiers, MalumAttributes.HEALING_MULTIPLIER, moonlight * this.getMoonlightVitalityScale(entity), AttributeModifier.Operation.ADD_VALUE);
			}
		}
		return modifiers;
	}
	
	@SuppressWarnings("deprecation")
	private float getMoonlightLevel(LivingEntity entity)
	{
		var level = entity.level();
		if(level.isDay())
		{
			return 0;
		}
		var pos = entity.blockPosition();
		float lightLevel = entity.getLightLevelDependentMagicValue();
		return level.canSeeSky(pos) ? entity.level().getMoonBrightness() : 0;
	}
	
	private Float lastMoonlight = null;
	
	@Override
	public void update(
			EntityTickEvent.Pre event,
			LivingEntity entity
	)
	{
		var level = entity.level();
		
		if(level.getGameTime() % 20 == 0)
		{
			float moonlight = this.getMoonlightLevel(entity);
			if(moonlight > 0)
			{
				entity.heal(moonlight * this.getMoonlightVitalityScale(entity));
			}
			
			if(lastMoonlight == null || lastMoonlight != moonlight)
			{
				lastMoonlight = moonlight;
				this.setDirty();
			}
		}
		
		if(entity instanceof Player player &&
		   !player.hasInfiniteMaterials())
		{
			long timeSinceSlaughter = entity.getData(DreadfulAttachments.LAST_KILLED_SECONDS_AGO);
			long cooldown = 30 * 60;
			if(timeSinceSlaughter > cooldown)
			{
				long over = timeSinceSlaughter - cooldown;
				if(level.isClientSide())
				{
					if(entity.tickCount % 20 == 0 &&
					   over % 60 == 0)
					{
						Proxies.get(DreadfulProxy.class).playEntityBoundSound(
								DreadfulSounds.LYCANTHROPY_HUNGER.get(),
								SoundSource.PLAYERS,
								1,
								1,
								entity
						);
					}
				}
				else
				{
					float exhaustion = 0.005f + ((over / 60f) * 0.01f);
					player.causeFoodExhaustion(exhaustion);
				}
			}
		}
	}
	
	private static boolean isPackMember(LivingEntity entity)
	{
		return entity instanceof TamableAnimal attackerTamable &&
			   entity.getType().is(DreadfulTags.EntityTypes.IS_PACK_MEMBER);
	}
	
	private static boolean isConsideredAlly(
			LivingEntity attacker,
			LivingEntity other
	)
	{
		if(isPackMember(attacker))
		{
			return ((TamableAnimal) attacker).isOwnedBy(other) &&
				   isLycan(other);
		}
		if(isPackMember(other))
		{
			return ((TamableAnimal) other).isOwnedBy(attacker);
		}
		return false;
	}
	
	@SubscribeEvent
	private static void onOutgoingDamage(LivingDamageEvent.Post event)
	{
		var source = event.getSource();
		if(source.is(DreadfulTags.DamageTypes.TRIGGERS_PACK_TACTICS) &&
		   source.getEntity() instanceof LivingEntity attacker &&
		   !attacker.level().isClientSide() &&
		   (isPackMember(attacker) ||
			isLycan(attacker)))
		{
			var nearbyAllies = attacker.level().getEntitiesOfClass(
					LivingEntity.class,
					new AABB(attacker.blockPosition()).inflate(10),
					(other) ->
							attacker != other &&
							isConsideredAlly(attacker, other)
			);
			int level = Mth.clamp(nearbyAllies.size() / 5, 0, 2);
			for(var ally : nearbyAllies)
			{
				ally.addEffect(new MobEffectInstance(
						DreadfulMobEffects.BOLSTERING_MIGHT,
						5 * 20,
						level,
						true,
						true
				));
			}
		}
	}
	
	@SubscribeEvent
	private static void onCrit(CriticalHitEvent event)
	{
		if(event.getTarget() instanceof LivingEntity target &&
		   event.getEntity().getMainHandItem().is(DreadfulTags.Items.MALIGNANT_WEAPON) &&
		   GeasEffectHandler.hasGeasEffect(target, DreadfulGeasa.LYCAN_CURSE))
		{
			event.setCriticalHit(true);
		}
	}
	
	@SubscribeEvent
	private static void onPlayerTick(PlayerTickEvent.Pre event)
	{
		var player = event.getEntity();
		if(player.level() instanceof ServerLevel level &&
		   player.tickCount % 4 == 0 &&
		   player.hasData(DreadfulAttachments.LYCAN_LUNGE))
		{
			MalumParticleEffectTypes.WIND_TRAIL
					.createEffect(player)
					.customData(new WindTrailParticleEffect.WindTrailParticleEffectData(player.getId(), 2, 4))
					.color(new Color(224, 230, 255))
					.spawn(level);
		}
	}
	
	@Override
	public boolean canFoodSatiate(
			LivingEntity entity,
			ItemStack stack
	)
	{
		return stack.is(Tags.Items.FOODS_RAW_MEAT);
	}
	
	@Override
	public void afterRemove(LivingEntity entity)
	{
		entity.removeData(DreadfulAttachments.EYES_OF_THE_NIGHT);
	}
	
	protected abstract float getMoonlightVitalityScale(LivingEntity entity);
}
