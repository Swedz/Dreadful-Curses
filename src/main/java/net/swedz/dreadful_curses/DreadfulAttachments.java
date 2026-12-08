package net.swedz.dreadful_curses;

import com.mojang.serialization.Codec;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.Unit;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.swedz.dreadful_curses.item.huntsmanseye.DelayedReveal;
import net.swedz.dreadful_curses.lingeringcurse.hallucination.Hallucination;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

public final class DreadfulAttachments
{
	private static final DeferredRegister<AttachmentType<?>> REGISTRY = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, DreadfulCurses.ID);
	
	public static final Supplier<AttachmentType<Float>> BLOOD_ACCUMULATED = createNoSync(
			"blood_accumulated",
			() -> 0f
	);
	
	public static final Supplier<AttachmentType<Boolean>> EYES_OF_THE_NIGHT = create(
			"eyes_of_the_night",
			() -> AttachmentType.builder(() -> true)
					.serialize(Codec.BOOL)
					.sync(ByteBufCodecs.BOOL)
					.copyOnDeath()
					.build()
	);
	
	public static final Supplier<AttachmentType<Unit>> TRANSFORMATION = create(
			"transformation",
			() -> AttachmentType.<Unit>builder(() -> null)
					.serialize(Unit.CODEC)
					.sync(ByteBufCodecs.BOOL.map((value) -> value ? Unit.INSTANCE : null, Objects::nonNull))
					.copyOnDeath()
					.build()
	);
	
	public static final Supplier<AttachmentType<Integer>> LINGERING_CURSE = create(
			"lingering_curse",
			() -> AttachmentType.builder(() -> 0)
					.serialize(Codec.INT)
					.sync(ByteBufCodecs.VAR_INT)
					.copyOnDeath()
					.build()
	);
	
	public static final Supplier<AttachmentType<Hallucination>> CURRENT_HALLUCINATION = createNoSync(
			"current_hallucination",
			() -> null
	);
	
	public static final Supplier<AttachmentType<UUID>> HALLUCINATED_BY = create(
			"hallucinated_by",
			() -> AttachmentType.<UUID>builder(() -> null)
					.serialize(UUIDUtil.CODEC)
					.sync(UUIDUtil.STREAM_CODEC)
					.build()
	);
	
	public static final Supplier<AttachmentType<DelayedReveal>> DELAYED_REVEAL = createNoSync(
			"delayed_reveal",
			() -> null
	);
	
	public static final Supplier<AttachmentType<Unit>> REVEALED = createTransientState("revealed");
	
	public static final Supplier<AttachmentType<Unit>> USING_HUNTERS_LANTERN = createNoSync(
			"using_hunters_lantern",
			() -> null
	);
	
	public static final Supplier<AttachmentType<Integer>> LAST_REVEALED_TIME = createNoSync(
			"last_revealed_time",
			() -> Integer.MIN_VALUE
	);
	
	public static final Supplier<AttachmentType<Long>> LAST_KILLED_SECONDS_AGO = create(
			"last_killed_seconds_ago",
			() -> AttachmentType.builder(() -> 0L)
					.serialize(Codec.LONG)
					.sync(ByteBufCodecs.VAR_LONG)
					.copyOnDeath()
					.build()
	);
	
	public static final Supplier<AttachmentType<Unit>> LYCAN_LUNGE = createTransientState("lycan_lunge");
	
	private static <T> Supplier<AttachmentType<T>> create(
			String name,
			Supplier<AttachmentType<T>> supplier
	)
	{
		return REGISTRY.register(name, supplier);
	}
	
	private static <T> Supplier<AttachmentType<T>> createNoSync(
			String name,
			Supplier<T> defaultSupplier
	)
	{
		return create(
				name,
				() -> AttachmentType.builder(defaultSupplier).build()
		);
	}
	
	private static Supplier<AttachmentType<Unit>> createTransientState(
			String name
	)
	{
		return create(
				name,
				() -> AttachmentType.<Unit>builder(() -> null)
						.sync(ByteBufCodecs.BOOL.map((value) -> value ? Unit.INSTANCE : null, Objects::nonNull))
						.build()
		);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}
