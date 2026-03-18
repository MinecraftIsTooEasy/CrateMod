package moddedmite.cratemod.mixins;

import moddedmite.cratemod.block.BlockCrate;
import moddedmite.cratemod.client.render.CrateItemRenderHelper;
import net.minecraft.Block;
import net.minecraft.RenderBlocks;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderBlocks.class)
public class RenderBlocksMixin {
    @Inject(method = "renderItemIn3d", at = @At("HEAD"), cancellable = true)
    private static void register(int par0, CallbackInfoReturnable<Boolean> cir) {
        if (par0 == BlockCrate.crateRenderType) {
            cir.setReturnValue(true);
        }
    }

    @Inject(
            method = "renderBlockAsItem", at = {
            @At(value = "INVOKE", target = "Lnet/minecraft/RenderBlocks;setRenderBoundsForStandardFormBlock()V",
                    shift = At.Shift.AFTER, ordinal = 0),
            @At(value = "INVOKE", target = "Lnet/minecraft/RenderBlocks;setRenderBoundsForNonStandardFormBlock(Lnet/minecraft/Block;)V",
                    shift = At.Shift.AFTER, ordinal = 0)
    }
    )
    private void renderCrate(Block par1Block, int par2, float par3, CallbackInfo ci) {
        int renderType = par1Block.getRenderType();
        if (renderType == BlockCrate.crateRenderType) {
            GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
            GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
            CrateItemRenderHelper.getInstance().renderCrate((BlockCrate) par1Block);
            GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        }
    }
}
