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
		this.imageWidth = 176;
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
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		if (FTDisplayCondition2Procedure.execute(entity)) {
			guiGraphics.blit(ResourceLocation.parse("goety_unique:textures/screens/quiver.png"), this.leftPos + 80, this.topPos + 28, 0, 0, 16, 16, 16, 16);
		}
		if (FTDisplayCondition1Procedure.execute(entity)) {
			guiGraphics.blit(ResourceLocation.parse("goety_unique:textures/screens/arrow.png"), this.leftPos + 26, this.topPos + 28, 0, 0, 16, 16, 16, 16);
		}
		guiGraphics.blit(ResourceLocation.parse("goety_unique:textures/screens/leftarrow.png"), this.leftPos + 46, this.topPos + 20, 0, 0, 32, 32, 32, 32);
		guiGraphics.blit(ResourceLocation.parse("goety_unique:textures/screens/rightarrow.png"), this.leftPos + 99, this.topPos + 20, 0, 0, 32, 32, 32, 32);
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
		guiGraphics.drawString(this.font, Component.translatable("gui.goety_unique.fletching_table_for_quivers.label_refill_quivers"), 57, 7, -12829636, false);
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
		}).bounds(this.leftPos + 65, this.topPos + 61, 46, 20).build();
		this.addRenderableWidget(button_fill);
	}
}