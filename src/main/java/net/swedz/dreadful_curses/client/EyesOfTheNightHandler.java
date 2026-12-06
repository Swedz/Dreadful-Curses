package net.swedz.dreadful_curses.client;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.client.shader.DarkVisionPostProcessor;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.DarkVisionGeas;
import net.swedz.dreadful_curses.network.packet.SetEyesOfTheNightPacket;

@EventBusSubscriber(modid = DreadfulCurses.ID, value = Dist.CLIENT)
public final class EyesOfTheNightHandler
{
	private static Boolean ENABLED = null;
	
	private static int getTransitionTicks()
	{
		return 5;
	}
	
	private static final Transition LIGHT_TRANSITION  = new Transition();
	private static final Transition SHADER_TRANSITION = new Transition();
	
	private static boolean isEnabled()
	{
		if(ENABLED != null)
		{
			return ENABLED;
		}
		var player = Minecraft.getInstance().player;
		if(player == null)
		{
			return false;
		}
		ENABLED = player.getData(DreadfulAttachments.EYES_OF_THE_NIGHT);
		return ENABLED;
	}
	
	public static void toggle()
	{
		var player = Minecraft.getInstance().player;
		if(player == null)
		{
			return;
		}
		ENABLED = ENABLED == null || !ENABLED;
		new SetEyesOfTheNightPacket(ENABLED).sendToServer();
	}
	
	@SubscribeEvent
	private static void onSetup(FMLClientSetupEvent event)
	{
		PostererProcessHandler.addInstance(DarkVisionPostProcessor.INSTANCE);
	}
	
	public static float getShaderProgress()
	{
		return SHADER_TRANSITION.getProgress();
	}
	
	@SubscribeEvent
	private static void onTick(ClientTickEvent.Post event)
	{
		var player = Minecraft.getInstance().player;
		if(player == null)
		{
			ENABLED = null;
			LIGHT_TRANSITION.reset();
			SHADER_TRANSITION.reset();
			DarkVisionPostProcessor.INSTANCE.setActive(false);
			return;
		}
		
		var darkVision = CursedGeasHelper.getGeasOf(player, DarkVisionGeas.class);
		if(darkVision == null)
		{
			ENABLED = null;
		}
		
		boolean lightActive = darkVision != null && isEnabled();
		boolean shaderActive = lightActive && darkVision.isDarkVisionColorless();
		
		LIGHT_TRANSITION.setTarget(lightActive);
		LIGHT_TRANSITION.tick();
		
		SHADER_TRANSITION.setTarget(shaderActive);
		SHADER_TRANSITION.tick();
		
		DarkVisionPostProcessor.INSTANCE.setActive(SHADER_TRANSITION.isActive());
	}
	
	public static float substituteLightLevel(int lightLevel, float value)
	{
		if(LIGHT_TRANSITION.isActive())
		{
			float progress = LIGHT_TRANSITION.getProgress();
			return Math.max(lightLevel, Mth.lerp(progress, 0, 5)) / 15f;
		}
		return value;
	}
	
	private static final class Transition
	{
		private int     currentTicks  = 0;
		private int     previousTicks = 0;
		private boolean targetActive  = false;
		private boolean active        = false;
		
		private Transition()
		{
		}
		
		private void setTarget(boolean target)
		{
			targetActive = target;
			if(target && !active)
			{
				active = true;
			}
		}
		
		private void tick()
		{
			if(!active)
			{
				return;
			}
			
			previousTicks = currentTicks;
			
			if(targetActive)
			{
				if(currentTicks < getTransitionTicks())
				{
					currentTicks++;
				}
			}
			else
			{
				if(currentTicks > 0)
				{
					currentTicks--;
				}
				else
				{
					active = false;
				}
			}
		}
		
		private float getProgress()
		{
			float partialTicks = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true);
			float interpolatedTicks = Mth.lerp(partialTicks, previousTicks, currentTicks);
			return Mth.clamp(interpolatedTicks / (float) getTransitionTicks(), 0, 1);
		}
		
		private boolean isActive()
		{
			return active;
		}
		
		private void reset()
		{
			currentTicks = 0;
			previousTicks = 0;
			targetActive = false;
			active = false;
		}
	}
}
