package net.swedz.dreadful_curses;

import com.google.common.collect.Sets;
import com.mojang.blaze3d.platform.InputConstants;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import net.minecraft.Util;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.common.util.Lazy;
import net.swedz.dreadful_curses.client.EyesOfTheNightHandler;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.DarkVisionGeas;
import net.swedz.dreadful_curses.geas.TransformationGeas;
import net.swedz.dreadful_curses.geas.lycanthropy.LycanCurseGeas;
import net.swedz.dreadful_curses.network.packet.SetTransformationStatePacket;
import org.lwjgl.glfw.GLFW;

import java.util.Collections;
import java.util.Set;
import java.util.function.Function;

public final class DreadfulKeybinds
{
	public static final class Registry
	{
		private static final Set<Keybind> MAPPINGS = Sets.newHashSet();
		
		private static void init(RegisterKeyMappingsEvent event)
		{
			MAPPINGS.forEach((m) -> event.register(m.holder().get()));
		}
		
		private static void include(Keybind mapping)
		{
			MAPPINGS.add(mapping);
		}
		
		public static Set<Keybind> getMappings()
		{
			return Collections.unmodifiableSet(MAPPINGS);
		}
	}
	
	public static void init(IEventBus bus)
	{
		bus.addListener(RegisterKeyMappingsEvent.class, Registry::init);
	}
	
	public static final String CATEGORY = Util.makeDescriptionId("key.categories", DreadfulCurses.id(DreadfulCurses.ID));
	
	public static final Keybind TOGGLE_EYES_OF_THE_NIGHT = create(
			"toggle_eyes_of_the_night",
			"Toggle Eyes of the Night",
			(id) -> new KeyMapping(
					id,
					KeyConflictContext.IN_GAME,
					InputConstants.Type.KEYSYM,
					GLFW.GLFW_KEY_UNKNOWN,
					CATEGORY
			),
			DreadfulKeybinds::toggleEyesOfTheNight
	);
	
	private static void toggleEyesOfTheNight()
	{
		var player = Minecraft.getInstance().player;
		if(CursedGeasHelper.hasGeasOf(player, DarkVisionGeas.class))
		{
			EyesOfTheNightHandler.toggle();
		}
	}
	
	public static final Keybind TOGGLE_TRANSFORMATION = create(
			"toggle_transformation",
			"Toggle Transformation",
			(id) -> new KeyMapping(
					id,
					KeyConflictContext.IN_GAME,
					InputConstants.Type.KEYSYM,
					GLFW.GLFW_KEY_UNKNOWN,
					CATEGORY
			),
			DreadfulKeybinds::toggleTransformation
	);
	
	private static void toggleTransformation()
	{
		var player = Minecraft.getInstance().player;
		var geas = CursedGeasHelper.getGeasOf(player, TransformationGeas.class);
		if(geas != null)
		{
			var state = !player.hasData(DreadfulAttachments.TRANSFORMATION);
			if(TransformationGeas.tryTransformation(geas, player, state))
			{
				new SetTransformationStatePacket(state).sendToServer();
			}
		}
	}
	
	public static final Keybind LYCAN_LUNGE = create(
			"lycan_lunge",
			"Lycan Lunge",
			(id) -> new KeyMapping(
					id,
					KeyConflictContext.IN_GAME,
					InputConstants.Type.KEYSYM,
					GLFW.GLFW_KEY_UNKNOWN,
					CATEGORY
			),
			DreadfulKeybinds::lycanLunge
	);
	
	private static void lycanLunge()
	{
		var player = Minecraft.getInstance().player;
		if(player.hasData(DreadfulAttachments.TRANSFORMATION) &&
		   !player.hasData(DreadfulAttachments.LYCAN_LUNGE) &&
		   GeasEffectHandler.hasGeasEffect(player, DreadfulGeasa.LYCAN_CURSE) &&
		   LycanCurseGeas.canLunge(player))
		{
			LycanCurseGeas.lunge(player);
		}
	}
	
	private static Keybind create(
			String name,
			String englishName,
			Function<String, KeyMapping> creator,
			Runnable action
	)
	{
		var id = DreadfulCurses.id(name);
		var descriptionId = Util.makeDescriptionId("key", id);
		var keybind = new Keybind(id, descriptionId, englishName, Lazy.of(() -> creator.apply(descriptionId)), action);
		Registry.include(keybind);
		return keybind;
	}
	
	public record Keybind(
			ResourceLocation id,
			String descriptionId,
			String englishName,
			Lazy<KeyMapping> holder,
			Runnable action
	)
	{
	}
}
