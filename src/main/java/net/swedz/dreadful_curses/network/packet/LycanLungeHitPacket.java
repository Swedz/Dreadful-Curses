package net.swedz.dreadful_curses.network.packet;

import com.sammy.malum.core.handlers.GeasEffectHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanCurseGeas;
import net.swedz.dreadful_curses.network.DreadfulCustomPacket;
import net.swedz.tesseract.neoforge.packet.PacketContext;

public record LycanLungeHitPacket(
		int entityId
) implements DreadfulCustomPacket
{
	public static final StreamCodec<ByteBuf, LycanLungeHitPacket> STREAM_CODEC = ByteBufCodecs.VAR_INT
			.map(LycanLungeHitPacket::new, LycanLungeHitPacket::entityId);
	
	@Override
	public void handle(PacketContext context)
	{
		context.assertServerbound();
		
		var player = context.getPlayer();
		
		if(GeasEffectHandler.hasGeasEffect(player, DreadfulGeasa.LYCAN_CURSE) &&
		   player.hasData(DreadfulAttachments.TRANSFORMATION) &&
		   player.hasData(DreadfulAttachments.LYCAN_LUNGE))
		{
			var target = player.level().getEntity(entityId);
			if(target instanceof LivingEntity livingTarget)
			{
				LycanCurseGeas.lungeHit(player, livingTarget);
			}
		}
	}
}
