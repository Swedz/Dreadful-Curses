package net.swedz.dreadful_curses.network.packet;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanCurseGeas;
import net.swedz.dreadful_curses.network.DreadfulCustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record LycanLungePacket(
		boolean state
) implements DreadfulCustomPacket
{
	public static final StreamCodec<ByteBuf, LycanLungePacket> STREAM_CODEC = ByteBufCodecs.BOOL
			.map(LycanLungePacket::new, LycanLungePacket::state);
	
	@Override
	public void handle(PacketContext context)
	{
		context.assertServerbound();
		
		var player = context.getPlayer();
		
		if(GeasEffectHandler.hasGeasEffect(player, DreadfulGeasa.LYCAN_CURSE) &&
		   player.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			if(state)
			{
				if(LycanCurseGeas.canLunge(player))
				{
					LycanCurseGeas.lunge(player);
				}
			}
			else
			{
				LycanCurseGeas.lungeLand(player);
			}
		}
	}
}
