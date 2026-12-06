package net.swedz.dreadful_curses;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.swedz.dreadful_curses.attribute.PercentageRangedAttribute;
import net.swedz.dreadful_curses.datagen.client.provider.LanguageDatagenProvider;

public final class DreadfulAttributes
{
	public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, DreadfulCurses.ID);
	
	public static final ResourceLocation BASE_LIFE_STEAL_ID = DreadfulCurses.id("base_life_steal");
	
	public static final DeferredHolder<Attribute, Attribute> LIFE_STEAL = register(
			"life_steal",
			"Life Steal",
			Attribute.Sentiment.POSITIVE,
			0,
			0,
			2,
			BASE_LIFE_STEAL_ID
	);
	
	public static final ResourceLocation BASE_LIFE_FEED_ID = DreadfulCurses.id("base_life_feed");
	
	public static final DeferredHolder<Attribute, Attribute> LIFE_FEED = register(
			"life_feed",
			"Life Feed",
			Attribute.Sentiment.POSITIVE,
			0,
			0,
			2,
			BASE_LIFE_FEED_ID
	);
	
	public static final ResourceLocation BASE_NEGATIVE_EFFECT_DURATION_ID = DreadfulCurses.id("base_negative_effect_duration");
	
	public static final DeferredHolder<Attribute, Attribute> NEGATIVE_EFFECT_DURATION = register(
			"negative_effect_duration",
			"Negative Effect Duration",
			Attribute.Sentiment.NEGATIVE,
			1,
			0,
			1024,
			BASE_NEGATIVE_EFFECT_DURATION_ID
	);
	
	public static final ResourceLocation BASE_MOVEMENT_EXHAUSTION_ID = DreadfulCurses.id("base_movement_exhaustion");
	
	public static final DeferredHolder<Attribute, Attribute> MOVEMENT_EXHAUSTION = register(
			"movement_exhaustion",
			"Movement Exhaustion",
			Attribute.Sentiment.NEGATIVE,
			1,
			0,
			1024,
			BASE_MOVEMENT_EXHAUSTION_ID
	);
	
	private static DeferredHolder<Attribute, Attribute> register(
			String name,
			String englishName,
			Attribute.Sentiment sentiment,
			double baseValue,
			double minValue,
			double maxValue,
			ResourceLocation baseId
	)
	{
		var descriptionId = DreadfulCurses.id(name).toLanguageKey("attribute.name");
		LanguageDatagenProvider.include(descriptionId, englishName);
		return REGISTRY.register(
				name,
				() -> new PercentageRangedAttribute(descriptionId, baseValue, minValue, maxValue, baseId)
						.setSentiment(sentiment)
						.setSyncable(true)
		);
	}
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
		
		bus.addListener((EntityAttributeModificationEvent event) ->
				event.getTypes().forEach((entityType) ->
				{
					for(var entry : REGISTRY.getEntries())
					{
						event.add(entityType, entry);
					}
				}));
	}
}
