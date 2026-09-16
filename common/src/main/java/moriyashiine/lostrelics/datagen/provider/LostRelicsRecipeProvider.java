package moriyashiine.lostrelics.datagen.provider;

import moriyashiine.lostrelics.common.LostRelics;
import moriyashiine.lostrelics.common.init.LostRelicsItems;
import moriyashiine.lostrelics.common.init.LostRelicsPotions;
import moriyashiine.lostrelics.common.world.item.crafting.TaintedBloodCrystalRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.BrewingProvider;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class LostRelicsRecipeProvider extends FabricRecipeProvider {
	public LostRelicsRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
		return new RecipeProvider(recipes, advancements) {
			private final LostRelicsBrewingProvider brewingProvider = new LostRelicsBrewingProvider(output);

			@Override
			public void buildRecipes() {
				SpecialRecipeBuilder.special(TaintedBloodCrystalRecipe::new).save(output, LostRelics.id("tainted_blood_crystal").toString());

				brewingProvider.buildRecipes();
			}
		};
	}

	@Override
	public String getName() {
		return LostRelics.MOD_ID + "_recipes";
	}

	private static class LostRelicsBrewingProvider extends BrewingProvider {
		protected LostRelicsBrewingProvider(RecipeOutput output) {
			super(output);
		}

		@Override
		protected void addContainers() {
			addContainer(Items.LINGERING_POTION);
			addContainer(Items.POTION);
			addContainer(Items.SPLASH_POTION);
		}

		@Override
		protected void addContainerTransformations() {
			addContainerTransformation(Items.POTION, Items.GUNPOWDER, Items.SPLASH_POTION);
			addContainerTransformation(Items.SPLASH_POTION, Items.DRAGON_BREATH, Items.LINGERING_POTION);
		}

		@Override
		protected void buildMixes() {
			buildMix(Potions.AWKWARD, LostRelicsItems.TAINTED_BLOOD_CRYSTAL, LostRelicsPotions.TAINTED);
		}
	}
}
