package moddedmite.cratemod.unsafe;

import moddedmite.cratemod.registry.RecipeRegistry;
import com.github.FlyBird.FutureMITE.blocks.Blocks;
import net.minecraft.ItemStack;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FutureMITERecipeRegistry {
    private static final Logger LOGGER = LogManager.getLogger(FutureMITERecipeRegistry.class);

    public static void run(RecipeRegistry registry) {
        try {
            runUnsafe(registry);
        } catch (Exception e) {
            LOGGER.warn("failed to register crate recipes");
        }
    }

    private static void runUnsafe(RecipeRegistry registry) {
        registry.registerCrateRecipe(new ItemStack(Blocks.birchLog), moddedmite.cratemod.registry.Blocks.birch_crate);
        registry.registerCrateRecipe(new ItemStack(Blocks.oakLog), moddedmite.cratemod.registry.Blocks.oak_crate);
        registry.registerCrateRecipe(new ItemStack(Blocks.jungleLog), moddedmite.cratemod.registry.Blocks.jungle_crate);
        registry.registerCrateRecipe(new ItemStack(Blocks.spruceLog), moddedmite.cratemod.registry.Blocks.spruce_crate);
    }
}
