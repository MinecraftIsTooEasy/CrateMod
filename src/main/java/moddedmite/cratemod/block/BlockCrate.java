package moddedmite.cratemod.block;

import moddedmite.cratemod.material.EnumMaterialType;
import moddedmite.cratemod.block.entity.TileEntityCrate;
import net.minecraft.*;
import net.xiaoyu233.fml.reload.utils.IdUtil;

import java.util.Random;

public class BlockCrate extends BlockContainer {
    private final EnumMaterialType materialType;

    private final Random rand = new Random();

    public static final int crateRenderType = IdUtil.getNextRenderType();

    private final String texture;

    public BlockCrate(int blockID, EnumMaterialType materialType, String texture) {
        super(blockID, materialType.material, new BlockConstants());
        this.setHardnessForMaterial(materialType.material);
        this.setStepSound(soundWoodFootstep);
        this.materialType = materialType;
        this.texture = texture;
//        this.setLightValue(0.1F);// TODO solve this
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setTickRandomly(true);
    }

    private void setHardnessForMaterial(Material material) {
        if (material == Material.wood) {
            this.setHardness(0.4F);
        } else {
            this.setHardnessRelativeToWood(0.4F);
        }
    }

    @Override
    public boolean isStandardFormCube(boolean[] is_standard_form_cube, int metadata) {
        return false;
    }

    @Override
    public void registerIcons(IconRegister par1IconRegister) {
        this.blockIcon = par1IconRegister.registerIcon(this.texture);
    }

//    @Override
//    public boolean isFaceFlatAndSolid(int metadata, EnumFace face) {
//        return false;
//    }// for activating hoppers underneath

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new TileEntityCrate(this.materialType, this);
    }

    @Override
    public int getRenderType() {
        return crateRenderType;
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, EnumFace face, float offset_x, float offset_y, float offset_z) {
        if (player.onServer()) {
            TileEntityCrate tileEntityCrate = (TileEntityCrate) world.getBlockTileEntity(x, y, z);
            if (tileEntityCrate != null) {
                player.displayGUIChest(x, y, z, tileEntityCrate);
            }
        }
        return true;
    }

    @Override
    public void breakBlock(World world, int x, int y, int z, int block_id, int metadata) {
        TileEntityCrate tileEntityCrate = (TileEntityCrate) world.getBlockTileEntity(x, y, z);
        if (tileEntityCrate != null) {
            for (int i = 0; i < tileEntityCrate.getSizeInventory(); i++) {
                ItemStack stackInSlot = tileEntityCrate.getStackInSlot(i);
                if (stackInSlot != null) {
                    float dx = this.rand.nextFloat() * 0.8F + 0.1F;
                    float dy = this.rand.nextFloat() * 0.8F + 0.1F;
                    float dz = this.rand.nextFloat() * 0.8F + 0.1F;
                    EntityItem var14 = new EntityItem(world, (float) x + dx, (float) y + dy, (float) z + dz, stackInSlot);
                    float var15 = 0.05F;
                    var14.motionX = (float) this.rand.nextGaussian() * var15;
                    var14.motionY = (float) this.rand.nextGaussian() * var15 + 0.2F;
                    var14.motionZ = (float) this.rand.nextGaussian() * var15;
                    world.spawnEntityInWorld(var14);
                }
            }
        }

        super.breakBlock(world, x, y, z, block_id, metadata);
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par1World, int par2, int par3, int par4, int par5) {
        return Container.calcRedstoneFromInventory((TileEntityCrate) par1World.getBlockTileEntity(par2, par3, par4));
    }

    @Override
    public boolean playerSwingsOnBlockActivated(boolean empty_handed) {
        return empty_handed;
    }

    @Override
    public boolean updateTick(World world, int x, int y, int z, Random random) {
        if (super.updateTick(world, x, y, z, rand) && world.getBlock(x, y, z) != this) {
            return true;
        } else {
            TileEntityCrate crateEntity = (TileEntityCrate) world.getBlockTileEntity(x, y, z);
            if (crateEntity != null) {
                crateEntity.checkForWormComposting();
            }
            return false;
        }
    }

    public EnumMaterialType getMaterialType() {
        return this.materialType;
    }
}
