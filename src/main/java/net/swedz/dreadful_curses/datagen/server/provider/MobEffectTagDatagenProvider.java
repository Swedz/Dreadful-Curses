package net.swedz.dreadful_curses.datagen.server.provider;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulMobEffects;
import net.swedz.dreadful_curses.DreadfulTags;

public final class MobEffectTagDatagenProvider extends IntrinsicHolderTagsProvider<MobEffect>
{
	public MobEffectTagDatagenProvider(GatherDataEvent event)
	{
		super(
				event.getGenerator().getPackOutput(),
				Registries.MOB_EFFECT,
				event.getLookupProvider(),
				(effect) -> BuiltInRegistries.MOB_EFFECT.getResourceKey(effect).orElseThrow(),
				DreadfulCurses.ID,
				event.getExistingFileHelper()
		);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider provider)
	{
		this.tag(DreadfulTags.MobEffects.BYPASSES_NEGATIVE_EFFECT_DURATION_ATTRIBUTE)
				.add(DreadfulMobEffects.GUILT.get());
		
		this.tag(DreadfulTags.MobEffects.WEREWOLF_IMMUNE_FROM_EATING)
				.add(MobEffects.POISON.getKey())
				.add(MobEffects.HUNGER.getKey())
				.add(MobEffects.CONFUSION.getKey());
	}
	
	@Override
	public String getName()
	{
		return this.getClass().getSimpleName();
	}
}
