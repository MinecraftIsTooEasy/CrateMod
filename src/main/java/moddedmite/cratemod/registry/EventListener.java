package moddedmite.cratemod.registry;

import moddedmite.cratemod.client.render.TileEntityCrateRenderer;
import moddedmite.cratemod.block.entity.TileEntityCrate;
import com.google.common.eventbus.Subscribe;
import net.xiaoyu233.fml.reload.event.ItemRegistryEvent;
import net.xiaoyu233.fml.reload.event.RecipeRegistryEvent;
import net.xiaoyu233.fml.reload.event.TileEntityRegisterEvent;
import net.xiaoyu233.fml.reload.event.TileEntityRendererRegisterEvent;

public class EventListener {
    @Subscribe
    public void onItemRegister(ItemRegistryEvent event) {
        new BlockRegistry(event).run();
    }

    @Subscribe
    public void onRecipeRegister(RecipeRegistryEvent event) {
        new RecipeRegistry(event).run();
    }

    @Subscribe
    public void onTileEntityRegister(TileEntityRegisterEvent event) {
        event.register(TileEntityCrate.class, "Crate");
    }

    @Subscribe
    public void onTileEntityRendererRegister(TileEntityRendererRegisterEvent event) {
        event.register(TileEntityCrate.class, new TileEntityCrateRenderer());
    }
}
