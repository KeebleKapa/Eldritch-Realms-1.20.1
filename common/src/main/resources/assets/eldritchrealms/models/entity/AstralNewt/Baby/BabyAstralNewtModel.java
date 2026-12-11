// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;

import net.minecraft.client.model.ModelPart;
import net.minecraft.entity.Entity;

public class BabyAstralNewtModel extends EntityModel<Entity> {
	private final ModelPart Baby Astral Newt;

	public BabyAstralNewtModel(ModelPart root) {
		this.Baby Astral Newt = root.getChild("Baby Astral Newt");
		this.torso = root.getChild("torso");
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.tail = root.getChild("tail");
		this.front = root.getChild("front");
		this.back = root.getChild("back");
		this.front_right_leg = root.getChild("front_right_leg");
		this.front_left_leg = root.getChild("front_left_leg");
		this.middle_right_leg = root.getChild("middle_right_leg");
		this.middle_left_leg = root.getChild("middle_left_leg");
		this.back_right_leg = root.getChild("back_right_leg");
		this.back_left_leg = root.getChild("back_left_leg");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData Baby Astral Newt = modelPartData.addChild("Baby Astral Newt", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData torso = Baby Astral Newt.addChild("torso", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData body = torso.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-1.5F, 0.5F, -1.0F, 3.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData head = torso.addChild("head", ModelPartBuilder.create().uv(4, 7).cuboid(-1.5F, 1.0F, -4.0F, 3.0F, 2.0F, 3.0F, new Dilation(0.0F))
		.uv(8, 12).cuboid(-2.5F, 2.0F, -3.5F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F))
		.uv(1, 8).cuboid(-1.0F, 1.5F, -4.5F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData left_eyeball_r1 = head.addChild("left_eyeball_r1", ModelPartBuilder.create().uv(8, 12).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(1.5F, 3.0F, -2.5F, 0.0F, 0.0F, 1.5708F));

		ModelPartData tail = Baby Astral Newt.addChild("tail", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData front = tail.addChild("front", ModelPartBuilder.create().uv(0, 13).cuboid(-1.0F, 1.0F, 4.0F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData back = tail.addChild("back", ModelPartBuilder.create().uv(0, 10).cuboid(-0.5F, 1.0F, 6.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData front_right_leg = Baby Astral Newt.addChild("front_right_leg", ModelPartBuilder.create().uv(11, 1).cuboid(1.0F, -1.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 1).cuboid(3.0F, -2.0F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(13, 3).cuboid(3.0F, -2.0F, -0.5F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 2.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData front_left_leg = Baby Astral Newt.addChild("front_left_leg", ModelPartBuilder.create().uv(11, 1).cuboid(1.0F, 1.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 1).cuboid(3.0F, 0.0F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(13, 3).cuboid(3.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData middle_right_leg = Baby Astral Newt.addChild("middle_right_leg", ModelPartBuilder.create().uv(11, 1).cuboid(1.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 1).cuboid(3.0F, -1.0F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(13, 3).cuboid(3.0F, -1.0F, -0.5F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 1.5F, 0.0F, 3.1416F, 0.0F));

		ModelPartData middle_left_leg = Baby Astral Newt.addChild("middle_left_leg", ModelPartBuilder.create().uv(11, 1).cuboid(1.0F, 1.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 1).cuboid(3.0F, 0.0F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(13, 3).cuboid(3.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 1.5F));

		ModelPartData back_right_leg = Baby Astral Newt.addChild("back_right_leg", ModelPartBuilder.create().uv(11, 1).cuboid(1.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 1).cuboid(3.0F, -1.0F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(13, 3).cuboid(3.0F, -1.0F, -0.5F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 1.0F, 3.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData back_left_leg = Baby Astral Newt.addChild("back_left_leg", ModelPartBuilder.create().uv(11, 1).cuboid(1.0F, 1.0F, -0.5F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 1).cuboid(3.0F, 0.0F, -0.5F, 0.0F, 1.0F, 1.0F, new Dilation(0.0F))
		.uv(13, 3).cuboid(3.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 3.0F));
		return TexturedModelData.of(modelData, 16, 16);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		Baby Astral Newt.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}