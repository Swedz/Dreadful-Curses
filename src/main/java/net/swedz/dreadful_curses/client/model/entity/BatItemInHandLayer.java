package net.swedz.dreadful_curses.client.model.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.item.ItemDisplayContext;
import net.swedz.dreadful_curses.client.transform.EntityTransformationRenderer;

public final class BatItemInHandLayer<T extends Bat, M extends HierarchicalModel<T>> extends RenderLayer<T, M>
{
	private final ItemInHandRenderer itemInHandRenderer;
	
	public BatItemInHandLayer(RenderLayerParent<T, M> renderer, ItemInHandRenderer itemInHandRenderer)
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
	
	private void renderRightHand(PoseStack pose, MultiBufferSource buffer, int packedLight, T entity)
	{
		var root = this.getParentModel().root();
		var head = root.getChild("head");
		
		pose.pushPose();
		root.translateAndRotate(pose);
		head.translateAndRotate(pose);
		pose.translate(0f, 0f, -1f / 16f);
		this.renderItem(pose, buffer, packedLight, entity, false);
		pose.popPose();
	}
	
	private void renderLeftHand(PoseStack pose, MultiBufferSource buffer, int packedLight, T entity)
	{
		var root = this.getParentModel().root();
		var body = root.getChild("body");
		var feet = body.getChild("feet");
		
		pose.pushPose();
		root.translateAndRotate(pose);
		body.translateAndRotate(pose);
		feet.translateAndRotate(pose);
		pose.translate(0f, 2 / 16f, 0f);
		this.renderItem(pose, buffer, packedLight, entity, true);
		pose.popPose();
	}
	
	private void renderItem(PoseStack pose, MultiBufferSource buffer, int packedLight, T entity, boolean leftHand)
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
