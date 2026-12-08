package net.swedz.dreadful_curses.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.network.packet.LycanLungeHitPacket;
import net.swedz.dreadful_curses.network.packet.LycanLungePacket;
import net.swedz.dreadful_curses.network.packet.SetEyesOfTheNightPacket;
import net.swedz.dreadful_curses.network.packet.SetTransformationStatePacket;
import net.swedz.dreadful_curses.network.packet.TransformationEffectPacket;
import net.swedz.tesseract.neoforge.packet.PacketRegistry;

public final class DreadfulPackets
{
	private static final PacketRegistry<DreadfulCustomPacket> REGISTRY = PacketRegistry.create(DreadfulCurses.ID);
	
	public static CustomPacketPayload.Type<DreadfulCustomPacket> getType(Class<? extends DreadfulCustomPacket> packetClass)
	{
		return REGISTRY.getType(packetClass);
	}
	
	static
	{
		create("transformation_effect", TransformationEffectPacket.class, TransformationEffectPacket.STREAM_CODEC);
		create("set_eyes_of_the_night", SetEyesOfTheNightPacket.class, SetEyesOfTheNightPacket.STREAM_CODEC);
		create("set_transformation", SetTransformationStatePacket.class, SetTransformationStatePacket.STREAM_CODEC);
		create("lycan_lunge", LycanLungePacket.class, LycanLungePacket.STREAM_CODEC);
		create("lycan_lunge_hit", LycanLungeHitPacket.class, LycanLungeHitPacket.STREAM_CODEC);
	}
	
	private static <P extends DreadfulCustomPacket> void create(String id, Class<P> packetClass, StreamCodec<? super RegistryFriendlyByteBuf, P> packetCodec)
	{
		REGISTRY.create(id, packetClass, packetCodec);
	}
	
	public static void init(IEventBus bus)
	{
		bus.addListener(RegisterPayloadHandlersEvent.class, REGISTRY::registerAll);
	}
}
