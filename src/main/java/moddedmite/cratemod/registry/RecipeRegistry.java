package moddedmite.cratemod.registry;

import moddedmite.cratemod.unsafe.FutureMITERecipeRegistry;
import net.minecraft.Block;
import net.minecraft.ItemStack;
import net.xiaoyu233.fml.FishModLoader;
import net.xiaoyu233.fml.reload.event.RecipeRegistryEvent;

public class RecipeRegistry implements Runnable {
    private final RecipeRegistryEvent event;

    public RecipeRegistry(RecipeRegistryEvent event) {
        this.event = event;
    }

    @Override
    public void run() {
        registerCrateRecipe(new ItemStack(Block.wood, 1, 0), Blocks.oak_crate);
        registerCrateRecipe(new ItemStack(Block.wood, 1, 1), Blocks.spruce_crate);
        registerCrateRecipe(new ItemStack(Block.wood, 1, 2), Blocks.birch_crate);
        registerCrateRecipe(new ItemStack(Block.wood, 1, 3), Blocks.jungle_crate);
        if (FishModLoader.hasMod("future-mite")) FutureMITERecipeRegistry.run(this);
    }

    public void registerCrateRecipe(ItemStack ingredient, Block crate) {
        event.registerShapedRecipe(new ItemStack(crate, 3), true,
                "WWW", "W W", "WWW", 'W', ingredient);
    }
}
