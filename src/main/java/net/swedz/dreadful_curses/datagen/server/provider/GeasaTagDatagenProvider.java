package net.swedz.dreadful_curses.datagen.server.provider;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.magic.MalumGeasEffectTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;

public final class GeasaTagDatagenProvider extends IntrinsicHolderTagsProvider<GeasEffectType>
{
	public GeasaTagDatagenProvider(GatherDataEvent event)
	{
		super(
				event.getGenerator().getPackOutput(),
				MalumGeasEffectTypes.GEAS_TYPES_KEY,
				event.getLookupProvider(),
				(geas) -> MalumGeasEffectTypes.GEAS_TYPES_REGISTRY.getHolder(geas.getRegistryName()).orElseThrow().getKey(),
				DreadfulCurses.ID,
				event.getExistingFileHelper()
		);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DreadfulTags.Geasa.IS_CURSE)
				.add(DreadfulGeasa.SANGUINE_CURSE.get())
				.add(DreadfulGeasa.UMBRAL_CURSE.get())
				.add(DreadfulGeasa.LUNAR_CURSE.get())
				.add(DreadfulGeasa.LYCAN_CURSE.get());
		
		this.tag(DreadfulTags.Geasa.INCOMPATIBLE_WITH_CURSES)
				.addTag(DreadfulTags.Geasa.IS_CURSE)
				.add(DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER.get());
	}
}
