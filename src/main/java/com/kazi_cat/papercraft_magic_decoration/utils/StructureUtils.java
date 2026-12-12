package com.kazi_cat.papercraft_magic_decoration.utils;

import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

public class StructureUtils {
    public static boolean placeStructure(ServerLevel level, ResourceLocation structureId, BlockPos pos,
                                         Rotation rotation, Mirror mirror, boolean ignoreAir, boolean centered) {
        StructureTemplateManager manager = level.getStructureManager();

        Optional<StructureTemplate> templateOptional = manager.get(structureId);
        if (templateOptional.isEmpty()) {
            PaperKiteManor.LOGGER.error("无法加载结构: {}", structureId);
            return false;
        }
        StructureTemplate template = templateOptional.get();

        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(rotation)
                .setMirror(mirror)
                .setRandom(level.getRandom())
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK);

        if (ignoreAir) {
            settings.addProcessor(BlockIgnoreProcessor.AIR);
        }

        if (centered) {
            pos = pos.offset(-template.getSize().getX() / 2, 0, -template.getSize().getZ() / 2);
        }

        template.placeInWorld(level, pos, pos, settings, level.getRandom(), 3);

        return true;
    }

    public static boolean placeStructure(ServerLevel level, ResourceLocation structureId, BlockPos pos, boolean centered) {
        return placeStructure(level, structureId, pos, Rotation.NONE, Mirror.NONE, true, centered);
    }
}
