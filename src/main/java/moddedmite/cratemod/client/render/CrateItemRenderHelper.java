package moddedmite.cratemod.client.render;

import moddedmite.cratemod.block.BlockCrate;
import moddedmite.cratemod.material.EnumMaterialType;
import moddedmite.cratemod.registry.Blocks;
import moddedmite.cratemod.block.entity.TileEntityCrate;
import net.minecraft.TileEntityRenderer;

public class CrateItemRenderHelper {
    private static final CrateItemRenderHelper Instance = new CrateItemRenderHelper();
    TileEntityCrate oakCrate;
    TileEntityCrate spruceCrate;
    TileEntityCrate birchCrate;
    TileEntityCrate jungleCrate;
    TileEntityCrate adamantiumCrate;

    CrateItemRenderHelper() {
        this.oakCrate = new TileEntityCrate(EnumMaterialType.OAK, Blocks.oak_crate);
        this.spruceCrate = new TileEntityCrate(EnumMaterialType.SPRUCE, Blocks.spruce_crate);
        this.birchCrate = new TileEntityCrate(EnumMaterialType.BIRCH, Blocks.birch_crate);
        this.jungleCrate = new TileEntityCrate(EnumMaterialType.JUNGLE, Blocks.jungle_crate);
//        this.adamantiumCrate = new TileEntityCrate(EnumMaterialType.ADAMANTIUM, Blocks.adamantium_crate);
    }

    public static CrateItemRenderHelper getInstance() {
        return Instance;
    }

    public void renderCrate(BlockCrate block) {
        switch (block.getMaterialType()) {
            case OAK -> TileEntityRenderer.instance.renderTileEntityAt(this.oakCrate, 0.0, 0.0, 0.0, 0.0F);
            case SPRUCE -> TileEntityRenderer.instance.renderTileEntityAt(this.spruceCrate, 0.0, 0.0, 0.0, 0.0F);
            case BIRCH -> TileEntityRenderer.instance.renderTileEntityAt(this.birchCrate, 0.0, 0.0, 0.0, 0.0F);
            case JUNGLE -> TileEntityRenderer.instance.renderTileEntityAt(this.jungleCrate, 0.0, 0.0, 0.0, 0.0F);
            case ADAMANTIUM -> TileEntityRenderer.instance.renderTileEntityAt(this.adamantiumCrate, 0.0, 0.0, 0.0, 0.0F);
        }
    }
}
