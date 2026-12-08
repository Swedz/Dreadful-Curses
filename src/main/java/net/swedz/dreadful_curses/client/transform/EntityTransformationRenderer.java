package net.swedz.dreadful_curses.client.transform;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.geas.CursedGeasHelper;
import net.swedz.dreadful_curses.geas.TransformationGeas;

@EventBusSubscriber(modid = DreadfulCurses.ID, value = Dist.CLIENT)
public final class EntityTransformationRenderer
{
	private static final BiMap<Player, Entity> FAKE_ENTITIES = HashBiMap.create();
	
	private static final ResourceLocation FAKE_ENTITY_SCALE = DreadfulCurses.id("fake_entity_scale");
	
	public static boolean isFake(Entity entity)
	{
		return FAKE_ENTITIES.containsValue(entity);
	}
	
	@SubscribeEvent
	private static void onUnload(LevelEvent.Unload event)
	{
		FAKE_ENTITIES.clear();
	}
	
	@SubscribeEvent
	private static void onRemoveEntity(EntityLeaveLevelEvent event)
	{
		if(event.getEntity() instanceof Player player)
		{
			FAKE_ENTITIES.remove(player);
		}
	}
	
	@SubscribeEvent
	private static void onPrePlayerRender(RenderPlayerEvent.Pre event)
	{
		var minecraft = Minecraft.getInstance();
		var player = minecraft.player;
		
		if(!player.hasData(DreadfulAttachments.TRANSFORMATION))
		{
			FAKE_ENTITIES.remove(player);
			return;
		}
		var transformationGeas = CursedGeasHelper.getGeasOf(player, TransformationGeas.class);
		if(transformationGeas == null)
		{
			FAKE_ENTITIES.remove(player);
			return;
		}
		var transformationEntityType = transformationGeas.getTransformationEntityType();
		
		event.setCanceled(true);
		
		var entity = FAKE_ENTITIES.get(player);
		if(entity == null || entity.getType() != transformationEntityType)
		{
			entity = transformationEntityType.create(minecraft.level);
			FAKE_ENTITIES.put(player, entity);
		}
		
		if(entity instanceof LivingEntity livingEntity)
		{
			for(var slot : EquipmentSlot.values())
			{
				livingEntity.setItemSlot(slot, player.getItemBySlot(slot));
			}
		}
		entity.xOld = player.xOld;
		entity.yOld = player.yOld;
		entity.zOld = player.zOld;
		entity.setPosRaw(player.getX(), player.getY(), player.getZ());
		entity.tickCount = player.tickCount;
		entity.setRemainingFireTicks(player.getRemainingFireTicks());
		if(entity instanceof LivingEntity livingEntity)
		{
			livingEntity.yBodyRotO = player.yHeadRotO;
			livingEntity.yBodyRot = player.yHeadRot;
			livingEntity.yHeadRotO = player.yHeadRotO;
			livingEntity.yHeadRot = player.yHeadRot;
			livingEntity.xRotO = player.xRotO;
			livingEntity.setXRot(player.getXRot());
			livingEntity.deathTime = player.deathTime;
			livingEntity.hurtTime = player.hurtTime;
			livingEntity.walkAnimation.speedOld = player.walkAnimation.speedOld;
			livingEntity.walkAnimation.speed = player.walkAnimation.speed;
			livingEntity.walkAnimation.position = player.walkAnimation.position;
		}
		if(entity instanceof Mob mob)
		{
			mob.setLeftHanded(player.getMainArm() == HumanoidArm.LEFT);
		}
		if(entity instanceof Bat bat)
		{
			if(player.onGround())
			{
				bat.flyAnimationState.stop();
				bat.restAnimationState.startIfStopped(entity.tickCount);
			}
			else
			{
				bat.flyAnimationState.startIfStopped(entity.tickCount);
				bat.restAnimationState.stop();
			}
		}
		
		transformationGeas.applyTransformationEntityProperties(player, entity);
		
		var pose = event.getPoseStack();
		pose.pushPose();
		var playerBB = EntityType.PLAYER.getDimensions();
		var entityBB = entity.getType().getDimensions();
		float scale = playerBB.height() / entityBB.height() * player.getScale();
		pose.scale(scale, scale, scale);
		if(entity instanceof Bat bat)
		{
			if(player.onGround())
			{
				pose.translate(0, entity.getBbHeight(), 0);
				pose.mulPose(Axis.XP.rotationDegrees(180));
				bat.yBodyRotO = -bat.yBodyRotO;
				bat.yBodyRot = -bat.yBodyRot;
				bat.yHeadRotO = -bat.yHeadRotO;
				bat.yHeadRot = -bat.yHeadRot;
			}
		}
		minecraft.getEntityRenderDispatcher().setRenderShadow(false);
		minecraft.getEntityRenderDispatcher().render(
				entity,
				0,
				0,
				0,
				0,
				event.getPartialTick(),
				pose,
				event.getMultiBufferSource(),
				event.getPackedLight()
		);
		minecraft.getEntityRenderDispatcher().setRenderShadow(true);
		pose.popPose();
	}
	
	@SubscribeEvent
	private static void onRenderNameTag(RenderNameTagEvent event)
	{
		if(event.getEntity() instanceof Bat entity &&
		   isFake(entity))
		{
			var clientPlayer = Minecraft.getInstance().player;
			var transformedPlayer = FAKE_ENTITIES.inverse().get(entity);
			if(transformedPlayer != clientPlayer)
			{
				event.setCanRender(TriState.TRUE);
				event.setContent(transformedPlayer.getName());
			}
		}
	}
}
