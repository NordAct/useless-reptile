package nordmods.uselessreptile.client.init;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import nordmods.uselessreptile.client.renderer.*;
import nordmods.uselessreptile.client.renderer.projectile.AcidBlastRenderer;
import nordmods.uselessreptile.client.renderer.projectile.LightningBreathRenderer;
import nordmods.uselessreptile.client.renderer.projectile.ShockwaveSphereRenderer;
import nordmods.uselessreptile.common.init.UREntities;

@Environment(EnvType.CLIENT)
public class URRenderers {
    public static void init() {
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.WYVERN, WyvernRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.MOLECLAW, MoleclawRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.RIVER_PIKEHORN, RiverPikehornRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.LIGHTNING_CHASER, LightningChaserRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.MAGMAMUNCHER, MagmamuncherRenderer::new);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.ACID_BLAST, AcidBlastRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.SHOCKWAVE_SPHERE, ShockwaveSphereRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.LIGHTNING_BREATH, LightningBreathRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, UREntities.PLACEHOLDER, NoopRenderer::new);
    }
}
