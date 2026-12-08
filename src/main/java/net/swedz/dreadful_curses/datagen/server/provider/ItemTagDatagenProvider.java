package net.swedz.dreadful_curses.datagen.server.provider;

import com.sammy.malum.registry.common.MalumTags;
import com.sammy.malum.registry.common.item.MalumItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulItems;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.tesseract.neoforge.registry.holder.ItemHolder;

import java.util.Comparator;
import java.util.concurrent.CompletableFuture;

public final class ItemTagDatagenProvider extends ItemTagsProvider
{
	public ItemTagDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), event.getLookupProvider(), CompletableFuture.completedFuture(TagLookup.empty()), DreadfulCurses.ID, event.getExistingFileHelper());
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		for(ItemHolder<?> item : DreadfulItems.values().stream().sorted(Comparator.comparing((item) -> item.identifier().id())).toList())
		{
			for(TagKey<Item> tag : item.tags())
			{
				this.tag(tag).add(item.asItem());
			}
		}
		
		this.tag(DreadfulTags.Items.WEREWOLF_FOODS)
				.addTag(Tags.Items.FOODS_RAW_MEAT)
				.addTag(Tags.Items.FOODS_RAW_FISH);
		
		this.tag(DreadfulTags.Items.CURSED)
				.addOptionalTag(MalumTags.ItemTags.SCYTHES_COMMON);
		
		this.tag(DreadfulTags.Items.MALIGNANT_WEAPON)
				.add(MalumItems.WEIGHT_OF_WORLDS.get())
				.add(MalumItems.EDGE_OF_DELIVERANCE.get())
				.add(MalumItems.SUNDERING_ANCHOR.get())
				.add(MalumItems.UNWINDING_CHAOS.get());
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}
