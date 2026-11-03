package ryano.missingblockvariants.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import ryano.missingblockvariants.MissingBlockVariants;

public class ModCreativeModeTabs {
    public static final CreativeModeTab MISSING_VARIANTS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(MissingBlockVariants.MOD_ID, "variant_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(Items.STONE))
                    .title(Component.translatable("creativemodetab.missingblockvariants.variant_items"))
                    .displayItems((parameters, output) -> {
                      output.accept(Items.STONE);
                    }).build());

    public static void registerModCreativeModeTabs() {
        MissingBlockVariants.LOGGER.info("Registering creative mode tabs for " + MissingBlockVariants.MOD_ID);
    }
}
