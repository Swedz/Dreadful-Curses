package net.swedz.dreadful_curses.item.huntsmanseye;

import com.google.common.collect.Sets;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.DreadfulSounds;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.proxy.DreadfulProxy;
import net.swedz.tesseract.neoforge.proxy.Proxies;
import team.lodestar.lodestone.handlers.screenparticle.ParticleEmitterHandler;
import team.lodestar.lodestone.registry.common.particle.LodestoneScreenParticleTypes;
import team.lodestar.lodestone.systems.easing.Easing;
import team.lodestar.lodestone.systems.particle.builder.ScreenParticleBuilder;
import team.lodestar.lodestone.systems.particle.data.GenericParticleData;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleData;
import team.lodestar.lodestone.systems.particle.data.spin.SpinParticleData;
import team.lodestar.lodestone.systems.particle.screen.ScreenParticleHolder;

import java.awt.Color;
import java.util.Comparator;
import java.util.Set;
import java.util.UUID;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class MedallionOfTheHuntsmansThirdEyeItem extends Item implements ParticleEmitterHandler.ItemParticleSupplier
{
	public MedallionOfTheHuntsmansThirdEyeItem(Properties properties)
	{
		super(properties
				.stacksTo(1));
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(
			Level level,
			Player player,
			InteractionHand hand
	)
	{
		var stack = player.getItemInHand(hand);
		
		player.startUsingItem(hand);
		
		if(level.isClientSide())
		{
			player.setData(DreadfulAttachments.USING_HUNTERS_LANTERN, Unit.INSTANCE);
			
			Proxies.get(DreadfulProxy.class).startUseHuntersLanternSound(player);
		}
		
		return InteractionResultHolder.consume(stack);
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack)
	{
		return UseAnim.CUSTOM;
	}
	
	@Override
	public int getUseDuration(
			ItemStack stack,
			LivingEntity entity
	)
	{
		return 40;
	}
	
	@Override
	public void releaseUsing(
			ItemStack stack,
			Level level,
			LivingEntity entity,
			int timeCharged
	)
	{
		level.playSound(
				null,
				entity.getX(),
				entity.getY(),
				entity.getZ(),
				DreadfulSounds.HUNTSMANS_EYE_INTERRUPTED.get(),
				SoundSource.PLAYERS,
				1,
				1
		);
		
		if(level.isClientSide())
		{
			entity.removeData(DreadfulAttachments.USING_HUNTERS_LANTERN);
		}
	}
	
	private static double getRevealDistance(Player player)
	{
		return GeasEffectHandler.hasGeasEffect(player, DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER) ? 64 : 32;
	}
	
	private static int getRevealCooldown()
	{
		return 30 * 20;
	}
	
	private static boolean canBeRevealed(LivingEntity entity)
	{
		return CursedGeasHelper.isMonstrous(entity) &&
			   entity.getData(DreadfulAttachments.LAST_REVEALED_TIME) + getRevealCooldown() < entity.tickCount;
	}
	
	private record NearbyEntity(
			LivingEntity entity,
			double distanceSquared
	)
	{
	}
	
	@Override
	public ItemStack finishUsingItem(
			ItemStack stack,
			Level level,
			LivingEntity entity
	)
	{
		if(level.isClientSide())
		{
			entity.removeData(DreadfulAttachments.USING_HUNTERS_LANTERN);
			
			Proxies.get(DreadfulProxy.class).playEntityBoundSound(
					DreadfulSounds.HUNTSMANS_EYE_ACTIVATED.get(),
					SoundSource.PLAYERS,
					1,
					1,
					entity
			);
		}
		
		if(entity instanceof Player player)
		{
			player.getCooldowns().addCooldown(stack.getItem(), 60 * 20);
			
			if(!level.isClientSide())
			{
				double maxDistance = getRevealDistance(player);
				var bounds = new AABB(player.blockPosition()).inflate(maxDistance);
				var entities = level.getEntitiesOfClass
								(
										LivingEntity.class,
										bounds,
										MedallionOfTheHuntsmansThirdEyeItem::canBeRevealed
								)
						.stream()
						.map((target) -> new NearbyEntity(
								target,
								target.distanceToSqr(player)
						))
						.sorted(Comparator.comparingDouble(NearbyEntity::distanceSquared))
						.toList();
				double maxDistanceSquared = Mth.square(maxDistance);
				for(var entry : entities)
				{
					var target = entry.entity();
					var distanceSquared = entry.distanceSquared();
					double delta = distanceSquared / maxDistanceSquared;
					int delay = (int) Mth.lerp(delta, 0, 20);
					var data = new DelayedReveal(player.getUUID(), delta, target.tickCount + delay);
					target.setData(DreadfulAttachments.DELAYED_REVEAL, data);
					target.setData(DreadfulAttachments.LAST_REVEALED_TIME, target.tickCount);
				}
			}
		}
		return stack;
	}
	
	private static Set<UUID> HEARD_REVEAL_SOUND_THIS_TICK = Sets.newConcurrentHashSet();
	
	@SubscribeEvent(priority = EventPriority.HIGHEST)
	private static void onPreTick(LevelTickEvent.Pre event)
	{
		HEARD_REVEAL_SOUND_THIS_TICK.clear();
	}
	
	private static void revealEntity(
			ServerLevel level,
			LivingEntity entity,
			DelayedReveal data
	)
	{
		var caster = level.getEntity(data.caster());
		if(caster != null &&
		   HEARD_REVEAL_SOUND_THIS_TICK.add(caster.getUUID()))
		{
			level.playSound(
					null,
					caster.getX(),
					caster.getY(),
					caster.getZ(),
					DreadfulSounds.HUNTSMANS_EYE_REVEALED.get(),
					SoundSource.PLAYERS,
					1,
					(float) data.delta() + 0.5f
			);
		}
		
		entity.addEffect(new MobEffectInstance(
				DreadfulMobEffects.REVEALED,
				10 * 20,
				0,
				false,
				false
		));
	}
	
	@SubscribeEvent
	private static void onEntityTick(EntityTickEvent.Pre event)
	{
		if(event.getEntity().level() instanceof ServerLevel level &&
		   event.getEntity() instanceof LivingEntity entity &&
		   entity.hasData(DreadfulAttachments.DELAYED_REVEAL))
		{
			var data = entity.getData(DreadfulAttachments.DELAYED_REVEAL);
			if(data.shouldEnd(entity.tickCount))
			{
				entity.removeData(DreadfulAttachments.DELAYED_REVEAL);
				revealEntity(level, entity, data);
			}
		}
	}
	
	@Override
	public void spawnLateParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			ItemStack stack,
			float x,
			float y
	)
	{
		var firstColor = new Color(255, 255, 255);
		var secondColor = new Color(255, 255, 0);
		
		float alphaMultiplier = 0.25f;
		float time = level.getGameTime() + partialTick;
		var spinDataBuilder = SpinParticleData.create(0, 1).setSpinOffset(0.025f * time % 6.28f).setEasing(Easing.EXPO_IN_OUT);
		ScreenParticleBuilder.create(LodestoneScreenParticleTypes.STAR, target)
				.setTransparencyData(GenericParticleData.create(0.11f * alphaMultiplier, 0f).setEasing(Easing.QUINTIC_IN).build())
				.setScaleData(GenericParticleData.create((float) (0.75f + Math.sin(time * 0.05f) * 0.125f), 0).build())
				.setColorData(ColorParticleData.create(firstColor, secondColor).setCoefficient(1.25f).build())
				.setSpinData(spinDataBuilder.build())
				.setLifetime(7)
				.setRandomOffset(0.05f)
				.spawnOnStack(-3, -3)
				.setScaleData(GenericParticleData.create((float) (0.75f - Math.sin(time * 0.075f) * 0.125f), 0).build())
				.setColorData(ColorParticleData.create(secondColor, firstColor).build())
				.setSpinData(spinDataBuilder.setSpinOffset(0.785f - 0.01f * time % 6.28f).build())
				.spawnOnStack(-3, -3);
	}
}
