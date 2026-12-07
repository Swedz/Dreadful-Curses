package net.swedz.dreadful_curses.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import net.swedz.dreadful_curses.client.MalumlikeRenderHelper;
import team.lodestar.lodestone.handlers.screenparticle.ParticleEmitterHandler;
import team.lodestar.lodestone.systems.particle.screen.ScreenParticleHolder;

import java.awt.Color;

public final class CursedResonanceItem extends Item implements ParticleEmitterHandler.ItemParticleSupplier
{
	public CursedResonanceItem(Properties properties)
	{
		super(properties
				.rarity(Rarity.RARE));
	}
	
	@Override
	public void spawnEarlyParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			ItemStack stack,
			float x,
			float y
	)
	{
		MalumlikeRenderHelper.spawnVoidItemScreenParticles(
				target,
				level,
				1.25f,
				new Color(31, 19, 19),
				new Color(121, 31, 31),
				partialTick
		);
	}
}
