package net.swedz.dreadful_curses.datagen.server.provider;

import com.sammy.malum.registry.common.MalumTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.world.damagesource.DamageTypes;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulDamageTypes;
import net.swedz.dreadful_curses.DreadfulTags;

public final class DamageTypeTagDatagenProvider extends DamageTypeTagsProvider
{
	public DamageTypeTagDatagenProvider(GatherDataEvent event)
	{
		super(
				event.getGenerator().getPackOutput(),
				event.getLookupProvider(),
				DreadfulCurses.ID,
				event.getExistingFileHelper()
		);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DreadfulTags.DamageTypes.TRIGGERS_PACK_TACTICS)
				.add(DamageTypes.PLAYER_ATTACK)
				.add(DamageTypes.MOB_ATTACK)
				.add(DreadfulDamageTypes.LYCAN_CLAWS);
		
		this.tag(MalumTags.DamageTypeTags.SOUL_SHATTER_DAMAGE)
				.add(DreadfulDamageTypes.LYCAN_CLAWS);
	}
}
