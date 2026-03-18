package moddedmite.cratemod.client.render;

import moddedmite.cratemod.block.entity.TileEntityCrate;
import net.minecraft.Minecraft;
import net.minecraft.TextureManager;
import net.minecraft.TileEntity;
import net.minecraft.TileEntitySpecialRenderer;
import org.lwjgl.opengl.GL11;

public class TileEntityCrateRenderer extends TileEntitySpecialRenderer {
    private final ModelCrate crateModel = new ModelCrate();

    public TileEntityCrateRenderer() {
    }

    @Override
    public void renderTileEntityAt(TileEntity tileEntity, double d, double e, double f, float g) {
        TileEntityCrate tileEntityCrate = (TileEntityCrate) tileEntity;
        GL11.glPushMatrix();
        GL11.glTranslatef((float) d + 0.5F, (float) e + 1.5F, (float) f + 0.5F);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        TextureManager manager = Minecraft.getMinecraft().getTextureManager();
        manager.bindTexture(tileEntityCrate.getWoodType().texturePath);
        this.crateModel.renderCrate(0.0625F);
        GL11.glPopMatrix();
    }
}
