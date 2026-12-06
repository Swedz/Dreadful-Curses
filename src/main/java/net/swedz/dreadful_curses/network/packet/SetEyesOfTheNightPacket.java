package net.swedz.dreadful_curses.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.DarkVisionGeas;
import net.swedz.dreadful_curses.network.DreadfulCustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record SetEyesOfTheNightPacket(
		boolean state
) implements DreadfulCustomPacket
{
	public static final StreamCodec<ByteBuf, SetEyesOfTheNightPacket> STREAM_CODEC = ByteBufCodecs.BOOL
			.map(
					SetEyesOfTheNightPacket::new,
					SetEyesOfTheNightPacket::state
			);
	
	@Override
	public void handle(PacketContext context)
	{
		context.assertServerbound();
		
		var player = context.getPlayer();
		if(CursedGeasHelper.hasGeasOf(player, DarkVisionGeas.class))
		{
			player.setData(DreadfulAttachments.EYES_OF_THE_NIGHT, state);
		}
	}
}
