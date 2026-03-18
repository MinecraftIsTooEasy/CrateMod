package moddedmite.cratemod.registry;

import moddedmite.cratemod.block.BlockCrate;
import moddedmite.cratemod.material.EnumMaterialType;
import net.minecraft.Block;
import net.xiaoyu233.fml.reload.utils.IdUtil;

public class Blocks {
    private static int getNextBlockID() {
        return IdUtil.getNextBlockID();
    }

    public static final Block oak_crate = new BlockCrate(getNextBlockID(), EnumMaterialType.OAK, "planks_oak");
    public static final Block spruce_crate = new BlockCrate(getNextBlockID(), EnumMaterialType.SPRUCE, "planks_spruce");
    public static final Block birch_crate = new BlockCrate(getNextBlockID(), EnumMaterialType.BIRCH, "planks_birch");
    public static final Block jungle_crate = new BlockCrate(getNextBlockID(), EnumMaterialType.JUNGLE, "planks_jungle");
//    public static final Block adamantium_crate = new BlockCrate(getNextBlockID(), EnumMaterialType.ADAMANTIUM, "adamantium_block");
}
