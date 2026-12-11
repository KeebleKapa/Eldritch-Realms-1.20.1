// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

package com.example.mod;
   
public class AstralNewtModel extends EntityModel<Entity> {
	private final ModelPart Astral Newt;
	private final ModelPart torso;
	private final ModelPart body;
	private final ModelPart head;
	private final ModelPart tail;
	private final ModelPart front;
	private final ModelPart middle;
	private final ModelPart back;
	private final ModelPart front_right_leg;
	private final ModelPart front_left_leg;
	private final ModelPart middle_right_leg;
	private final ModelPart middle_left_leg;
	private final ModelPart back_right_leg;
	private final ModelPart back_left_leg;
	public AstralNewtModel(ModelPart root) {
		this.Astral Newt = root.getChild("Astral Newt");
		this.torso = root.getChild("torso");
		this.body = root.getChild("body");
		this.head = root.getChild("head");
		this.tail = root.getChild("tail");
		this.front = root.getChild("front");
		this.middle = root.getChild("middle");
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
		ModelPartData Astral Newt = modelPartData.addChild("Astral Newt", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData torso = Astral Newt.addChild("torso", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData body = torso.addChild("body", ModelPartBuilder.create().uv(22, 0).cuboid(-3.0F, 1.5F, -3.0F, 6.0F, 3.0F, 9.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData head = torso.addChild("head", ModelPartBuilder.create().uv(0, 4).cuboid(-3.0F, -1.0F, -8.0F, 6.0F, 3.0F, 5.0F, new Dilation(0.0F))
		.uv(8, 0).cuboid(-4.0F, 1.0F, -7.5F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F))
		.uv(0, 12).cuboid(-2.0F, -0.5F, -9.0F, 4.0F, 2.0F, 1.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 3.0F, 0.0F));

		ModelPartData gill_r1 = head.addChild("gill_r1", ModelPartBuilder.create().uv(1, 6).cuboid(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(-2.5F, 1.5F, -4.5F, -0.7854F, 0.0F, -0.7854F));

		ModelPartData gill_r2 = head.addChild("gill_r2", ModelPartBuilder.create().uv(17, 6).cuboid(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(2.5F, 1.5F, -4.5F, -0.7854F, 0.0F, 0.7854F));

		ModelPartData left_eyeball_r1 = head.addChild("left_eyeball_r1", ModelPartBuilder.create().uv(8, 0).cuboid(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, 2.0F, -6.5F, 0.0F, 0.0F, 1.5708F));

		ModelPartData tail = Astral Newt.addChild("tail", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData front = tail.addChild("front", ModelPartBuilder.create().uv(46, 1).cuboid(-2.5F, 1.5F, 6.0F, 5.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData middle = tail.addChild("middle", ModelPartBuilder.create().uv(52, 10).cuboid(-1.5F, 1.5F, 10.0F, 3.0F, 2.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.5F, 0.0F));

		ModelPartData back = tail.addChild("back", ModelPartBuilder.create().uv(45, 13).cuboid(-0.5F, 2.0F, 13.0F, 1.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.5F, 0.0F));

		ModelPartData front_right_leg = Astral Newt.addChild("front_right_leg", ModelPartBuilder.create().uv(11, 13).cuboid(-1.0F, 0.0F, -1.5F, 3.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(21, 11).cuboid(2.0F, -2.0F, -1.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-4.0F, 2.0F, -2.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData 4_r1 = front_right_leg.addChild("4_r1", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -2.0F, -0.5F, 0.0F, 0.2618F, 0.0F));

		ModelPartData 3_r1 = front_right_leg.addChild("3_r1", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, -2.0F, -0.5F, 0.0F, -0.2618F, 0.0F));

		ModelPartData front_left_leg = Astral Newt.addChild("front_left_leg", ModelPartBuilder.create().uv(11, 13).cuboid(-18.0F, 2.0F, -4.5F, 3.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(21, 11).cuboid(-15.0F, 0.0F, -4.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(20.0F, 0.0F, 2.0F));

		ModelPartData 4_r2 = front_left_leg.addChild("4_r2", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, -3.5F, 0.0F, 0.2618F, 0.0F));

		ModelPartData 3_r2 = front_left_leg.addChild("3_r2", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, -3.5F, 0.0F, -0.2618F, 0.0F));

		ModelPartData middle_right_leg = Astral Newt.addChild("middle_right_leg", ModelPartBuilder.create().uv(11, 13).cuboid(-2.0F, 1.0F, -1.0F, 3.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(21, 11).cuboid(1.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-5.0F, 1.0F, 1.5F, 0.0F, 3.1416F, 0.0F));

		ModelPartData 4_r3 = middle_right_leg.addChild("4_r3", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -1.0F, 0.0F, 0.0F, 0.2618F, 0.0F));

		ModelPartData 3_r3 = middle_right_leg.addChild("3_r3", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -1.0F, 0.0F, 0.0F, -0.2618F, 0.0F));

		ModelPartData middle_left_leg = Astral Newt.addChild("middle_left_leg", ModelPartBuilder.create().uv(11, 13).cuboid(-18.0F, 2.0F, -9.0F, 3.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(21, 11).cuboid(-15.0F, 0.0F, -9.0F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(20.0F, 0.0F, 9.5F));

		ModelPartData 4_r4 = middle_left_leg.addChild("4_r4", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, -8.0F, 0.0F, 0.2618F, 0.0F));

		ModelPartData 3_r4 = middle_left_leg.addChild("3_r4", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, -8.0F, 0.0F, -0.2618F, 0.0F));

		ModelPartData back_right_leg = Astral Newt.addChild("back_right_leg", ModelPartBuilder.create().uv(11, 13).cuboid(-2.0F, 1.0F, -2.5F, 3.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(21, 11).cuboid(1.0F, -1.0F, -2.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-5.0F, 1.0F, 3.0F, 0.0F, 3.1416F, 0.0F));

		ModelPartData 4_r5 = back_right_leg.addChild("4_r5", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -1.0F, -1.5F, 0.0F, 0.2618F, 0.0F));

		ModelPartData 3_r5 = back_right_leg.addChild("3_r5", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, -1.0F, -1.5F, 0.0F, -0.2618F, 0.0F));

		ModelPartData back_left_leg = Astral Newt.addChild("back_left_leg", ModelPartBuilder.create().uv(11, 13).cuboid(-18.0F, 2.0F, -13.5F, 3.0F, 0.0F, 2.0F, new Dilation(0.0F))
		.uv(21, 11).cuboid(-15.0F, 0.0F, -13.5F, 0.0F, 2.0F, 2.0F, new Dilation(0.0F)), ModelTransform.pivot(20.0F, 0.0F, 17.0F));

		ModelPartData 4_r6 = back_left_leg.addChild("4_r6", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, -12.5F, 0.0F, 0.2618F, 0.0F));

		ModelPartData 3_r6 = back_left_leg.addChild("3_r6", ModelPartBuilder.create().uv(26, 14).cuboid(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-15.0F, 0.0F, -12.5F, 0.0F, -0.2618F, 0.0F));
		return TexturedModelData.of(modelData, 64, 24);
	}
	@Override
	public void setAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}
	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		Astral Newt.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}
}