package com.kazi_cat.papercraft_magic_decoration.datagen;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import com.kazi_cat.papercraft_magic_decoration.datagen.datamap.LobbyBoyTradeTableProvider;
import com.kazi_cat.papercraft_magic_decoration.datagen.datamap.SmeltableBlockDataProvider;
import com.kazi_cat.papercraft_magic_decoration.datagen.loot_table.LootTableGenerator;
import com.kazi_cat.papercraft_magic_decoration.datagen.model.*;
import com.kazi_cat.papercraft_magic_decoration.datagen.recipe.ModRecipeGenerator;
import com.kazi_cat.papercraft_magic_decoration.datagen.sound.SoundDefinitionsGenerator;
import com.kazi_cat.papercraft_magic_decoration.datagen.tag.TagBlock;
import com.kazi_cat.papercraft_magic_decoration.datagen.tag.TagItem;
import com.kazi_cat.papercraft_magic_decoration.datamap.data.LobbyBoyTradeTable;
import com.kazi_cat.papercraft_magic_decoration.datamap.resources.LobbyBoyTradeTableReloadListener;
import com.mojang.serialization.JsonOps;
import net.minecraft.data.PackOutput;
import net.minecraft.server.packs.PackType;
import net.neoforged.neoforge.common.data.JsonCodecProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.minecraft.core.HolderLookup;


public class DataGenerators {
    public static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var registries = event.getLookupProvider();
        var vanillaPack = generator.getVanillaPack(true);
        var helper = event.getExistingFileHelper();
        var pack = generator.getPackOutput();

        var block = vanillaPack.addProvider(packOutput -> new TagBlock(packOutput, registries, helper));
        vanillaPack.addProvider(packOutput -> new TagItem(packOutput, registries, block.contentsGetter(), helper));

        generator.addProvider(event.includeServer(), new LootTableGenerator(pack, event.getLookupProvider()));
        generator.addProvider(event.includeServer(), new ModRecipeGenerator(pack, event.getLookupProvider()));
        generator.addProvider(event.includeClient(), new BlockModelGenerator(pack, helper));
        generator.addProvider(event.includeClient(), new BlockStateGenerator(pack, helper));
        generator.addProvider(event.includeClient(), new ItemModelGenerator(pack, helper));
        generator.addProvider(event.includeClient(), new BlockGeoModelGenerator(pack));
        generator.addProvider(event.includeClient(), new ItemGeoModelGenerator(pack));
        generator.addProvider(event.includeServer(), new SmeltableBlockDataProvider(pack));
        generator.addProvider(event.includeServer(), new JsonCodecProvider<LobbyBoyTradeTable>(
                pack, PackOutput.Target.DATA_PACK, LobbyBoyTradeTableReloadListener.DIRECTORY, PackType.SERVER_DATA,
                LobbyBoyTradeTable.CODEC.codec(), event.getLookupProvider(), PaperKiteManor.MOD_ID, helper) {
            @Override
            protected void gather() {
                LobbyBoyTradeTableProvider.tables().forEach(this::unconditional);
            }
        });
        generator.addProvider(event.includeServer(), new SoundDefinitionsGenerator(pack, helper));
    }
}
