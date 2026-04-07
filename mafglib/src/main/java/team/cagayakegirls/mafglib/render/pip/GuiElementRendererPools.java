package team.cagayakegirls.mafglib.render.pip;

import fi.dy.masa.malilib.render.special.MaLiLibBlockStateGuiElement;
import fi.dy.masa.malilib.render.special.MaLiLibBlockStateGuiElementRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;

public class GuiElementRendererPools {
    public static PictureInPictureRenderer<MaLiLibBlockStateGuiElement> blockStateGuiElement(MultiBufferSource.BufferSource bufferSource, BlockRenderDispatcher blockRenderManager) {
        return new MaLiLibBlockStateGuiElementRenderer(bufferSource, blockRenderManager);
    }
}
