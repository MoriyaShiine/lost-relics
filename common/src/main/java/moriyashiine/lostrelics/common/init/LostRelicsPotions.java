package moriyashiine.lostrelics.common.init;

import net.minecraft.core.Holder;
import net.minecraft.world.item.alchemy.Potion;

import static moriyashiine.strawberrylib.api.module.SLibRegistries.registerPotion;

public class LostRelicsPotions {
	public static final Holder<Potion> TAINTED = registerPotion("tainted", new Potion("lost_relics.tainted"));

	public static void init() {
	}
}
