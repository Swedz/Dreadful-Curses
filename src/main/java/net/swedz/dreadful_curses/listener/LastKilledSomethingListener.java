package net.swedz.dreadful_curses.listener;

import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class LastKilledSomethingListener
{
	@SubscribeEvent(priority = EventPriority.LOWEST)
	private static void onDeath(LivingDeathEvent event)
	{
		var attacker = event.getSource().getEntity();
		if(attacker != null &&
		   !attacker.level().isClientSide())
		{
			attacker.setData(DreadfulAttachments.LAST_KILLED_SECONDS_AGO, 0L);
		}
	}
	
	@SubscribeEvent
	private static void onTick(PlayerTickEvent.Pre event)
	{
		var player = event.getEntity();
		if(player.tickCount % 20 == 0)
		{
			long ago = player.getData(DreadfulAttachments.LAST_KILLED_SECONDS_AGO);
			player.setData(DreadfulAttachments.LAST_KILLED_SECONDS_AGO, ago + 1L);
		}
	}
}
