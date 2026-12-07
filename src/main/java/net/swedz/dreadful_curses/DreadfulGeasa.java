package net.swedz.dreadful_curses;

import com.sammy.malum.core.systems.geas.GeasEffect;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.core.systems.registry.DeferredGeasTypes;
import com.sammy.malum.core.systems.registry.GeasHolder;
import com.sammy.malum.core.systems.registry.SpiritHolder;
import com.sammy.malum.core.systems.spirit.type.SpiritArcanaType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;
import net.swedz.dreadful_curses.geas.lycanthropy.LunarCurseGeas;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanCurseGeas;
import net.swedz.dreadful_curses.geas.monsterhunter.MonsterHunterOathGeas;
import net.swedz.dreadful_curses.geas.vampirism.SanguineCurseGeas;
import net.swedz.dreadful_curses.geas.vampirism.UmbralCurseGeas;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

import static com.sammy.malum.registry.common.magic.MalumSpiritTypes.*;

public final class DreadfulGeasa
{
	private static final DeferredGeasTypes REGISTRY = DeferredGeasTypes.create(DreadfulCurses.ID);
	
	public static final GeasHolder<GeasEffectType> OATH_OF_THE_MONSTER_HUNTER = register(
			"oath_of_the_monster_hunter",
			"Oath of the Monster Hunter",
			"To expunge all evil from the world",
			MonsterHunterOathGeas::new,
			List.of(INFERNAL_SPIRIT, AERIAL_SPIRIT)
	);
	
	public static final GeasHolder<GeasEffectType> SANGUINE_CURSE = register(
			"sanguine_curse",
			"Sanguine Curse",
			"Reject thy humanity",
			SanguineCurseGeas::new,
			List.of(UMBRAL_SPIRIT)
	);
	
	public static final GeasHolder<GeasEffectType> UMBRAL_CURSE = register(
			"umbral_curse",
			"Umbral Curse",
			"Embrace the darkness",
			UmbralCurseGeas::new,
			List.of(UMBRAL_SPIRIT)
	);
	
	public static final GeasHolder<GeasEffectType> LUNAR_CURSE = register(
			"lunar_curse",
			"Lunar Curse",
			"Answer the call of the moon",
			LunarCurseGeas::new,
			List.of(UMBRAL_SPIRIT)
	);
	
	public static final GeasHolder<GeasEffectType> LYCAN_CURSE = register(
			"lycan_curse",
			"Lycan Curse",
			"Unleash the beast within",
			LycanCurseGeas::new,
			List.of(UMBRAL_SPIRIT)
	);
	
	public static Collection<DeferredHolder<GeasEffectType, ? extends GeasEffectType>> values()
	{
		return REGISTRY.getEntries();
	}
	
	private static GeasHolder<GeasEffectType> register(
			String name,
			String englishName,
			String subtext,
			Supplier<GeasEffect> effect,
			List<SpiritHolder<SpiritArcanaType>> spiritTypes
	)
	{
		LanguageDatagenProvider.include(DreadfulCurses.ID + ".gui.geas." + name, englishName);
		LanguageDatagenProvider.include(DreadfulCurses.ID + ".gui.geas." + name + ".tooltip", subtext);
		return REGISTRY.register(name, () -> new GeasEffectType(effect, spiritTypes));
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
}
