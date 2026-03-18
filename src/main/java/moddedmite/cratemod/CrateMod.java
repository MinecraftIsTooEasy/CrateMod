package moddedmite.cratemod;

import moddedmite.cratemod.registry.EventListener;
import net.fabricmc.api.ModInitializer;
import net.xiaoyu233.fml.ModResourceManager;
import net.xiaoyu233.fml.reload.event.MITEEvents;

public class CrateMod implements ModInitializer {
    public static final String NameSpace = "Crate Mod";
    public static final String ResourceDomain = "crate";
    public static final String ResourceDomainColon = "crate:";

    @Override
    public void onInitialize() {
        ModResourceManager.addResourcePackDomain(ResourceDomain);
        MITEEvents.MITE_EVENT_BUS.register(new EventListener());
    }
}