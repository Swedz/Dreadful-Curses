package net.swedz.dreadful_curses.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.sammy.malum.client.screen.codex.helper.CodexRenderHelper;
import com.sammy.malum.visual_effects.ScreenParticleEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import team.lodestar.lodestone.helpers.ColorHelper;
import team.lodestar.lodestone.helpers.RandomHelper;
import team.lodestar.lodestone.registry.client.LodestoneShaders;
import team.lodestar.lodestone.registry.common.particle.LodestoneScreenParticleTypes;
import team.lodestar.lodestone.systems.easing.Easing;
import team.lodestar.lodestone.systems.particle.builder.ScreenParticleBuilder;
import team.lodestar.lodestone.systems.particle.data.GenericParticleData;
import team.lodestar.lodestone.systems.particle.data.color.ColorParticleData;
import team.lodestar.lodestone.systems.particle.data.spin.SpinParticleData;
import team.lodestar.lodestone.systems.particle.render_types.LodestoneScreenParticleRenderType;
import team.lodestar.lodestone.systems.particle.screen.ScreenParticleHolder;
import team.lodestar.lodestone.systems.rendering.VFXBuilders;

import java.awt.Color;

import static net.minecraft.util.Mth.*;

/// Methods are edited copies of ones in Malum's {@link CodexRenderHelper} and {@link ScreenParticleEffects}.
public final class MalumlikeRenderHelper
{
	public static void renderGeasIcon(
			ResourceLocation location,
			PoseStack stack,
			Color primaryColor,
			Color secondaryColor,
			float x,
			float y
	)
	{
		renderGeasIcon(location, stack, primaryColor, secondaryColor, x, y, 0);
	}
	
	public static void renderGeasIcon(
			ResourceLocation texture,
			PoseStack stack,
			Color primaryColor,
			Color secondaryColor,
			float x,
			float y,
			int z
	)
	{
		var shaderInstance = LodestoneShaders.SCREEN_DISTORTED_TEXTURE.getShaderInstance();
		shaderInstance.safeGetUniform("YFrequency").set(10f);
		shaderInstance.safeGetUniform("XFrequency").set(12f);
		shaderInstance.safeGetUniform("Speed").set(2000f);
		shaderInstance.safeGetUniform("Intensity").set(50f);
		shaderInstance.safeGetUniform("UVCoordinates").set(new Vector4f(0f, 1f, 0f, 1f));
		var builder = VFXBuilders.createScreen()
				.setShader(shaderInstance)
				.setZLevel(z);
		
		RenderSystem.depthMask(false);
		RenderSystem.defaultBlendFunc();
		
		if(primaryColor != null)
		{
			builder.setColor(primaryColor).multiplyColor(0.24f).setAlpha(0.6f);
			CodexRenderHelper.renderTexture(texture, stack, builder, x - 1, y, 0, 0, 0, 16, 16);
			CodexRenderHelper.renderTexture(texture, stack, builder, x + 1, y, 1, 0, 0, 16, 16);
			builder.setColor(primaryColor).multiplyColor(0.24f);
			CodexRenderHelper.renderTexture(texture, stack, builder, x, y - 1, 2, 0, 0, 16, 16);
			CodexRenderHelper.renderTexture(texture, stack, builder, x, y + 0.8f, 3, 0, 0, 16, 16);
			
			RenderSystem.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE);
			builder.setColor(primaryColor).setAlpha(0.7f);
			shaderInstance.safeGetUniform("Speed").set(1000f);
			CodexRenderHelper.renderTexture(texture, stack, builder, x, y, 4, 0, 0, 16, 16);
			
			builder.setColor(ColorHelper.brighter(primaryColor, 4)).setAlpha(0.2f);
			shaderInstance.safeGetUniform("Speed").set(400f);
			CodexRenderHelper.renderTexture(texture, stack, builder, x + 2, y + 2, 5, 2, 2, 12, 12, 16, 16);
		}
		
		if(secondaryColor != null)
		{
			builder.setColor(secondaryColor);
			shaderInstance.safeGetUniform("Speed").set(2000f);
			CodexRenderHelper.renderTexture(texture, stack, builder, x + 1, y, 6, 0, 0, 16, 16);
			CodexRenderHelper.renderTexture(texture, stack, builder, x - 1, y, 7, 0, 0, 16, 16);
			builder.setColor(secondaryColor);
			CodexRenderHelper.renderTexture(texture, stack, builder, x, y + 1, 8, 0, 0, 16, 16);
			CodexRenderHelper.renderTexture(texture, stack, builder, x, y - 1, 9, 0, 0, 16, 16);
		}
		
		RenderSystem.defaultBlendFunc();
		RenderSystem.depthMask(true);
		shaderInstance.setUniformDefaults();
	}
	
	public static void spawnGeasItemScreenParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			Color color,
			Color endColor
	)
	{
		if(level.getGameTime() % 4L == 0)
		{
			float colorMultiplier = Mth.nextFloat(level.random, 0.4f, 1.2f);
			color = new Color(
					(int) Mth.clamp(color.getRed() * colorMultiplier, 0, 255),
					(int) Mth.clamp(color.getGreen() * colorMultiplier, 0, 255),
					(int) Mth.clamp(color.getBlue() * colorMultiplier, 0, 255)
			);
			endColor = new Color(
					(int) Mth.clamp(endColor.getRed() * colorMultiplier, 0, 255),
					(int) Mth.clamp(endColor.getGreen() * colorMultiplier, 0, 255),
					(int) Mth.clamp(endColor.getBlue() * colorMultiplier, 0, 255)
			);
			
			float gameTime = level.getGameTime() + partialTick;
			var random = Minecraft.getInstance().level.getRandom();
			SpinParticleData spinParticleData = SpinParticleData.createRandomDirection(random, 0).setSpinOffset(0.0125f * gameTime % 6.28f).build();
			ScreenParticleBuilder.create(LodestoneScreenParticleTypes.STAR, target)
					.setScaleData(GenericParticleData.create(1.6f + random.nextFloat() * 0.1f, 0).setEasing(Easing.SINE_IN_OUT, Easing.BOUNCE_IN_OUT).build())
					.setTransparencyData(GenericParticleData.create(0.02f, 0.6f, 0f).setEasing(Easing.SINE_IN_OUT).build())
					.setColorData(ColorParticleData.create(color, endColor).setCoefficient(2f).build())
					.setRenderType(LodestoneScreenParticleRenderType.LUMITRANSPARENT)
					.setRandomMotion(0.05f, 0.05f)
					.setLifetime(30 + random.nextInt(10))
					.setSpinData(spinParticleData)
					.setRandomOffset(0.05f)
					.spawnOnStack(0, 0);
			
			ScreenParticleBuilder.create(LodestoneScreenParticleTypes.WISP, target)
					.setScaleData(GenericParticleData.create(0.8f + random.nextFloat() * 0.6f, 0).setEasing(Easing.EXPO_OUT).build())
					.setTransparencyData(GenericParticleData.create(0.02f, 0.2f, 0f).setEasing(Easing.SINE_IN_OUT).build())
					.setColorData(ColorParticleData.create(color, endColor.darker()).setCoefficient(1.25f).build())
					.setRenderType(LodestoneScreenParticleRenderType.LUMITRANSPARENT)
					.setRandomMotion(0.4f, 0.4f)
					.setLifetime(40 + random.nextInt(8))
					.setSpinData(spinParticleData)
					.setRandomOffset(0.1f)
					.spawnOnStack(0, 0)
					.setSpinData(SpinParticleData.create(nextFloat(random, 0.05f, 0.1f)).build())
					.setScaleData(GenericParticleData.create(0.8f + random.nextFloat() * 0.4f, 0f).build())
					.setRandomMotion(0.01f, 0.01f)
					.setLifetime(10 + random.nextInt(5))
					.spawnOnStack(0, 0);
		}
	}
	
	public static void spawnSpiritShardScreenParticles(
			ScreenParticleHolder target,
			Color color,
			Color endColor
	)
	{
		var random = Minecraft.getInstance().level.getRandom();
		
		ScreenParticleBuilder.create(LodestoneScreenParticleTypes.SPARKLE, target)
				.setTransparencyData(GenericParticleData.create(0.04f, 0f).setEasing(Easing.SINE_IN_OUT).build())
				.setScaleData(GenericParticleData.create(0.8f + random.nextFloat() * 0.1f, 0).setEasing(Easing.SINE_IN_OUT, Easing.BOUNCE_IN_OUT).build())
				.setColorData(ColorParticleData.create(color, endColor).setCoefficient(2f).build())
				.setLifetime(10 + random.nextInt(10))
				.setRandomOffset(0.05f)
				.setRandomMotion(0.05f, 0.05f)
				.spawnOnStack(0, 0);
		
		ScreenParticleBuilder.create(LodestoneScreenParticleTypes.WISP, target)
				.setTransparencyData(GenericParticleData.create(0.03f, 0f).setEasing(Easing.SINE_IN_OUT).build())
				.setSpinData(SpinParticleData.create(nextFloat(random, 0.2f, 0.4f)).setEasing(Easing.EXPO_OUT).build())
				.setScaleData(GenericParticleData.create(0.6f + random.nextFloat() * 0.4f, 0).setEasing(Easing.EXPO_OUT).build())
				.setColorData(ColorParticleData.create(color, endColor).setCoefficient(1.25f).build())
				.setLifetime(20 + random.nextInt(8))
				.setRandomOffset(0.1f)
				.setRandomMotion(0.4f, 0.4f)
				.spawnOnStack(0, 0);
	}
	
	public static void spawnSwirlingScreenParticles(
			ScreenParticleHolder target,
			Level level,
			float partialTick,
			float distance,
			Color color,
			Color endColor,
			boolean darkGlow
	)
	{
		var random = level.getRandom();
		for(int i = 0; i < 2; i++)
		{
			float time = (((level.getGameTime() + partialTick) * 0.05f + i * (6.28f / 2)) % 6.28f);
			float scalar = 0.6f;
			if(time > 1.57f && time < 4.71f)
			{
				scalar *= Easing.QUAD_IN.ease(Math.abs(3.14f - time) / 1.57f, 0, 1, 1);
			}
			double xOffset = Math.sin(time) * distance;
			double yOffset = Math.cos(time) * distance * 0.5f;
			float colorMultiplier = Mth.nextFloat(level.random, 0.7f, 1f);
			color = new Color(
					(int) (color.getRed() * colorMultiplier),
					(int) (color.getGreen() * colorMultiplier),
					(int) (color.getBlue() * colorMultiplier)
			);
			endColor = new Color(
					(int) (endColor.getRed() * colorMultiplier),
					(int) (endColor.getGreen() * colorMultiplier),
					(int) (endColor.getBlue() * colorMultiplier)
			);
			float gameTime = level.getGameTime() + partialTick;
			var spinParticleData = SpinParticleData.createRandomDirection(random, level.random.nextBoolean() ? 1 : -2).setSpinOffset(0.025f * gameTime % 6.28f).build();
			var particle = ScreenParticleBuilder.create(LodestoneScreenParticleTypes.WISP, target)
					.setScaleData(GenericParticleData.create(0, 0.1f * scalar, 0).setEasing(Easing.SINE_IN_OUT).setEasing(Easing.EXPO_OUT).build())
					.setTransparencyData(GenericParticleData.create(0f, 0.25f, 0f).setEasing(Easing.SINE_IN_OUT).build())
					.setColorData(ColorParticleData.create(color, endColor.darker()).setCoefficient(1.25f).build())
					.setSpinData(spinParticleData)
					.setLifetime(60)
					.spawnOnStack(xOffset, yOffset);
			if(darkGlow)
			{
				particle.setRenderType(LodestoneScreenParticleRenderType.LUMITRANSPARENT)
						.setScaleData(GenericParticleData.create(0.25f * scalar, RandomHelper.randomBetween(random, 0.3f, 0.4f) * scalar, 0).setEasing(Easing.SINE_IN_OUT).setEasing(Easing.EXPO_OUT).build());
				
			}
			particle.repeatOnStack(xOffset, yOffset, 2);
		}
	}
	
	public static void spawnVoidItemScreenParticles(
			ScreenParticleHolder target,
			Level level,
			float intensity,
			Color color,
			Color endColor,
			float partialTick
	)
	{
		float colorMultiplier = Mth.nextFloat(level.random, 0.4f, 1.2f);
		float timeMultiplier = Mth.nextFloat(level.random, 0.9f, 1.4f);
		float gameTime = level.getGameTime() + partialTick;
		var rand = Minecraft.getInstance().level.getRandom();
		
		color = new Color((int) (color.getRed() * colorMultiplier), (int) (color.getGreen() * colorMultiplier), (int) (color.getBlue() * colorMultiplier));
		endColor = new Color((int) (endColor.getRed() * colorMultiplier), (int) (endColor.getGreen() * colorMultiplier), (int) (endColor.getBlue() * colorMultiplier));
		
		var spinParticleData = SpinParticleData.createRandomDirection(rand, 0, level.random.nextBoolean() ? 1 : -2)
				.setSpinOffset(0.025f * gameTime % 6.28f)
				.setEasing(Easing.EXPO_IN_OUT)
				.build();
		
		ScreenParticleBuilder.create(LodestoneScreenParticleTypes.STAR, target)
				.setScaleData(GenericParticleData.create(1.2f * intensity + rand.nextFloat() * 0.1f * intensity, 0).setEasing(Easing.SINE_IN_OUT, Easing.BOUNCE_IN_OUT).build())
				.setTransparencyData(GenericParticleData.create(0.1f, 0.6f, 0f).setEasing(Easing.SINE_IN_OUT).build())
				.setColorData(ColorParticleData.create(color, endColor).setCoefficient(2f).build())
				.setSpinData(spinParticleData)
				.setLifetime((int) ((10 + rand.nextInt(10)) * timeMultiplier))
				.setRandomOffset(0.05f)
				.setRandomMotion(0.05f, 0.05f)
				.setRenderType(LodestoneScreenParticleRenderType.LUMITRANSPARENT)
				.spawnOnStack(0, 0);
		
		ScreenParticleBuilder.create(LodestoneScreenParticleTypes.WISP, target)
				.setScaleData(GenericParticleData.create(0.8f * intensity + rand.nextFloat() * 0.6f * intensity, 0).setEasing(Easing.EXPO_OUT).build())
				.setTransparencyData(GenericParticleData.create(0.1f, 0.2f, 0f).setEasing(Easing.SINE_IN_OUT).build())
				.setColorData(ColorParticleData.create(color, endColor.darker()).setCoefficient(1.25f).build())
				.setSpinData(spinParticleData)
				.setLifetime(20 + rand.nextInt(8))
				.setRandomOffset(0.1f)
				.setRandomMotion(0.4f, 0.4f)
				.setRenderType(LodestoneScreenParticleRenderType.LUMITRANSPARENT)
				.spawnOnStack(0, 0)
				.setLifetime((int) ((10 + rand.nextInt(2)) * timeMultiplier))
				.setSpinData(SpinParticleData.create(nextFloat(rand, 0.05f, 0.1f)).build())
				.setScaleData(GenericParticleData.create(0.8f + rand.nextFloat() * 0.4f, 0f).build())
				.setRandomMotion(0.01f, 0.01f)
				.spawnOnStack(0, 0);
	}
}
