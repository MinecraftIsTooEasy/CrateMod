package moddedmite.cratemod.material;

import net.minecraft.Material;
import net.minecraft.ResourceLocation;

public enum EnumMaterialType {
    OAK("planks_oak", Material.wood),
    SPRUCE("planks_spruce", Material.wood),
    BIRCH("planks_birch", Material.wood),
    JUNGLE("planks_jungle", Material.wood),
    ADAMANTIUM("adamantium_block", Material.adamantium),
    ;

    public final ResourceLocation texturePath;
    public final Material material;

    EnumMaterialType(String texturePath, Material material) {
        this.texturePath = new ResourceLocation("textures/blocks/" + texturePath + ".png");
        this.material = material;
    }
}
