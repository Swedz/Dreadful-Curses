package net.swedz.dreadful_curses.datagen.server.provider;

import com.sammy.malum.datagen.recipe.builder.SoulBindingRecipeBuilder;
import com.sammy.malum.datagen.recipe.builder.SpiritInfusionRecipeBuilder;
import com.sammy.malum.registry.common.item.MalumItems;
import com.sammy.malum.registry.common.magic.MalumSpiritTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.swedz.dreadful_curses.DreadfulComponents;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulItems;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import net.swedz.dreadful_curses.datagen.builtin.BuiltinBloodTiers;
import net.swedz.tesseract.neoforge.compat.vanilla.recipe.ShapedRecipeBuilder;

public final class RecipesDatagenProvider extends RecipeProvider
{
	public RecipesDatagenProvider(GatherDataEvent event)
	{
		super(
				event.getGenerator().getPackOutput(),
				event.getLookupProvider()
		);
	}
	
	@Override
	protected void buildRecipes(
			RecipeOutput output,
			HolderLookup.Provider registryAccess
	)
	{
		new ShapedRecipeBuilder()
				.define('B', MalumItems.ENCYCLOPEDIA_ESOTERICA.get())
				.define('C', ItemTags.CANDLES)
				.define('S', MalumItems.CURSED_SAPBALL.get())
				.define('H', Items.SKELETON_SKULL, Items.WITHER_SKELETON_SKULL)
				.pattern("BC")
				.pattern("SH")
				.output(DreadfulItems.ENCYCLOPEDIA_OF_CURSES, 1)
				.offerTo(output, DreadfulCurses.id("encyclopedia_of_curses"));
		
		new SpiritInfusionRecipeBuilder
				(
						MalumItems.FUSED_CONSCIOUSNESS.get(),
						1,
						DreadfulItems.CURSED_RESONANCE.asItem(),
						1
				)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 32)
				.addSpirit(MalumSpiritTypes.ELDRITCH_SPIRIT, 16)
				.addExtraItem(Items.NETHER_STAR, 1)
				.addExtraItem(MalumItems.MALIGNANT_PEWTER_INGOT.get(), 4)
				.addExtraItem(MalumItems.CURSED_SAPBALL.get(), 32)
				.addExtraItem(MalumItems.VOID_SALTS.get(), 64)
				.addExtraItem(MalumItems.MNEMONIC_FRAGMENT.get(), 16)
				.save(output);
		
		new SpiritInfusionRecipeBuilder
				(
						Items.IRON_SWORD,
						1,
						DreadfulItems.BLOODLUST.asItem(),
						1
				)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 16)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 16)
				.addSpirit(MalumSpiritTypes.AQUEOUS_SPIRIT, 8)
				.addExtraItem(MalumItems.REFINED_SOULSTONE.get(), 16)
				.addExtraItem(MalumItems.LIVING_FLESH.get(), 4)
				.addExtraItem(MalumItems.HALLOWED_GOLD_INGOT.get(), 2)
				.save(output);
		
		new SpiritInfusionRecipeBuilder
				(
						Items.ENDER_EYE,
						1,
						DreadfulItems.MEDALLION_OF_THE_HUNTSMANS_THIRD_EYE.asItem(),
						1
				)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 16)
				.addSpirit(MalumSpiritTypes.ARCANE_SPIRIT, 16)
				.addSpirit(MalumSpiritTypes.ELDRITCH_SPIRIT, 8)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 4)
				.addExtraItem(MalumItems.HALLOWED_GOLD_INGOT.get(), 16)
				.addExtraItem(MalumItems.CTHONIC_GOLD_FRAGMENT.get(), 4)
				.addExtraItem(MalumItems.WARP_FLUX.get(), 2)
				.save(output);
		
		new SpiritInfusionRecipeBuilder
				(
						Items.HONEY_BOTTLE,
						1,
						DreadfulItems.SHIFTERS_BANE_BOTTLE.asItem(),
						2
				)
				.addSpirit(MalumSpiritTypes.AQUEOUS_SPIRIT, 2)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 2)
				.addSpirit(MalumSpiritTypes.INFERNAL_SPIRIT, 2)
				.addExtraItem(MalumItems.AURIC_EMBERS.get(), 1)
				.addExtraItem(MalumItems.VOID_SALTS.get(), 1)
				.save(output);
		
		new SpiritInfusionRecipeBuilder
				(
						Items.HONEY_BOTTLE,
						1,
						DreadfulItems.SHIFTERS_BANE_SPLASH_BOTTLE.asItem(),
						2
				)
				.addSpirit(MalumSpiritTypes.AQUEOUS_SPIRIT, 3)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 2)
				.addSpirit(MalumSpiritTypes.INFERNAL_SPIRIT, 2)
				.addExtraItem(MalumItems.AURIC_EMBERS.get(), 1)
				.addExtraItem(MalumItems.VOID_SALTS.get(), 1)
				.addExtraItem(Items.GUNPOWDER, 1)
				.save(output);
		
		new SpiritInfusionRecipeBuilder
				(
						Items.HONEY_BOTTLE,
						1,
						DreadfulItems.SHIFTERS_BANE_LINGERING_BOTTLE.asItem(),
						2
				)
				.addSpirit(MalumSpiritTypes.AQUEOUS_SPIRIT, 4)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 2)
				.addSpirit(MalumSpiritTypes.INFERNAL_SPIRIT, 2)
				.addExtraItem(MalumItems.AURIC_EMBERS.get(), 1)
				.addExtraItem(MalumItems.VOID_SALTS.get(), 1)
				.addExtraItem(Items.GUNPOWDER, 1)
				.addExtraItem(Items.DRAGON_BREATH, 1)
				.save(output);
		
		new SpiritInfusionRecipeBuilder
				(
						Items.HONEY_BOTTLE,
						1,
						DreadfulItems.SHIFTERS_BANE_ARROW.asItem(),
						16
				)
				.addSpirit(MalumSpiritTypes.AQUEOUS_SPIRIT, 5)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 2)
				.addSpirit(MalumSpiritTypes.INFERNAL_SPIRIT, 2)
				.addExtraItem(Items.ARROW, 16)
				.addExtraItem(MalumItems.AURIC_EMBERS.get(), 1)
				.addExtraItem(MalumItems.VOID_SALTS.get(), 1)
				.addExtraItem(Items.GUNPOWDER, 1)
				.addExtraItem(Items.DRAGON_BREATH, 1)
				.save(output);
		
		this.geasa(output, registryAccess);
	}
	
	private void geasa(
			RecipeOutput output,
			HolderLookup.Provider registryAccess
	)
	{
		var bloodTiers = registryAccess.lookupOrThrow(BloodTier.KEY);
		var mortalBlood = bloodTiers.getOrThrow(BuiltinBloodTiers.getKey(BuiltinBloodTiers.MORTAL));
		var innocentBlood = bloodTiers.getOrThrow(BuiltinBloodTiers.getKey(BuiltinBloodTiers.INNOCENT));
		var legendaryBlood = bloodTiers.getOrThrow(BuiltinBloodTiers.getKey(BuiltinBloodTiers.LEGENDARY));
		
		new SoulBindingRecipeBuilder
				(
						MalumItems.SOUL_STAINED_STEEL_PLATING.get(),
						4,
						DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER
				)
				.addSpirit(MalumSpiritTypes.SACRED_SPIRIT, 32)
				.addSpirit(MalumSpiritTypes.EARTHEN_SPIRIT, 32)
				.addSpirit(MalumSpiritTypes.INFERNAL_SPIRIT, 32)
				.addExtraItem(MalumItems.HALLOWED_GOLD_INGOT.get(), 16)
				.addExtraItem(MalumItems.CTHONIC_GOLD.get(), 8)
				.save(output);
		
		new SoulBindingRecipeBuilder
				(
						MalumItems.IMITATION_FLESH.get(),
						16,
						DreadfulGeasa.SANGUINE_CURSE
				)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 32)
				.addSpirit(MalumSpiritTypes.ARCANE_SPIRIT, 32)
				.addExtraItem(MalumItems.IMITATION_HEART.get(), 8)
				.addExtraItem(MalumItems.NULL_SLATE.get(), 8)
				.addExtraItem(new SizedIngredient(DataComponentIngredient.of(false, DreadfulComponents.BLOOD_TIER, mortalBlood, DreadfulItems.BLOOD_BOTTLE), 16))
				.save(output);
		
		new SoulBindingRecipeBuilder
				(
						DreadfulItems.CURSED_RESONANCE.asItem(),
						1,
						DreadfulGeasa.UMBRAL_CURSE
				)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 64)
				.addSpirit(MalumSpiritTypes.ARCANE_SPIRIT, 64)
				.addSpirit(MalumSpiritTypes.ELDRITCH_SPIRIT, 64)
				.addExtraItem(MalumItems.IMITATION_FLESH.get(), 64)
				.addExtraItem(MalumItems.IMITATION_HEART.get(), 32)
				.addExtraItem(new SizedIngredient(DataComponentIngredient.of(false, DreadfulComponents.BLOOD_TIER, innocentBlood, DreadfulItems.BLOOD_BOTTLE), 32))
				.addExtraItem(new SizedIngredient(DataComponentIngredient.of(false, DreadfulComponents.BLOOD_TIER, legendaryBlood, DreadfulItems.BLOOD_BOTTLE), 16))
				.save(output);
		
		new SoulBindingRecipeBuilder
				(
						MalumItems.GRIM_TALC.get(),
						8,
						DreadfulGeasa.LUNAR_CURSE
				)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 32)
				.addSpirit(MalumSpiritTypes.AERIAL_SPIRIT, 32)
				.addExtraItem(MalumItems.ASTRAL_WEAVE.get(), 8)
				.addExtraItem(MalumItems.NULL_SLATE.get(), 8)
				.addExtraItem(MalumItems.CONCENTRATED_GLUTTONY.get(), 16)
				.addExtraItem(Items.GHAST_TEAR, 8)
				.save(output);
		
		new SoulBindingRecipeBuilder
				(
						DreadfulItems.CURSED_RESONANCE.asItem(),
						1,
						DreadfulGeasa.LYCAN_CURSE
				)
				.addSpirit(MalumSpiritTypes.WICKED_SPIRIT, 64)
				.addSpirit(MalumSpiritTypes.AERIAL_SPIRIT, 64)
				.addSpirit(MalumSpiritTypes.ELDRITCH_SPIRIT, 64)
				.addExtraItem(MalumItems.GRIM_TALC.get(), 32)
				.addExtraItem(MalumItems.WIND_NUCLEUS.get(), 16)
				.addExtraItem(MalumItems.CONCENTRATED_GLUTTONY.get(), 32)
				.addExtraItem(Items.GHAST_TEAR, 16)
				.save(output);
	}
}
