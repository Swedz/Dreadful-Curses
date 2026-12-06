package net.swedz.dreadful_curses.geas.vampirism;

import com.google.common.collect.Multimap;
import com.sammy.malum.core.handlers.GeasEffectHandler;
import com.sammy.malum.core.systems.geas.GeasEffectType;
import com.sammy.malum.registry.common.item.MalumItems;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.swedz.dreadful_curses.DreadfulAttachments;
import net.swedz.dreadful_curses.DreadfulAttributes;
import net.swedz.dreadful_curses.DreadfulGeasa;
import net.swedz.dreadful_curses.DreadfulTags;
import net.swedz.dreadful_curses.geas.CustomColoredGeas;
import net.swedz.dreadful_curses.geas.DarkVisionGeas;
import net.swedz.dreadful_curses.geas.ExtendedGeasEffect;
import net.swedz.dreadful_curses.geas.HungeringDesireGeas;
import net.swedz.dreadful_curses.mixin.malum.accessor.TotemicRuneCurioItemAccessor;
import top.theillusivec4.curios.api.CuriosApi;

public abstract class VampirismGeas extends ExtendedGeasEffect implements DarkVisionGeas, HungeringDesireGeas, CustomColoredGeas
{
	public static boolean isVampire(LivingEntity entity)
	{
		return entity != null &&
			   (GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.SANGUINE_CURSE) ||
				GeasEffectHandler.hasGeasEffect(entity, DreadfulGeasa.UMBRAL_CURSE));
	}
	
	public VampirismGeas(GeasEffectType type)
	{
		super(type);
	}
	
	@Override
	public Multimap<Holder<Attribute>, AttributeModifier> createAttributeModifiers(
			LivingEntity entity,
			Multimap<Holder<Attribute>, AttributeModifier> modifiers
	)
	{
		this.addAttributeModifier(modifiers, DreadfulAttributes.LIFE_STEAL, this.getLifeStealScale(), AttributeModifier.Operation.ADD_VALUE);
		this.addAttributeModifier(modifiers, DreadfulAttributes.LIFE_FEED, this.getLifeFeedScale(), AttributeModifier.Operation.ADD_VALUE);
		return modifiers;
	}
	
	@SuppressWarnings("deprecation")
	private boolean isInSun(LivingEntity entity)
	{
		var level = entity.level();
		if(level.isDay())
		{
			float lightLevel = entity.getLightLevelDependentMagicValue();
			var pos = entity.blockPosition();
			boolean isWet = entity.isInWaterRainOrBubble() ||
							entity.isInPowderSnow ||
							entity.wasInPowderSnow;
			return lightLevel > 0.5 &&
				   entity.getRandom().nextFloat() * 30 < (lightLevel - 0.4) * 2 &&
				   !isWet &&
				   level.canSeeSky(pos);
		}
		return false;
	}
	
	private void burn(LivingEntity entity)
	{
		if(this.burnsInSunlight(entity) &&
		   this.isInSun(entity))
		{
			entity.igniteForSeconds(8);
			
			// Immediately trigger Rune of Fiery Embrace so there's no fire ticks
			var curios = CuriosApi.getCuriosInventory(entity);
			if(curios.isPresent())
			{
				var curiosInventory = curios.get();
				var totemCurioFound = curiosInventory.findFirstCurio(MalumItems.RUNE_OF_FIERY_EMBRACE.get());
				if(totemCurioFound.isPresent())
				{
					var item = (TotemicRuneCurioItemAccessor) totemCurioFound.get().stack().getItem();
					item.getEffect().value().applyRuneEffect((ServerLevel) entity.level(), entity);
					entity.extinguishFire();
				}
			}
		}
	}
	
	@Override
	public void update(
			EntityTickEvent.Pre event,
			LivingEntity entity
	)
	{
		if(entity.level().isClientSide())
		{
			return;
		}
		this.burn(entity);
	}
	
	@Override
	public boolean canFoodSatiate(
			LivingEntity entity,
			ItemStack stack
	)
	{
		return stack.is(DreadfulTags.Items.VAMPIRE_FOODS);
	}
	
	@Override
	public void afterRemove(LivingEntity entity)
	{
		entity.removeData(DreadfulAttachments.EYES_OF_THE_NIGHT);
	}
	
	protected abstract float getLifeStealScale();
	
	protected abstract float getLifeFeedScale();
	
	protected abstract boolean burnsInSunlight(LivingEntity entity);
}
