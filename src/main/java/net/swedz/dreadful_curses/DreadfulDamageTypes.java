package net.swedz.dreadful_curses;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;

public final class DreadfulDamageTypes
{
	public static final ResourceKey<DamageType> LYCAN_CLAWS = create("lycan_claws");
	
	private static Holder<DamageType> lycanClaws(RegistryAccess registry)
	{
		return registry.lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(LYCAN_CLAWS);
	}
	
	public static DamageSource lycanClaws(LivingEntity attacker)
	{
		return new DamageSource(
				lycanClaws(attacker.level().registryAccess()),
				attacker,
				attacker,
				attacker.position()
		);
	}
	
	private static ResourceKey<DamageType> create(String name)
	{
		return ResourceKey.create(Registries.DAMAGE_TYPE, DreadfulCurses.id(name));
	}
}
