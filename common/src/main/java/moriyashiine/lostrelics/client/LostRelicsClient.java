package moriyashiine.lostrelics.client;

import moriyashiine.lostrelics.client.event.CursedAmuletClientEvent;
import moriyashiine.lostrelics.client.event.TurquoiseEyeClientEvent;
import moriyashiine.lostrelics.client.particle.TreasureSenseParticle;
import moriyashiine.lostrelics.client.renderer.blockentity.AltarRenderer;
import moriyashiine.lostrelics.client.renderer.entity.DoppelgangerRenderer;
import moriyashiine.lostrelics.client.renderer.entity.SmokeBallRenderer;
import moriyashiine.lostrelics.client.renderer.entity.TaintedBloodCrystalRenderer;
import moriyashiine.lostrelics.client.renderer.entity.model.RelicSkeletonModel;
import moriyashiine.lostrelics.client.renderer.entity.model.SlimHumanoidModel;
import moriyashiine.lostrelics.client.renderer.item.properties.numeric.SnakeChargeProperty;
import moriyashiine.lostrelics.client.supporter.LostRelicsClientSupporterInit;
import moriyashiine.lostrelics.common.LostRelics;
import moriyashiine.lostrelics.common.init.LostRelicsBlockEntityTypes;
import moriyashiine.lostrelics.common.init.LostRelicsEntityTypes;
import moriyashiine.lostrelics.common.init.LostRelicsParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

import static moriyashiine.strawberrylib.api.module.SLibClientRegistries.*;

public class LostRelicsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		LostRelicsClientSupporterInit.init();
		initBlocks();
		initItems();
		initEntities();
		initParticles();
		initEvents();
	}

	private void initBlocks() {
		registerBlockEntityRenderer(LostRelicsBlockEntityTypes.ALTAR, AltarRenderer::new);
	}

	private void initItems() {
		registerRangeSelectItemModelPropertyType(LostRelics.id("snake_charge"), SnakeChargeProperty.CODEC);
	}

	private void initEntities() {
		ModelLayerRegistry.registerModelLayer(RelicSkeletonModel.LAYER, RelicSkeletonModel::createBodyLayer);
		ModelLayerRegistry.registerModelLayer(SlimHumanoidModel.LAYER, SlimHumanoidModel::createBodyLayer);
		registerEntityRenderer(LostRelicsEntityTypes.DOPPELGANGER, DoppelgangerRenderer::new);
		registerEntityRenderer(LostRelicsEntityTypes.SMOKE_BALL, SmokeBallRenderer::new);
		registerEntityRenderer(LostRelicsEntityTypes.TAINTED_BLOOD_CRYSTAL, TaintedBloodCrystalRenderer::new);
	}

	private void initParticles() {
		ParticleProviderRegistry.getInstance().register(LostRelicsParticleTypes.TREASURE_SENSE, TreasureSenseParticle.Provider::new);
	}

	private void initEvents() {
		CursedAmuletClientEvent.init();
		TurquoiseEyeClientEvent.init();
	}
}
