package moriyashiine.lostrelics.mixin.tripletoothedsnake;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import moriyashiine.lostrelics.common.init.LostRelicsItems;
import moriyashiine.lostrelics.common.init.LostRelicsPotions;
import moriyashiine.lostrelics.common.world.item.TripleToothedSnakeItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.BrewingInput;
import net.minecraft.world.item.crafting.BrewingRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BrewingRecipe.class)
public class BrewingRecipeMixin {
	@ModifyReturnValue(method = "matches(Lnet/minecraft/world/item/crafting/BrewingInput;)Z", at = @At("RETURN"))
	private boolean lostrelics$tripleToothedSnake(boolean original, BrewingInput brewingInput) {
		if (original && brewingInput.reagent().is(LostRelicsItems.TAINTED_BLOOD_CRYSTAL)) {
			return brewingInput.reagent().getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).hasEffects();
		}
		return original;
	}

	@ModifyReturnValue(method = "assemble(Lnet/minecraft/world/item/crafting/BrewingInput;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
	private ItemStack lostrelics$tripleToothedSnake(ItemStack original, BrewingInput input) {
		ItemStack stack = input.reagent();
		boolean createTainted = stack.is(LostRelicsItems.TAINTED_BLOOD_CRYSTAL);
		if (!createTainted) {
			stack = input.input();
			PotionContents potionContents = stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
			createTainted = potionContents.potion().isPresent() && potionContents.potion().get() == LostRelicsPotions.TAINTED;
		}
		if (createTainted && original.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(LostRelicsPotions.TAINTED)) {
			original.set(DataComponents.POTION_CONTENTS, TripleToothedSnakeItem.create(stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).getAllEffects()));
		}
		return original;
	}
}
