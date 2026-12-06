package net.swedz.dreadful_curses.proxy;

import com.sammy.malum.client.screen.codex.screens.progression.ProgressionScreenHolder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.EntityBoundSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.swedz.dreadful_curses.book.CurseProgressionScreen;
import net.swedz.dreadful_curses.client.sound.UsingHuntersLanternSoundInstance;
import net.swedz.tesseract.neoforge.proxy.ProxyEntrypoint;
import net.swedz.tesseract.neoforge.proxy.ProxyEnvironment;

@ProxyEntrypoint(environment = ProxyEnvironment.CLIENT)
public class DreadfulClientProxy extends DreadfulProxy
{
	@Override
	public void openEncyclopediaOfCurses()
	{
		var before = ProgressionScreenHolder.mostRecentScreen;
		CurseProgressionScreen.SCREEN.openCodexViaItem(true);
		ProgressionScreenHolder.mostRecentScreen = before;
	}
	
	@Override
	public void startUseHuntersLanternSound(LivingEntity entity)
	{
		var sound = new UsingHuntersLanternSoundInstance(entity);
		Minecraft.getInstance().getSoundManager().queueTickingSound(sound);
	}
	
	@Override
	public void playEntityBoundSound(
			SoundEvent sound,
			SoundSource source,
			float volume,
			float pitch,
			Entity entity
	)
	{
		long seed = entity.level().random.nextLong();
		var instance = new EntityBoundSoundInstance(sound, source, volume, pitch, entity, seed);
		Minecraft.getInstance().getSoundManager().queueTickingSound(instance);
	}
}
