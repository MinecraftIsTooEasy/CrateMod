package moddedmite.cratemod.registry;

import moddedmite.cratemod.CrateMod;
import net.minecraft.Block;
import net.xiaoyu233.fml.reload.event.ItemRegistryEvent;

public class BlockRegistry extends Blocks implements Runnable {
    private final ItemRegistryEvent event;

    public BlockRegistry(ItemRegistryEvent event) {
        this.event = event;
    }

    @Override
    public void run() {
        register("oak_crate", oak_crate);
        register("spruce_crate", spruce_crate);
        register("birch_crate", birch_crate);
        register("jungle_crate", jungle_crate);
//        register("adamantium_crate", adamantium_crate);
    }

    private void register(String texture, Block block) {
        register(texture, block, true);
    }

    private void register(String texture, Block block, boolean withDomain) {
        String translationKey = texture;
        if (withDomain) texture = CrateMod.ResourceDomainColon + texture;
        this.event.registerItemBlock(CrateMod.NameSpace, texture, translationKey, block);
    }
}
