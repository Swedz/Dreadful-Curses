package net.swedz.dreadful_curses.proxy;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.tesseract.neoforge.proxy.Proxy;
import net.swedz.tesseract.neoforge.proxy.ProxyEntrypoint;

@ProxyEntrypoint
public class DreadfulProxy implements Proxy
{
	public void openEncyclopediaOfCurses()
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
	
	public void startUseHuntersLanternSound(LivingEntity entity)
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
	
	public void playEntityBoundSound(
			SoundEvent sound,
			SoundSource source,
			float volume,
			float pitch,
			Entity entity
	)
	{
		throw new UnsupportedOperationException("Must not be called on the server");
	}
}
