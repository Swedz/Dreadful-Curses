package net.swedz.dreadful_curses;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import team.lodestar.lodestone.systems.particle.world.type.LodestoneWorldParticleType;

public final class DreadfulParticles
{
	private static final DeferredRegister<ParticleType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, DreadfulCurses.ID);
	
	public static final DeferredHolder<ParticleType<?>, LodestoneWorldParticleType> BAT  = REGISTRY.register("bat", LodestoneWorldParticleType::new);
	public static final DeferredHolder<ParticleType<?>, LodestoneWorldParticleType> POOF = REGISTRY.register("poof", LodestoneWorldParticleType::new);
	
	public static void init(IEventBus bus)
	{
		REGISTRY.register(bus);
	}
	
	public static void initClient(IEventBus bus)
	{
		bus.addListener((RegisterParticleProvidersEvent event) ->
		{
			for(var entry : REGISTRY.getEntries())
			{
				event.registerSpriteSet((LodestoneWorldParticleType) entry.get(), LodestoneWorldParticleType.Factory::new);
			}
		});
	}
}
