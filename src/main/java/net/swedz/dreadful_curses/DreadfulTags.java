package net.swedz.dreadful_curses;

import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.magic.MalumGeasEffectTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.swedz.dreadful_curses.component.blood.BloodTier;

public final class DreadfulTags
{
	public interface Items
	{
		TagKey<Item> VAMPIRE_FOODS    = create("vampire_foods");
		TagKey<Item> WEREWOLF_FOODS   = create("werewolf_foods");
		TagKey<Item> CURSED           = create("cursed");
		TagKey<Item> MALIGNANT_WEAPON = create("malignant_weapon");
		
		private static TagKey<Item> create(String path)
		{
			return TagKey.create(Registries.ITEM, DreadfulCurses.id(path));
		}
	}
	
	public interface EntityTypes
	{
		TagKey<EntityType<?>> BLOODLESS = create("bloodless");
		
		TagKey<EntityType<?>> MORTAL_BLOODED    = create("mortal_blooded");
		TagKey<EntityType<?>> LEGENDARY_BLOODED = create("legendary_blooded");
		
		TagKey<EntityType<?>> LIVING     = create("living");
		TagKey<EntityType<?>> NOT_LIVING = create("not_living");
		
		TagKey<EntityType<?>> IS_PACK_MEMBER = create("is_pack_member");
		
		private static TagKey<EntityType<?>> create(String path)
		{
			return TagKey.create(Registries.ENTITY_TYPE, DreadfulCurses.id(path));
		}
	}
	
	public interface MobEffects
	{
		TagKey<MobEffect> BYPASSES_NEGATIVE_EFFECT_DURATION_ATTRIBUTE = create("bypasses_negative_effect_duration_attribute");
		TagKey<MobEffect> WEREWOLF_IMMUNE_FROM_EATING                 = create("werewolf_immune_from_eating");
		
		private static TagKey<MobEffect> create(String path)
		{
			return TagKey.create(Registries.MOB_EFFECT, DreadfulCurses.id(path));
		}
	}
	
	public interface DamageTypes
	{
		TagKey<DamageType> TRIGGERS_PACK_TACTICS = create("triggers_pack_tactics");
		
		private static TagKey<DamageType> create(String path)
		{
			return TagKey.create(Registries.DAMAGE_TYPE, DreadfulCurses.id(path));
		}
	}
	
	public interface BloodTiers
	{
		TagKey<BloodTier> FALLBACK = create("fallback");
		
		private static TagKey<BloodTier> create(String path)
		{
			return TagKey.create(BloodTier.KEY, DreadfulCurses.id(path));
		}
	}
	
	public interface Geasa
	{
		TagKey<GeasEffectType> IS_CURSE                 = create("is_curse");
		TagKey<GeasEffectType> INCOMPATIBLE_WITH_CURSES = create("incompatible_with_curses");
		
		private static TagKey<GeasEffectType> create(String path)
		{
			return TagKey.create(MalumGeasEffectTypes.GEAS_TYPES_KEY, DreadfulCurses.id(path));
		}
	}
}
