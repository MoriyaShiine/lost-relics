package moriyashiine.lostrelics.mixin.cursedamulet.client;

import com.mojang.blaze3d.vertex.PoseStack;
import moriyashiine.lostrelics.client.renderer.entity.RelicSkeletonModelHolder;
import moriyashiine.lostrelics.client.renderer.entity.state.RelicSkeletonRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
	@Unique
	private M originalModel;

	@Shadow
	protected M model;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void lostrelics$cursedAmulet(EntityRendererProvider.Context context, M model, float shadow, CallbackInfo ci) {
		originalModel = model;
	}

	@SuppressWarnings("unchecked")
	@Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("HEAD"))
	private void lostrelics$cursedAmulet(S state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
		if ((Object) this instanceof RelicSkeletonModelHolder holder) {
			RelicSkeletonRenderState relicSkeletonRenderState = state.getData(RelicSkeletonRenderState.KEY);
			if (relicSkeletonRenderState != null && relicSkeletonRenderState.enabled) {
				model = (M) holder.lostrelics$getRelicSkeletonModel();
			}
		}
	}

	@Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("TAIL"))
	private void lostrelics$cursedAmulet(CallbackInfo ci) {
		if (this instanceof RelicSkeletonModelHolder) {
			model = originalModel;
		}
	}
}
