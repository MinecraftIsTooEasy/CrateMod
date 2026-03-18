package moddedmite.cratemod.block.entity;

import moddedmite.cratemod.block.BlockCrate;
import moddedmite.cratemod.material.EnumMaterialType;
import net.minecraft.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TileEntityCrate extends TileEntity implements IInventory {
    private ItemStack[] crateContents = new ItemStack[54];

    private EnumMaterialType woodType = EnumMaterialType.OAK;

    private int ticksSinceSync;

    private int numUsingPlayers;

    private float usingCounter;

    public TileEntityCrate() {
    }

    public TileEntityCrate(EnumMaterialType woodType, Block block) {
        this.woodType = woodType;
        this.setBlock(block);
    }


    @Override
    public int getSizeInventory() {
        return this.crateContents.length;
    }

    @Override
    public ItemStack getStackInSlot(int i) {
        return this.crateContents[i];
    }

    @Override
    public ItemStack decrStackSize(int par1, int par2) {
        if (this.crateContents[par1] != null) {
            if (this.crateContents[par1].stackSize <= par2) {
                ItemStack var3 = this.crateContents[par1];
                this.crateContents[par1] = null;
                return var3;
            }
            ItemStack var3 = this.crateContents[par1].splitStack(par2);
            if (this.crateContents[par1].stackSize == 0) {
                this.crateContents[par1] = null;
            }
            return var3;
        }
        return null;
    }

    @Override
    public ItemStack getStackInSlotOnClosing(int par1) {
        if (this.crateContents[par1] != null) {
            ItemStack var2 = this.crateContents[par1];
            this.crateContents[par1] = null;
            return var2;
        }
        return null;
    }

    @Override
    public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
        this.crateContents[par1] = par2ItemStack;
        if (par2ItemStack != null && par2ItemStack.stackSize > this.getInventoryStackLimit()) {
            par2ItemStack.stackSize = this.getInventoryStackLimit();
        }
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer entityPlayer) {
        return this.worldObj.getBlockTileEntity(this.xCoord, this.yCoord, this.zCoord) == this && entityPlayer.getDistanceSq((double) this.xCoord + 0.5, (double) this.yCoord + 0.5, (double) this.zCoord + 0.5) <= 64.0;
    }

    @Override
    public void openChest() {
        if (this.numUsingPlayers < 0) {
            this.numUsingPlayers = 0;
        }
        ++this.numUsingPlayers;
        this.worldObj.addBlockEvent(this.xCoord, this.yCoord, this.zCoord, this.getBlockType().blockID, 1, this.numUsingPlayers);
        this.worldObj.notifyBlocksOfNeighborChange(this.xCoord, this.yCoord, this.zCoord, this.getBlockType().blockID);
        this.worldObj.notifyBlocksOfNeighborChange(this.xCoord, this.yCoord - 1, this.zCoord, this.getBlockType().blockID);
    }

    public void closeChest() {
        if (this.getBlockType() != null && this.getBlockType() instanceof BlockCrate) {
            --this.numUsingPlayers;
            this.worldObj.addBlockEvent(this.xCoord, this.yCoord, this.zCoord, this.getBlockType().blockID, 1, this.numUsingPlayers);
            this.worldObj.notifyBlocksOfNeighborChange(this.xCoord, this.yCoord, this.zCoord, this.getBlockType().blockID);
            this.worldObj.notifyBlocksOfNeighborChange(this.xCoord, this.yCoord - 1, this.zCoord, this.getBlockType().blockID);
        }
    }

    @Override
    public boolean isItemValidForSlot(int i, ItemStack itemStack) {
        return true;
    }

    @Override
    public void destroyInventory() {
        Arrays.fill(this.crateContents, null);
    }

    @Override
    public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
        super.readFromNBT(par1NBTTagCompound);
        NBTTagList var2 = par1NBTTagCompound.getTagList("Items");
        this.crateContents = new ItemStack[this.getSizeInventory()];
        for (int var3 = 0; var3 < var2.tagCount(); ++var3) {
            NBTTagCompound var4 = (NBTTagCompound) var2.tagAt(var3);
            int var5 = var4.getByte("Slot") & 0xFF;
            if (var5 < 0 || var5 >= this.crateContents.length) continue;
            this.crateContents[var5] = ItemStack.loadItemStackFromNBT(var4);
        }
        this.compost = par1NBTTagCompound.getFloat("compost");
    }

    @Override
    public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
        super.writeToNBT(par1NBTTagCompound);
        NBTTagList var2 = new NBTTagList();
        for (int var3 = 0; var3 < this.crateContents.length; ++var3) {
            if (this.crateContents[var3] == null) continue;
            NBTTagCompound var4 = new NBTTagCompound();
            var4.setByte("Slot", (byte) var3);
            this.crateContents[var3].writeToNBT(var4);
            var2.appendTag(var4);
        }
        par1NBTTagCompound.setTag("Items", var2);
        par1NBTTagCompound.setFloat("compost", this.compost);
    }

    @Override
    public String getUnlocalizedInvName() {
        return "container.crate";
    }

    @Override
    public void updateEntity() {
        super.updateEntity();
        float var1;
        if (!this.worldObj.isRemote) {
            ++this.ticksSinceSync;
            if (this.numUsingPlayers != 0 && (this.ticksSinceSync + this.xCoord + this.yCoord + this.zCoord) % 200 == 0) {
                var1 = 5.0F;
                this.numUsingPlayers = (int) this.worldObj
                        .getEntitiesWithinAABB(EntityPlayer.class, AxisAlignedBB.getAABBPool().getAABB((float) this.xCoord - var1, (float) this.yCoord - var1, (float) this.zCoord - var1, (float) (this.xCoord + 1) + var1, (float) (this.yCoord + 1) + var1, (float) (this.zCoord + 1) + var1))
                        .stream()
                        .filter(x -> ((EntityPlayer) x).openContainer instanceof ContainerChest containerChest && containerChest.getLowerChestInventory() == this)
                        .count();
            }
        }
        var1 = 0.1F;
        double var11;
        if (this.numUsingPlayers > 0 && this.usingCounter == 0.0F) {
            double var8 = (double) this.xCoord + 0.5;
            var11 = (double) this.zCoord + 0.5;
            this.worldObj.playSoundEffect(var8, (double) this.yCoord + 0.5, var11, "random.chestopen", 0.5F, this.worldObj.rand.nextFloat() * 0.1F + 0.9F);
        }

        if (this.numUsingPlayers == 0 && this.usingCounter > 0.0F || this.numUsingPlayers > 0 && this.usingCounter < 1.0F) {
            float var9 = this.usingCounter;
            if (this.numUsingPlayers > 0) {
                this.usingCounter += var1;
            } else {
                this.usingCounter -= var1;
            }

            if (this.usingCounter > 1.0F) {
                this.usingCounter = 1.0F;
            }

            float var10 = 0.5F;
            if (this.usingCounter < var10 && var9 >= var10) {
                var11 = (double) this.xCoord + 0.5;
                double var6 = (double) this.zCoord + 0.5;
                this.worldObj.playSoundEffect(var11, (double) this.yCoord + 0.5, var6, "random.chestclosed", 0.5F, this.worldObj.rand.nextFloat() * 0.1F + 0.9F);
            }

            if (this.usingCounter < 0.0F) {
                this.usingCounter = 0.0F;
            }
        }
    }

    @Override
    public boolean receiveClientEvent(int par1, int par2) {
        if (par1 == 1) {
            this.numUsingPlayers = par2;
            return true;
        } else {
            return super.receiveClientEvent(par1, par2);
        }
    }

    public EnumMaterialType getWoodType() {
        return this.woodType;
    }

// experimental

    private float compost;

    public void checkForWormComposting() {
        int num_worms = this.getNumLiveWorms();
        if (num_worms < 1) {
            return;
        }
        if (this.compost >= 1.0F) {
            this.convertAsMuchCompostAsPossible();
            return;
        }
        for (int i = 0; i < num_worms; ++i) {
            int source_index = this.getIndexOfRandomWormFood();
            if (source_index < 0) {
                return;
            }

            ItemStack source_item_stack = this.getStackInSlot(source_index);
            float composting_value = source_item_stack.getItem().getCompostingValue();
            int chance_in = (int) (100.0F * composting_value);
            if (this.worldObj.rand.nextInt(chance_in) == 0) {
                int num_required_empty_slots = 0;
                int destination_for_manure_index = this.canChestAcceptOneItem(Item.manure, true);
                if (destination_for_manure_index < 0) {
                    ++num_required_empty_slots;
                }

                Item composting_remains = source_item_stack.getItem().getCompostingRemains(source_item_stack);
                int destination_for_composting_remains_index = composting_remains == null ? -1 : this.canChestAcceptOneItem(composting_remains, true);
                if (composting_remains != null && destination_for_composting_remains_index < 0) {
                    ++num_required_empty_slots;
                }

                if (source_item_stack.itemID == Block.pumpkinLantern.blockID && this.canChestAcceptOneItem(Item.pumpkinSeeds, true) < 0) {
                    ++num_required_empty_slots;
                }

                if (num_required_empty_slots > 0 && source_item_stack.stackSize == 1) {
                    --num_required_empty_slots;
                }

                if (this.getNumEmptySlots() >= num_required_empty_slots) {
                    this.decrStackSize(source_index, 1);
                    this.compost += composting_value;
                    ItemStack destination_item_stack;
                    if (composting_remains != null) {
                        if (destination_for_composting_remains_index < 0) {
                            destination_for_composting_remains_index = this.canChestAcceptOneItem(composting_remains, false);
                        }

                        destination_item_stack = this.getStackInSlot(destination_for_composting_remains_index);
                        if (destination_item_stack == null) {
                            this.setInventorySlotContents(destination_for_composting_remains_index, new ItemStack(composting_remains));
                        } else {
                            ++destination_item_stack.stackSize;
                        }
                    }

                    if (source_item_stack.itemID == Block.pumpkinLantern.blockID) {
                        destination_for_composting_remains_index = this.canChestAcceptOneItem(Item.getItem(Block.torchWood), false);
                        destination_item_stack = this.getStackInSlot(destination_for_composting_remains_index);
                        if (destination_item_stack == null) {
                            this.setInventorySlotContents(destination_for_composting_remains_index, new ItemStack(Block.torchWood));
                        } else {
                            ++destination_item_stack.stackSize;
                        }
                    }

                    this.convertAsMuchCompostAsPossible();
                }
            }
        }
    }

    public int getNumLiveWorms() {
        int num_live_worms = 0;
        ItemStack[] item_stacks = this.crateContents;

        for (ItemStack item_stack : item_stacks) {
            if (item_stack != null && item_stack.getItem() == Item.wormRaw) {
                num_live_worms += item_stack.stackSize;
            }
        }

        return num_live_worms;
    }

    private void convertAsMuchCompostAsPossible() {
        int destination_for_manure_index;
        for (; this.compost >= 1.0F && (destination_for_manure_index = this.canChestAcceptOneItem(Item.manure, false)) >= 0; --this.compost) {
            ItemStack destination_item_stack = this.getStackInSlot(destination_for_manure_index);
            if (destination_item_stack == null) {
                this.setInventorySlotContents(destination_for_manure_index, new ItemStack(Item.manure));
            } else {
                ++destination_item_stack.stackSize;
            }
        }

    }

    private int getIndexOfRandomWormFood() {
        List<Integer> list = new ArrayList<>();
        int size = this.getSizeInventory();

        for (int i = 0; i < size; ++i) {
            ItemStack item_stack = this.getStackInSlot(i);
            if (item_stack != null && item_stack.canBeCompostedByWorms()) {
                list.add(i);
            }
        }

        return list.isEmpty() ? -1 : list.get(this.worldObj.rand.nextInt(list.size()));
    }

    private int canChestAcceptOneItem(Item item, boolean ignore_empty_slots) {
        int size = this.getSizeInventory();

        int i;
        ItemStack item_stack;
        for (i = 0; i < size; ++i) {
            item_stack = this.getStackInSlot(i);
            if (item_stack != null && item_stack.getItem() == item && item_stack.stackSize < item_stack.getMaxStackSize()) {
                return i;
            }
        }

        if (!ignore_empty_slots) {
            for (i = 0; i < size; ++i) {
                item_stack = this.getStackInSlot(i);
                if (item_stack == null) {
                    return i;
                }
            }
        }

        return -1;
    }

    private int getNumEmptySlots() {
        int num_empty_slots = 0;
        int size = this.getSizeInventory();

        for (int i = 0; i < size; ++i) {
            ItemStack item_stack = this.getStackInSlot(i);
            if (item_stack == null) {
                ++num_empty_slots;
            }
        }

        return num_empty_slots;
    }
}
