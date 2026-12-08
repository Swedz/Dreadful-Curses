package net.swedz.dreadful_curses.client.listener;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanCurseGeas;

@EventBusSubscriber(modid = DreadfulCurses.ID, value = Dist.CLIENT)
public final class LycanLungeAbilityListener
{
	@SubscribeEvent
	private static void onMove(MovementInputUpdateEvent event)
	{
		var player = event.getEntity();
		if(player.onGround() &&
		   player.hasData(DreadfulAttachments.LYCAN_LUNGE))
		{
			LycanCurseGeas.lungeLand(player);
		}
	}
}
