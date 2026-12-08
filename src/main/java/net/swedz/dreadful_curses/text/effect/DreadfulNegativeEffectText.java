package net.swedz.dreadful_curses.text.effect;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.swedz.tesseract.neoforge.lang.annotation.LangKey;
import net.swedz.tesseract.neoforge.lang.annotation.TextSubSection;
import net.swedz.tesseract.neoforge.lang.annotation.WithStyle;

public interface DreadfulNegativeEffectText
{
	@LangKey(
			value = "malum.effect.negative",
			datagen = false
	)
	@WithStyle("geas_effect.negative")
	MutableComponent line(Component text);
	
	@TextSubSection(skipPath = true)
	Inner inner();
	
	interface Inner
	{
		@LangKey(text = "Hurting innocents brings you Guilt")
		MutableComponent hurtingInnocentsBringsGuilt();
		
		@LangKey(text = "Using cursed items is forbidden")
		MutableComponent cursedItemsForbidden();
		
		@LangKey(text = "Natural sunlight burns your skin")
		MutableComponent burnInSunlight();
		
		@LangKey(text = "Only blood satiates your hunger")
		MutableComponent onlyBloodFood();
		
		@LangKey(text = "Your desire for blood grows ever stronger")
		MutableComponent hungerForBloodGrows();
		
		@LangKey(text = "You are undead")
		MutableComponent undead();
		
		@LangKey(text = "Addiction to slaughter")
		MutableComponent addictionToSlaughter();
		
		@LangKey(text = "Only raw meat satiates your hunger")
		MutableComponent onlyRawMeatFood();
		
		@LangKey(text = "Malignant weapons always critically hit you")
		MutableComponent malignantWeaponsCritYou();
		
		@LangKey(text = "Weapons are significantly less effective")
		MutableComponent weaponsLessEffective();
		
		@LangKey(text = "Lingers on your soul")
		MutableComponent lingersOnYourSoul();
	}
	
	default MutableComponent hurtingInnocentsBringsGuilt()
	{
		return this.line(this.inner().hurtingInnocentsBringsGuilt());
	}
	
	default MutableComponent cursedItemsForbidden()
	{
		return this.line(this.inner().cursedItemsForbidden());
	}
	
	default MutableComponent burnInSunlight()
	{
		return this.line(this.inner().burnInSunlight());
	}
	
	default MutableComponent onlyBloodFood()
	{
		return this.line(this.inner().onlyBloodFood());
	}
	
	default MutableComponent hungerForBloodGrows()
	{
		return this.line(this.inner().hungerForBloodGrows());
	}
	
	default MutableComponent undead()
	{
		return this.line(this.inner().undead());
	}
	
	default MutableComponent addictionToSlaughter()
	{
		return this.line(this.inner().addictionToSlaughter());
	}
	
	default MutableComponent onlyRawMeatFood()
	{
		return this.line(this.inner().onlyRawMeatFood());
	}
	
	default MutableComponent malignantWeaponsCritYou()
	{
		return this.line(this.inner().malignantWeaponsCritYou());
	}
	
	default MutableComponent weaponsLessEffective()
	{
		return this.line(this.inner().weaponsLessEffective());
	}
	
	default MutableComponent lingersOnYourSoul()
	{
		return this.line(this.inner().lingersOnYourSoul());
	}
}
