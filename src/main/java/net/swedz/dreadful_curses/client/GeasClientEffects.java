package net.swedz.dreadful_curses.client;

import com.sammy.malum.visual_effects.SpiritLightSpecs;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.swedz.dreadful_curses.DreadfulParticles;
import net.swedz.dreadful_curses.DreadfulSounds;
import net.swedz.dreadful_curses.proxy.DreadfulProxy;
import net.swedz.tesseract.neoforge.proxy.Proxies;
import team.lodestar.lodestone.helpers.RandomHelper;
import team.lodestar.lodestone.registry.common.particle.LodestoneParticleTypes;
import team.lodestar.lodestone.systems.particle.ParticleEffectSpawner;
import team.lodestar.lodestone.systems.particle.SimpleParticleOptions;
import team.lodestar.lodestone.systems.particle.builder.WorldParticleBuilder;
import team.lodestar.lodestone.systems.particle.data.GenericParticleData;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleData;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneWorldParticleRenderType;
import team.lodestar.lodestone.systems.particle.world.LodestoneWorldParticle;
import team.lodestar.lodestone.systems.particle.world.options.WorldParticleOptions;

import java.awt.Color;
import java.util.function.Consumer;

public final class GeasClientEffects
{
	private static void poofParticles(
			LivingEntity entity,
			ParticleType<?> type,
			float scaleMin,
			float scaleMax,
			Color startColor,
			Color endColor
	)
	{
		var level = entity.level();
		var random = level.random;
		
		var entityVelocity = new Vec3(
				entity.getX() - entity.xo,
				entity.getY() - entity.yo,
				entity.getZ() - entity.zo
		);
		var color = ColorParticleData.create(startColor, endColor).build();
		float friction = 0.95f;
		Consumer<LodestoneWorldParticle> tickParticle = (particle) -> particle.pickSprite((particle.getAge() / 2) % 2);
		for(int i = 0; i < 160; i++)
		{
			var motion = new Vec3
					(
							random.nextGaussian(),
							random.nextGaussian(),
							random.nextGaussian()
					)
					.normalize()
					.scale(RandomHelper.randomBetween(random, scaleMin, scaleMax))
					.add(entityVelocity.scale(0.75));
			int lifetime = RandomHelper.randomBetween(random, 10, 20);
			var scale = GenericParticleData.create(0.025f, RandomHelper.randomBetween(random, 0.2f, 0.3f), 0).build();
			var particle = new ParticleEffectSpawner(
					level,
					entity.getBoundingBox().getCenter(),
					WorldParticleBuilder.create(new WorldParticleOptions(type))
							.setColorData(color)
							.setScaleData(scale)
							.multiplyFriction(friction)
							.setLifetime(lifetime)
							.enableNoClip(),
					SpiritLightSpecs.spiritBloom(
									level,
									WorldParticleBuilder.create(new WorldParticleOptions(LodestoneParticleTypes.WISP_PARTICLE))
											.setColorData(color)
											.setScaleData(scale),
									lifetime
							)
							.setFriction(friction)
			);
			float multiplyLifetime = ((float) random.nextGaussian() * 0.5f) + 0.75f;
			particle.getBuilder()
					.setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
					.setSpritePicker(SimpleParticleOptions.ParticleSpritePicker.RANDOM_SPRITE)
					.multiplyLifetime(multiplyLifetime)
					.setMotion(motion)
					.setTransparencyData(GenericParticleData.create(1))
					.modifyScaleData((data) -> data.multiplyValue(RandomHelper.randomBetween(random, 1f, 2f)))
					.addTickActor(tickParticle);
			particle.getBloomBuilder()
					.setRenderType(LodestoneWorldParticleRenderType.LUMITRANSPARENT)
					.multiplyLifetime(multiplyLifetime)
					.setMotion(motion)
					.setTransparencyData(GenericParticleData.create(1))
					.modifyScaleData((data) -> data.multiplyValue(RandomHelper.randomBetween(random, 0.5f, 1f)));
			particle.spawnParticles();
		}
	}
	
	public static void transformationBat(
			LivingEntity entity,
			boolean state
	)
	{
		var level = entity.level();
		var random = level.random;
		
		level.playSound(entity, entity.blockPosition(), DreadfulSounds.CURSED_TRANSFORMATION.get(), SoundSource.PLAYERS, 1, 1);
		
		for(int index = 0; index < 10; index++)
		{
			level.playSound(entity, entity.blockPosition(), SoundEvents.BAT_AMBIENT, SoundSource.PLAYERS, random.nextFloat() * 0.5f, random.nextFloat() + 0.25f);
		}
		
		poofParticles(
				entity,
				DreadfulParticles.BAT.get(),
				0.25f,
				0.3f,
				new Color(25, 25, 25),
				new Color(0, 0, 0)
		);
	}
	
	public static void transformationWolf(
			LivingEntity entity,
			boolean state
	)
	{
		var level = entity.level();
		var random = level.random;
		
		level.playSound(entity, entity.blockPosition(), DreadfulSounds.CURSED_TRANSFORMATION.get(), SoundSource.PLAYERS, 1, 1);
		
		if(state)
		{
			Proxies.get(DreadfulProxy.class).playEntityBoundSound(
					SoundEvents.WOLF_GROWL,
					SoundSource.PLAYERS,
					random.nextFloat() * 0.5f,
					random.nextFloat() + 0.25f,
					entity
			);
		}
		
		poofParticles(
				entity,
				DreadfulParticles.POOF.get(),
				0.25f,
				0.3f,
				new Color(65, 65, 65),
				new Color(12, 12, 12)
		);
	}
}
