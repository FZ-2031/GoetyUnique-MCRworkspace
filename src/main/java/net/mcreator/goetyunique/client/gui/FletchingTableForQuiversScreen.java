package net.mcreator.goetyunique.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.goetyunique.world.inventory.FletchingTableForQuiversMenu;
import net.mcreator.goetyunique.procedures.FTDisplayCondition3Procedure;
import net.mcreator.goetyunique.procedures.FTDisplayCondition2Procedure;
import net.mcreator.goetyunique.procedures.FTDisplayCondition1Procedure;
import net.mcreator.goetyunique.network.FletchingTableForQuiversButtonMessage;
import net.mcreator.goetyunique.init.GoetyUniqueModScreens;
import net.mcreator.goetyunique.GoetyUniqueMod;

import com.mojang.blaze3d.systems.RenderSystem;

public class FletchingTableForQuiversScreen extends AbstractContainerScreen<FletchingTableForQuiversMenu> implements GoetyUniqueModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_fill;

	public FletchingTableForQuiversScreen(FletchingTableForQuiversMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 212;
		this.imageHeight = 166;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("goety_unique:textures/screens/fletching_table_for_quivers.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		boolean customTooltipShown = false;
		if (FTDisplayCondition1Procedure.execute(entity))
			if (mouseX > leftPos + 40 && mouseX < leftPos + 64 && mouseY > topPos + 24 && mouseY < topPos + 48) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.goety_unique.fletching_table_for_quivers.tooltip_insert_arrow_or_potion_ingredien"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (FTDisplayCondition2Procedure.execute(entity))
			if (mouseX > leftPos + 95 && mouseX < leftPos + 119 && mouseY > topPos + 24 && mouseY < topPos + 48) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.goety_unique.fletching_table_for_quivers.tooltip_insert_quiver_arrow_to_tip_or"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (FTDisplayCondition3Procedure.execute(entity))
			if (mouseX > leftPos + 148 && mouseX < leftPos + 172 && mouseY > topPos + 23 && mouseY < topPos + 47) {
				guiGraphics.renderTooltip(font, Component.translatable("gui.goety_unique.fletching_table_for_quivers.tooltip_insert_quiver_material_or_mystic"), mouseX, mouseY);
				customTooltipShown = true;
			}
		if (!customTooltipShown)
			this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(ResourceLocation.parse("goety_unique:textures/screens/leftarrow.png"), this.leftPos + 64, this.topPos + 20, 0, 0, 32, 32, 32, 32);
		guiGraphics.blit(ResourceLocation.parse("goety_unique:textures/screens/rightarrow.png"), this.leftPos + 119, this.topPos + 20, 0, 0, 32, 32, 32, 32);
		RenderSystem.disableBlend();
	}

	@Override
	public boolean keyPressed(int key, int b, int c) {
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(key, b, c);
	}

	@Override
	protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
		guiGraphics.drawString(this.font, Component.translatable("gui.goety_unique.fletching_table_for_quivers.label_refill_quivers"), 8, 9, -12829636, false);
	}

	@Override
	public void init() {
		super.init();
		button_fill = Button.builder(Component.translatable("gui.goety_unique.fletching_table_for_quivers.button_fill"), e -> {
			int x = FletchingTableForQuiversScreen.this.x;
			int y = FletchingTableForQuiversScreen.this.y;
			if (true) {
				GoetyUniqueMod.PACKET_HANDLER.sendToServer(new FletchingTableForQuiversButtonMessage(0, x, y, z));
				FletchingTableForQuiversButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 81, this.topPos + 60, 46, 20).build();
		this.addRenderableWidget(button_fill);
	}
}