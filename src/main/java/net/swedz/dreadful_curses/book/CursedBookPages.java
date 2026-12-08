package net.swedz.dreadful_curses.book;

import com.google.common.collect.Lists;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.swedz.dreadful_curses.DreadfulComponents;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulItems;
import net.swedz.dreadful_curses.codex.CodexEntryBuilder;
import net.swedz.dreadful_curses.component.blood.BloodTier;
import net.swedz.dreadful_curses.datagen.builtin.BuiltinBloodTiers;
import net.swedz.dreadful_curses.text.DreadfulStyles;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static com.sammy.malum.client.screen.codex.WidgetDesignType.*;
import static com.sammy.malum.client.screen.codex.WidgetDesignType.FillingType.*;
import static com.sammy.malum.client.screen.codex.WidgetDesignType.FrameType.*;

public final class CursedBookPages
{
	private static final List<Supplier<CodexEntryBuilder>> VALUES = Lists.newArrayList();
	
	public static final Supplier<CodexEntryBuilder> ORIGIN = include(CursedBookPages::origin);
	
	private static CodexEntryBuilder origin()
	{
		return new CodexEntryBuilder
				(
						"origin",
						DreadfulItems.ENCYCLOPEDIA_OF_CURSES,
						"Encyclopedia of Curses",
						"Dreadful curses upon thy soul",
						0,
						0,
						true
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_VAMPIRIC)
				.design(GRAND, WITHERED, DARK)
				
				.addPage()
				.headline(
						"Encyclopedia of Curses",
						"""
						Upon the revelation of geasa, the question has always lingered in the back of my mind: what \
						may take place if one deliberately imbues oneself with a curse? This book appears to have my \
						answers. These curses come with an overwhelming sense of dread that I can't quite shake off. \
						Perhaps I should exercise caution before bestowing one upon myself...\
						"""
				)
				.end()
				
				.addPage()
				.text(
						"""
						Curses weigh heavy on one's soul. As such, an individual may only have one active at any \
						given point in time. That being said, these curses do not seem to be so powerful that I \
						cannot forswear them like any other geas. Doing so will not be without penalties however, \
						temporary though they may be.\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> OATH_OF_THE_MONSTER_HUNTER = include(CursedBookPages::oathOfTheMonsterHunter);
	
	private static CodexEntryBuilder oathOfTheMonsterHunter()
	{
		return new CodexEntryBuilder
				(
						DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER,
						"Oath of the Monster Hunter",
						"To expunge all evil from the world",
						0,
						-2,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_GOOD)
				.design(GILDED, RUNEWOOD, PAPER)
				
				.addPage()
				.geas(
						DreadfulGeasa.OATH_OF_THE_MONSTER_HUNTER,
						"""
						Destroy all evil.
						- Fighting monsters grants Bolstering Might
						- Monsters struggle to track you
						- Negative effects are half as long\
						""",
						"""
						Practice what you preach.
						- Hurting innocents brings you Guilt
						- Cursed items are forbidden\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> MEDALLION_OF_THE_HUNTSMANS_THIRD_EYE = include(CursedBookPages::medallionOfTheHuntsmansThirdEye);
	
	private static CodexEntryBuilder medallionOfTheHuntsmansThirdEye()
	{
		return new CodexEntryBuilder
				(
						"medallion_of_the_huntsmans_third_eye",
						DreadfulItems.MEDALLION_OF_THE_HUNTSMANS_THIRD_EYE,
						"Medallion of the Huntsman's Third Eye",
						"Show thyself, creatures of the night",
						-1,
						-2,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_GOOD)
				.design(SMALL, RUNEWOOD, PAPER)
				
				.addPage()
				.headline(
						"Medallion of the Huntsman's Third Eye",
						"""
						Monsters have eluded me for too long. This medallion promises to remedy my struggle. Once \
						activated, it will reveal all nearby monsters for a brief moment. Cursed beings especially \
						become quite noticeable.
						
						This medallion resonates with those who have sworn the Oath of the Monster Hunter, granting a \
						significant increase to its area of effect.\
						"""
				)
				.end()
				
				.addPage()
				.recipeSpiritInfusion(DreadfulItems.MEDALLION_OF_THE_HUNTSMANS_THIRD_EYE)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> SHIFTERS_BANE = include(CursedBookPages::shiftersBane);
	
	private static CodexEntryBuilder shiftersBane()
	{
		var builder = new CodexEntryBuilder
				(
						"shifters_bane",
						DreadfulItems.SHIFTERS_BANE_BOTTLE,
						"Shifter's Bane",
						"I know what you are",
						1,
						-2,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_GOOD)
				.design(SMALL, RUNEWOOD, PAPER)
				
				.addPage()
				.headline(
						"Shifter's Bane",
						"""
						Those who are willing to cast aside their humanity and bestow a curse upon themselves are most \
						vile. Some are capable of transforming into more powerful or elusive forms. This elixer proves \
						capable of hindering such transformations.\
						"""
				)
				.end();
		
		for(var item : new ItemLike[]{
				DreadfulItems.SHIFTERS_BANE_BOTTLE,
				DreadfulItems.SHIFTERS_BANE_SPLASH_BOTTLE,
				DreadfulItems.SHIFTERS_BANE_LINGERING_BOTTLE,
				DreadfulItems.SHIFTERS_BANE_ARROW
		})
		{
			builder.addPage().recipeSpiritInfusion(item).end();
		}
		
		return builder;
	}
	
	public static final Supplier<CodexEntryBuilder> BLOODLUST = include(CursedBookPages::bloodlust);
	
	private static CodexEntryBuilder bloodlust()
	{
		var builder = new CodexEntryBuilder
				(
						"bloodlust",
						DreadfulItems.BLOODLUST,
						"Bloodlust",
						"Dipped in the blood of your victims",
						-1,
						2,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_VAMPIRIC)
				.design(SMALL, WITHERED, DARK)
				
				.addPage()
				.headline(
						"Bloodlust",
						"""
						It seems the tales of sanguimancers may have had a modicum of truth to them. This dagger \
						absorbs the blood of its victims, empowering the blade the more blood it contains within. The \
						quality of the blood definitely has an effect on its strength as well.\
						"""
				)
				.end()
				
				.addPage()
				.recipeSpiritInfusion(DreadfulItems.BLOODLUST)
				.end();
		
		for(var entry : bloodTiers())
		{
			var stack = new ItemStack(DreadfulItems.BLOOD_BOTTLE);
			if(entry.reference().isPresent())
			{
				stack.set(DreadfulComponents.BLOOD_TIER, entry.reference().get());
			}
			stack.getItem().verifyComponentsAfterLoad(stack);
			builder.addPage()
					.headlineRaw(
							entry.id().toLanguageKey(DreadfulCurses.ID + ".bloodlust.blood_tier"),
							stack,
							entry.id().toLanguageKey(DreadfulCurses.ID + ".bloodlust.blood_tier", "text")
					)
					.end();
		}
		
		return builder;
	}
	
	private record BloodTierEntry(
			ResourceLocation id,
			BloodTier tier,
			Optional<Holder.Reference<BloodTier>> reference
	)
	{
	}
	
	private static List<BloodTierEntry> bloodTiers()
	{
		Stream<BloodTierEntry> stream;
		if(DatagenModLoader.isRunningDataGen())
		{
			stream = BuiltinBloodTiers.values().values().stream()
					.map((tier) -> new BloodTierEntry(
							DreadfulCurses.id(BuiltinBloodTiers.lookupName(tier)),
							tier,
							Optional.empty()
					));
		}
		else
		{
			var level = Minecraft.getInstance().level;
			if(level == null)
			{
				return List.of();
			}
			stream = level.registryAccess().lookupOrThrow(BloodTier.KEY)
					.listElements()
					.map((reference) -> new BloodTierEntry(
							reference.getKey().location(),
							reference.value(),
							Optional.of(reference)
					));
		}
		return stream
				.sorted(Comparator.comparing((entry) -> entry.tier().damageAdditional()))
				.toList();
	}
	
	public static final Supplier<CodexEntryBuilder> SANGUINE_CURSE = include(CursedBookPages::sanguineCurse);
	
	private static CodexEntryBuilder sanguineCurse()
	{
		return new CodexEntryBuilder
				(
						DreadfulGeasa.SANGUINE_CURSE,
						"Sanguine Curse",
						"Reject thy humanity",
						0,
						2,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_VAMPIRIC)
				.design(DEFAULT, WITHERED, DARK)
				
				.addPage()
				.geas(
						DreadfulGeasa.SANGUINE_CURSE,
						"""
						Reject your humanity.
						-Dark Vision
						-Steal the life of your enemies, which heals and feeds you\
						""",
						"""
						The sun is a deadly laser.
						-Your dark vision lacks color
						-Natural sunlight burns
						-Only blood satiates you\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> UMBRAL_CURSE = include(CursedBookPages::umbralCurse);
	
	private static CodexEntryBuilder umbralCurse()
	{
		return new CodexEntryBuilder
				(
						DreadfulGeasa.UMBRAL_CURSE,
						"Umbral Curse",
						"Embrace the darkness",
						0,
						3,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_VAMPIRIC)
				.design(GILDED, WITHERED, DARK)
				
				.addPage()
				.geas(
						DreadfulGeasa.UMBRAL_CURSE,
						"""
						Evolve your vampirism to its pinnacle.
						-Improved Dark Vision
						-Improved life steal and life feed
						-Transform into a bat, granting flight and protection from the sun\
						""",
						"""
						Consequences of immortality.
						-You are undead
						-Your desire for blood grows ever stronger
						-While transformed, your power is greatly reduced\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> LUNAR_CURSE = include(CursedBookPages::lunarCurse);
	
	private static CodexEntryBuilder lunarCurse()
	{
		return new CodexEntryBuilder
				(
						DreadfulGeasa.LUNAR_CURSE,
						"Lunar Curse",
						"Answer the call of the moon",
						2,
						0,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_LUNAR)
				.design(DEFAULT, WITHERED, DARK)
				
				.addPage()
				.geas(
						DreadfulGeasa.LUNAR_CURSE,
						"""
						Thrill of the hunt.
						-Dark Vision
						-Movement does not exhaust you
						-Moonlight boosts vitality
						-Nearby pack grants Bolstering Might\
						""",
						"""
						The beast hungers.
						-Addiction to slaughter
						-Only raw meat satisfies your hunger\
						"""
				)
				.end();
	}
	
	public static final Supplier<CodexEntryBuilder> LYCAN_CURSE = include(CursedBookPages::lycanCurse);
	
	private static CodexEntryBuilder lycanCurse()
	{
		return new CodexEntryBuilder
				(
						DreadfulGeasa.LYCAN_CURSE,
						"Lycan Curse",
						"Unleash the beast within",
						3,
						0,
						false
				)
				.withTitleStyle(DreadfulStyles.BOOK_ENTRY_TITLE_LUNAR)
				.design(GILDED, WITHERED, DARK)
				
				.addPage()
				.geas(
						DreadfulGeasa.LYCAN_CURSE,
						"""
						Evolve your lycanthropy to its pinnacle.
						-Improved moonlight vitality
						-Transform into a large wolf, granting powerful claw attacks with spirit collection\
						""",
						"""
						Impaled by malice.
						-Malignant weapons always critically hit you
						-While transformed, weapons are significantly less effective\
						"""
				)
				.end();
	}
	
	private static Supplier<CodexEntryBuilder> include(Supplier<CodexEntryBuilder> entry)
	{
		VALUES.add(entry);
		return entry;
	}
	
	public static void loadDatagen()
	{
		values().forEach(CodexEntryBuilder::includeDatagen);
	}
	
	public static List<CodexEntryBuilder> values()
	{
		return VALUES.stream().map(Supplier::get).toList();
	}
}
