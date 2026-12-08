package net.swedz.dreadful_curses.text.effect;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.EntityType;
import net.swedz.dreadful_curses.DreadfulCurses;
import net.swedz.dreadful_curses.DreadfulKeybinds;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.PlaceholderKey;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DreadfulPositiveEffectText
{
	@LangKey(
			value = "malum.effect.positive",
			datagen = false
	)
	@WithStyle("geas_effect.positive")
	MutableComponent line(Component text);
	
	@TextSubSection(skipPath = true)
	Inner inner();
	
	interface Inner
	{
		@LangKey(text = "Fighting monsters grants Bolstering Might")
		MutableComponent fightingMonstersGrantsBolsteringMight();
		
		@LangKey(text = "Monsters struggle to track you")
		MutableComponent monstersStruggleToTrackYou();
		
		@PlaceholderKey("dark_vision_keybind")
		default MutableComponent darkVisionKeybind()
		{
			var id = DreadfulKeybinds.TOGGLE_EYES_OF_THE_NIGHT.id();
			return DreadfulCurses.text().boxedKeybind(id.toLanguageKey());
		}
		
		@LangKey(text = "Your eyes see colorlessly in the dark <dark_vision_keybind>")
		MutableComponent darkVision();
		
		@LangKey(text = "Your eyes see clearly in the dark <dark_vision_keybind>")
		MutableComponent darkVisionImproved();
		
		@PlaceholderKey("transformation_keybind")
		default MutableComponent transformationKeybind()
		{
			var id = DreadfulKeybinds.TOGGLE_TRANSFORMATION.id();
			return DreadfulCurses.text().boxedKeybind(id.toLanguageKey());
		}
		
		@LangKey(text = "You can transform into a %s <transformation_keybind>")
		MutableComponent canTransform(EntityType<?> entityType);
		
		@LangKey(text = "Protected from sunlight")
		MutableComponent protectedFromSunlight();
		
		@LangKey(text = "Sprinting, swimming, and jumping does not exhaust you")
		MutableComponent noMovementExhaustion();
		
		@LangKey(text = "Moonlight boosts your vitality")
		MutableComponent moonlightVitality();
		
		@LangKey(text = "Nearby pack members grant Bolstering Might")
		MutableComponent packTactics();
		
		@LangKey(text = "Your claws deal extra damage and yield spirit collection")
		MutableComponent clawAttacks();
		
		@LangKey(text = "You can lunge forward executing low health creatures <lycan_lunge_keybind>")
		MutableComponent lycanLunge();
		
		@PlaceholderKey("lycan_lunge_keybind")
		default MutableComponent lycanLungeKeybind()
		{
			var id = DreadfulKeybinds.LYCAN_LUNGE.id();
			return DreadfulCurses.text().boxedKeybind(id.toLanguageKey());
		}
	}
	
	default MutableComponent fightingMonstersGrantsBolsteringMight()
	{
		return this.line(this.inner().fightingMonstersGrantsBolsteringMight());
	}
	
	default MutableComponent monstersStruggleToTrackYou()
	{
		return this.line(this.inner().monstersStruggleToTrackYou());
	}
	
	default MutableComponent darkVision()
	{
		return this.line(this.inner().darkVision());
	}
	
	default MutableComponent darkVisionImproved()
	{
		return this.line(this.inner().darkVisionImproved());
	}
	
	default MutableComponent canTransform(EntityType<?> entityType)
	{
		return this.line(this.inner().canTransform(entityType));
	}
	
	default MutableComponent protectedFromSunlight()
	{
		return this.line(this.inner().protectedFromSunlight());
	}
	
	default MutableComponent noMovementExhaustion()
	{
		return this.line(this.inner().noMovementExhaustion());
	}
	
	default MutableComponent moonlightVitality()
	{
		return this.line(this.inner().moonlightVitality());
	}
	
	default MutableComponent packTactics()
	{
		return this.line(this.inner().packTactics());
	}
	
	default MutableComponent clawAttacks()
	{
		return this.line(this.inner().clawAttacks());
	}
	
	default MutableComponent lycanLunge()
	{
		return this.line(this.inner().lycanLunge());
	}
}
