package moriyashiine.lostrelics.mixin.tripletoothedsnake;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import moriyashiine.lostrelics.common.init.LostRelicsPotions;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.TippedArrowItem;
import net.minecraft.world.item.alchemy.PotionContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin implements DataComponentHolder {
	@Shadow
	public abstract Item getItem();

	@ModifyReturnValue(method = "getItemName", at = @At("RETURN"))
	private Component lostrelics$tripleToothedSnake(Component original) {
		if (getItem() instanceof PotionItem || getItem() instanceof TippedArrowItem) {
			PotionContents potion = getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
			if (potion.potion().isPresent() && potion.potion().get() == LostRelicsPotions.TAINTED) {
				return Component.translatable((getItem().getDescriptionId() + ".lost_relics.tainted_potion").replace(".effect.empty", ""));
			}
		}
		return original;
	}
}
