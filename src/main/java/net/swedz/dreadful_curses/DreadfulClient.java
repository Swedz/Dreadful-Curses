package net.swedz.dreadful_curses;

import net.minecraft.client.renderer.entity.BatRenderer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.swedz.dreadful_curses.client.item.CustomRendererClientItemExtension;
import net.swedz.dreadful_curses.client.item.HuntsmansEyeClientItemExtension;
import net.swedz.dreadful_curses.client.model.entity.BatItemInHandLayer;
import net.swedz.dreadful_curses.client.model.entity.WolfItemInHandLayer;
import net.swedz.dreadful_curses.client.model.item.BloodTieredItemUnbakedModel;
import net.swedz.dreadful_curses.client.renderer.BloodTieredItemRenderer;
import net.swedz.dreadful_curses.client.tooltip.BloodContainerTooltipComponent;
import net.swedz.dreadful_curses.client.tooltip.BloodContainerTooltipData;

@Mod(value = DreadfulCurses.ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = DreadfulCurses.ID, value = Dist.CLIENT)
public final class DreadfulClient
{
	public DreadfulClient(IEventBus bus, ModContainer container)
	{
		DreadfulKeybinds.init(bus);
		DreadfulParticles.initClient(bus);
	}
	
	@SubscribeEvent
	private static void onTickPost(ClientTickEvent.Post event)
	{
		for(var keybind : DreadfulKeybinds.Registry.getMappings())
		{
			while(keybind.holder().get().consumeClick())
			{
				keybind.action().run();
			}
		}
	}
	
	@SubscribeEvent
	private static void registerGeometryLoaders(ModelEvent.RegisterGeometryLoaders event)
	{
		event.register(BloodTieredItemUnbakedModel.ID, BloodTieredItemUnbakedModel.LOADER);
	}
	
	@SubscribeEvent
	private static void registerClientExtensions(RegisterClientExtensionsEvent event)
	{
		event.registerItem(
				new CustomRendererClientItemExtension(BloodTieredItemRenderer::new),
				DreadfulItems.BLOOD_BOTTLE.asItem(),
				DreadfulItems.BLOODLUST.asItem()
		);
		
		event.registerItem(
				new HuntsmansEyeClientItemExtension(),
				DreadfulItems.MEDALLION_OF_THE_HUNTSMANS_THIRD_EYE.asItem()
		);
	}
	
	@SubscribeEvent
	private static void registerClientTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event)
	{
		event.register(BloodContainerTooltipData.class, BloodContainerTooltipComponent::new);
	}
	
	@SubscribeEvent
	private static void addEntityLayers(EntityRenderersEvent.AddLayers event)
	{
		if(event.getRenderer(EntityType.BAT) instanceof BatRenderer renderer)
		{
			renderer.addLayer(new BatItemInHandLayer<>(renderer, event.getContext().getItemInHandRenderer()));
		}
		if(event.getRenderer(EntityType.WOLF) instanceof WolfRenderer renderer)
		{
			renderer.addLayer(new WolfItemInHandLayer<>(renderer, event.getContext().getItemInHandRenderer()));
		}
	}
}
