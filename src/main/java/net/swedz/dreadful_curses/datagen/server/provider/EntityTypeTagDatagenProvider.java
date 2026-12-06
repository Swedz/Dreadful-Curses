package net.swedz.dreadful_curses.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulTags;

public final class EntityTypeTagDatagenProvider extends EntityTypeTagsProvider
{
	public EntityTypeTagDatagenProvider(GatherDataEvent event)
	{
		super(event.getGenerator().getPackOutput(), event.getLookupProvider(), DreadfulCurses.ID, event.getExistingFileHelper());
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DreadfulTags.EntityTypes.BLOODLESS)
				.addTag(EntityTypeTags.UNDEAD)
				.remove(EntityTypeTags.ZOMBIES)
				.add(EntityType.IRON_GOLEM)
				.add(EntityType.SNOW_GOLEM)
				.add(EntityType.ARMOR_STAND)
				.add(EntityType.VEX)
				.add(EntityType.ALLAY)
				.add(EntityType.GUARDIAN)
				.add(EntityType.ELDER_GUARDIAN)
				.add(EntityType.BLAZE)
				.add(EntityType.BREEZE)
				.add(EntityType.SLIME)
				.add(EntityType.MAGMA_CUBE)
				.addOptional(ResourceLocation.fromNamespaceAndPath("dummmmmmy", "target_dummy"));
		
		this.tag(DreadfulTags.EntityTypes.MORTAL_BLOODED)
				.add(EntityType.VILLAGER)
				.add(EntityType.WANDERING_TRADER)
				.add(EntityType.PLAYER);
		
		this.tag(DreadfulTags.EntityTypes.LEGENDARY_BLOODED)
				.addTag(Tags.EntityTypes.BOSSES)
				.add(EntityType.WARDEN);
		
		this.tag(DreadfulTags.EntityTypes.IS_PACK_MEMBER)
				.add(EntityType.WOLF);
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}
