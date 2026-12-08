package net.swedz.dreadful_curses;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;

import java.util.function.Supplier;

public final class DreadfulSounds
{
	private static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, DreadfulCurses.ID);
	
	public static final Supplier<SoundEvent> CURSED_TRANSFORMATION = createVariableRangeEvent("cursed.transformation", "Cursed Transformation");
	
	public static final Supplier<SoundEvent> LINGERING_CURSE_HEARTBEAT  = createVariableRangeEvent("lingering_curse.heartbeat", "Heartbeat");
	public static final Supplier<SoundEvent> LINGERING_CURSE_STARVATION = createVariableRangeEvent("lingering_curse.starvation", "Curse of Starvation");
	public static final Supplier<SoundEvent> LINGERING_CURSE_LEVITATION = createVariableRangeEvent("lingering_curse.levitation", "Curse of Levitation");
	
	public static final Supplier<SoundEvent> HUNTSMANS_EYE_USING       = createVariableRangeEvent("huntsmans_eye.using", "Casting Huntsman's Eye");
	public static final Supplier<SoundEvent> HUNTSMANS_EYE_INTERRUPTED = createVariableRangeEvent("huntsmans_eye.interrupted", "Interrupted Huntsman's Eye");
	public static final Supplier<SoundEvent> HUNTSMANS_EYE_ACTIVATED   = createVariableRangeEvent("huntsmans_eye.activated", "Activated Huntsman's Eye");
	public static final Supplier<SoundEvent> HUNTSMANS_EYE_REVEALED    = createVariableRangeEvent("huntsmans_eye.revealed", "Monster Revealed");
	
	public static final Supplier<SoundEvent> LYCANTHROPY_HUNGER = createVariableRangeEvent("lycanthropy.hunger", "Lycan Hungers");
	public static final Supplier<SoundEvent> LYCANTHROPY_CLAWS  = createVariableRangeEvent("lycanthropy.claws", "Lycan Claws");
	public static final Supplier<SoundEvent> LYCANTHROPY_LUNGE  = createVariableRangeEvent("lycanthropy.lunge", "Lycan Lunges");
	public static final Supplier<SoundEvent> LYCANTHROPY_BITE   = createVariableRangeEvent("lycanthropy.bite", "Lycan Bites");
	
	private static Supplier<SoundEvent> createVariableRangeEvent(
			String name,
			String englishName
	)
	{
		var id = DreadfulCurses.id(name);
		LanguageDatagenProvider.include(id.toLanguageKey("subtitles"), englishName);
		return REGISTRY.register(name, () -> SoundEvent.createVariableRangeEvent(id));
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}
