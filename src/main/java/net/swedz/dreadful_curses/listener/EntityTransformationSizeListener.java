package net.swedz.dreadful_curses.listener;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;

@EventBusSubscriber(modid = DreadfulCurses.ID)
public final class EntityTransformationSizeListener
{
	@SubscribeEvent
	private static void onEntitySize(EntityEvent.Size event)
	{
		if(event.getEntity() instanceof Player player &&
		   player.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			var geas = CursedGeasHelper.getGeasOf(player, TransformationGeas.class);
			if(geas == null)
			{
				return;
			}
			
			var playerBB = EntityType.PLAYER.getDimensions();
			var entityBB = geas.getTransformationEntityType().getDimensions();
			float scale = playerBB.height() / entityBB.height() * player.getScale();
			
			event.setNewSize(entityBB.scale(scale));
		}
	}
}
