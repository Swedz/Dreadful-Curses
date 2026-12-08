package net.swedz.dreadful_curses.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemDisplayContext;
import net.swedz.dreadful_curses.client.transform.EntityTransformationRenderer;

public final class WolfItemInHandLayer<T extends Wolf, M extends WolfModel<T>> extends RenderLayer<T, M>
{
	private final ItemInHandRenderer itemInHandRenderer;
	
	public WolfItemInHandLayer(
			RenderLayerParent<T, M> renderer,
			ItemInHandRenderer itemInHandRenderer
	)
	{
		super(renderer);
		this.itemInHandRenderer = itemInHandRenderer;
	}
	
	@Override
	public void render(
			PoseStack pose,
			MultiBufferSource buffer,
			int packedLight,
			T entity,
			float limbSwing,
			float limbSwingAmount,
			float partialTicks,
			float ageInTicks,
			float netHeadYaw,
			float headPitch
	)
	{
		if(!EntityTransformationRenderer.isFake(entity))
		{
			return;
		}
		
		this.renderRightHand(pose, buffer, packedLight, entity);
		this.renderLeftHand(pose, buffer, packedLight, entity);
	}
	
	private void renderRightHand(
			PoseStack pose,
			MultiBufferSource buffer,
			int packedLight,
			T entity
	)
	{
		var leg = this.getParentModel().rightFrontLeg;
		
		pose.pushPose();
		leg.translateAndRotate(pose);
		pose.translate(1 / 16f, 7 / 16f, -1 / 16f);
		this.renderItem(pose, buffer, packedLight, entity, false);
		pose.popPose();
	}
	
	private void renderLeftHand(
			PoseStack pose,
			MultiBufferSource buffer,
			int packedLight,
			T entity
	)
	{
		var leg = this.getParentModel().leftFrontLeg;
		
		pose.pushPose();
		leg.translateAndRotate(pose);
		pose.translate(1 / 16f, 7 / 16f, -1 / 16f);
		this.renderItem(pose, buffer, packedLight, entity, true);
		pose.popPose();
	}
	
	private void renderItem(
			PoseStack pose,
			MultiBufferSource buffer,
			int packedLight,
			T entity,
			boolean leftHand
	)
	{
		var rightHanded = entity.getMainArm() == HumanoidArm.RIGHT;
		var leftHandStack = rightHanded ? entity.getOffhandItem() : entity.getMainHandItem();
		var rightHandStack = rightHanded ? entity.getMainHandItem() : entity.getOffhandItem();
		var stack = leftHand ? leftHandStack : rightHandStack;
		var context = leftHand ? ItemDisplayContext.THIRD_PERSON_LEFT_HAND : ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
		
		if(stack.isEmpty())
		{
			return;
		}
		
		pose.pushPose();
		pose.scale(0.5f, 0.5f, 0.5f);
		pose.mulPose(Axis.XP.rotationDegrees(90));
		pose.mulPose(Axis.ZP.rotationDegrees(180));
		itemInHandRenderer.renderItem(entity, stack, context, leftHand, pose, buffer, packedLight);
		pose.popPose();
	}
}
