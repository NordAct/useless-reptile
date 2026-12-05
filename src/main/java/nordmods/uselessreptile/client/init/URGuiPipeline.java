package nordmods.uselessreptile.client.init;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import nordmods.uselessreptile.UselessReptile;

public class URGuiPipeline {
    public static final GuiPipeline GUI_SHOCK_OVERLAY = GuiPipeline.of( () ->
            RenderPipeline
                    .builder(RenderPipelines.GLOBALS_SNIPPET)
                    .withLocation(UselessReptile.id("pipeline/gui_shock_overlay"))
                    .withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
                    .build()
    );

    public static void init() {}
}
