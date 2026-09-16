package moriyashiine.lostrelics.datagen.provider;

import moriyashiine.lostrelics.common.references.LostRelicsBlockItemIds;
import moriyashiine.lostrelics.common.tag.LostRelicsBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class LostRelicsBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
	public LostRelicsBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		builder(LostRelicsBlockTags.TREASURE)
				.forceAddTag(ConventionalBlockTags.ORES)
				.forceAddTag(ConventionalBlockTags.CHESTS);
		builder(LostRelicsBlockTags.UNIMPORTANT_TREASURE)
				.forceAddTag(ConventionalBlockTags.COAL_ORES)
				.forceAddTag(BlockTags.COPPER_ORES)
				.forceAddTag(BlockTags.IRON_ORES);

		builder(LostRelicsBlockTags.DOPPELGANGER_DOES_NOT_TELEPORT_TO)
				.forceAddTag(BlockTags.DANGEROUS_FOR_TELEPORTATION);

		builder(BlockTags.BLOCKS_MOTION_NO_LEAVES)
				.add(LostRelicsBlockItemIds.JUNGLE_ALTAR);
		builder(BlockTags.MINEABLE_WITH_PICKAXE)
				.add(LostRelicsBlockItemIds.JUNGLE_ALTAR);
		builder(BlockTags.NEEDS_DIAMOND_TOOL)
				.add(LostRelicsBlockItemIds.JUNGLE_ALTAR);
	}
}
