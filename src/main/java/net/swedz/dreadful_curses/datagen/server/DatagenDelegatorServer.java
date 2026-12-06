package net.swedz.dreadful_curses.datagen.server;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import net.swedz.dreadful_curses.datagen.server.provider.BloodTierDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.BloodTierTagDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.DamageTypeTagDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.EntityTypeTagDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.GeasaTagDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.ItemTagDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.MobEffectTagDatagenProvider;
import net.swedz.dreadful_curses.datagen.server.provider.RecipesDatagenProvider;

import java.util.function.Function;

public final class DatagenDelegatorServer
{
	public static void configure(GatherDataEvent event)
	{
		event.createDatapackRegistryObjects(new RegistrySetBuilder()
				.add(BloodTier.KEY, (context) -> new BloodTierDatagenProvider(context).run()));
		
		add(event, ItemTagDatagenProvider::new);
		add(event, EntityTypeTagDatagenProvider::new);
		add(event, MobEffectTagDatagenProvider::new);
		add(event, DamageTypeTagDatagenProvider::new);
		add(event, BloodTierTagDatagenProvider::new);
		add(event, GeasaTagDatagenProvider::new);
		add(event, RecipesDatagenProvider::new);
	}
	
	private static void add(GatherDataEvent event, Function<GatherDataEvent, DataProvider> providerCreator)
	{
		event.getGenerator().addProvider(event.includeClient(), providerCreator.apply(event));
	}
}
