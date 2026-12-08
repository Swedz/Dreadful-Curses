package net.swedz.dreadful_curses.geas;

import com.sammy.malum.core.systems.geas.GeasEffect;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.network.packet.TransformationEffectPacket;
import net.swedz.tesseract.neoforge.cooldown.PlayerCooldowns;

public interface TransformationGeas
{
	ResourceLocation TRANSFORMATION_COOLDOWN_KEY = DreadfulCurses.id("transformation_cooldown");
	
	private static boolean canTransform(LivingEntity entity)
	{
		return !entity.hasEffect(DreadfulMobEffects.SHIFTERS_BANE);
	}
	
	private static void playTransformationEffect(
			TransformationGeas geas,
			LivingEntity entity,
			boolean state,
			boolean sendEffectPacketToSelf
	)
	{
		if(geas.hasTransformationEffect(entity, state))
		{
			var level = entity.level();
			if(level instanceof ServerLevel serverLevel)
			{
				new TransformationEffectPacket(entity.getId(), state)
						.broadcastToClients(serverLevel, (other) -> sendEffectPacketToSelf || other != entity);
			}
			else if(level.isClientSide())
			{
				geas.onTransformEffect(entity, state);
			}
		}
	}
	
	static boolean tryTransformation(
			TransformationGeas geas,
			LivingEntity entity,
			boolean state
	)
	{
		if(entity instanceof Player player &&
		   PlayerCooldowns.isOnCooldown(player, TransformationGeas.TRANSFORMATION_COOLDOWN_KEY))
		{
			return false;
		}
		
		if(entity instanceof Player player)
		{
			PlayerCooldowns.add(player, TransformationGeas.TRANSFORMATION_COOLDOWN_KEY, geas.getTransformationCooldown());
		}
		
		if(!canTransform(entity))
		{
			TransformationGeas.playTransformationEffect(geas, entity, true, false);
			
			if(!entity.level().isClientSide())
			{
				CursedGeasHelper.karma(entity, entity.getMaxHealth() * 0.1f);
			}
			
			return true;
		}
		
		doTransformation(geas, entity, state, false);
		
		return true;
	}
	
	static void doTransformation(
			TransformationGeas geas,
			LivingEntity entity,
			boolean state,
			boolean sendEffectPacketToSelf
	)
	{
		if(state)
		{
			entity.setData(DreadfulAttachments.TRANSFORMATION, Unit.INSTANCE);
		}
		else
		{
			entity.removeData(DreadfulAttachments.TRANSFORMATION);
		}
		
		if(geas instanceof GeasEffect effect)
		{
			effect.setDirty();
			effect.updateAttributes(entity);
			entity.refreshDimensions();
			entity.setBoundingBox(entity.getDimensions(entity.getPose()).makeBoundingBox(entity.position()));
		}
		
		TransformationGeas.playTransformationEffect(geas, entity, state, sendEffectPacketToSelf);
		
		geas.onTransform(entity, state);
	}
	
	EntityType<?> getTransformationEntityType();
	
	SoundEvent getTransformationHurtSound();
	
	default void applyTransformationEntityProperties(
			Player player,
			Entity entity
	)
	{
	}
	
	long getTransformationCooldown();
	
	default void onTransform(
			LivingEntity entity,
			boolean state
	)
	{
	}
	
	boolean hasTransformationEffect(
			LivingEntity entity,
			boolean state
	);
	
	default void onTransformEffect(
			LivingEntity entity,
			boolean state
	)
	{
	}
}
