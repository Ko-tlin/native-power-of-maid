package net.jfrx.slashblade.maidnativepower.mixin;

import jp.nyatla.nymmd.MmdMotionPlayerGL2;
import mods.flammpfeil.slashblade.client.renderer.layers.LayerMainBlade;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LayerMainBlade.class)
public interface AccessorLayerMainBlade {
    @Invoker(value = "getMotionPlayer", remap = false)
    MmdMotionPlayerGL2 native_power_of_maid$getMotionPlayer();
}
