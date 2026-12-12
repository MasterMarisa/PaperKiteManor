package com.kazi_cat.papercraft_magic_decoration.client.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.kazi_cat.papercraft_magic_decoration.PaperKiteManor;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.joml.Matrix4f;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.model.GeoModel;
import javax.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SuppressWarnings("unchecked")
public class BlockGeoModelManager {

    public static final String NAMESPACE = PaperKiteManor.MOD_ID;

    public static final String PATH = "geomodel/blockstate_mappings";

    private static final ConcurrentHashMap<BlockState, GeoModel<?>> models = new ConcurrentHashMap<>();

    private static final ConcurrentHashMap<BlockState, Matrix4f> transformations = new ConcurrentHashMap<>();

    @Nullable
    public static <T extends BlockEntity & GeoBlockEntity> GeoModel<T> getModel(BlockState blockState) {
        return (GeoModel<T>) models.get(blockState);
    }

    @Nullable
    public static Matrix4f getTransformation(BlockState blockState) {
        return transformations.get(blockState);
    }

    /**
     * 加载BlockState -> GeoModel映射
     */
    public static void loadModelMappings() {
        models.clear();
        transformations.clear();
        ResourceManager resourceManager = Minecraft.getInstance().getResourceManager();
        Map<ResourceLocation, Resource> resources = resourceManager.listResources(PATH, location -> location.getNamespace().equals(NAMESPACE) && location.getPath().endsWith(".json"));
        int jsonLoaded = 0;
        for (Map.Entry<ResourceLocation, Resource> resourceEntry : resources.entrySet()) {
            ResourceLocation key = resourceEntry.getKey();
            String filePath = key.getPath();
            ResourceLocation blockLocation = ResourceLocation.fromNamespaceAndPath(NAMESPACE, filePath.substring(filePath.lastIndexOf("/") + 1, filePath.lastIndexOf(".")));
            Block block = BuiltInRegistries.BLOCK.get(blockLocation);
            if (block == null || block == Blocks.AIR) {
                PaperKiteManor.LOGGER.warn("BlockGeoModel: 找不到方块 {}, 跳过 {}", blockLocation, key);
                continue;
            }
            try (InputStream is = resourceEntry.getValue().open();
                InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                JsonObject root = GsonHelper.parse(reader);
                if (!root.has("variants") || !root.get("variants").isJsonObject()) {
                    throw new JsonParseException("JSON 缺少 'variants' 字段或格式错误");
                }
                if (!root.has("models") || !root.get("models").isJsonObject()) {
                    throw new JsonParseException("JSON 缺少 'models' 字段或格式错误");
                }
                // 解析 models 段: id -> 模型
                Map<String, RecordGeoModel<?>> idToModel = new HashMap<>();
                Map<String, Matrix4f> idToMatrix = new HashMap<>();
                JsonObject modelsObj = root.getAsJsonObject("models");
                for (Map.Entry<String, JsonElement> entry : modelsObj.entrySet()) {
                    // 如 "0"
                    String id = entry.getKey();
                    JsonObject modelObj = entry.getValue().getAsJsonObject();
                    // 解析 model 字段
                    String modelPath = getStringOrEmpty(modelObj, "model");
                    String texturePath = getStringOrEmpty(modelObj, "texture");
                    String animationPath = getStringOrEmpty(modelObj, "animation");
                    // 创建 ResourceLocation
                    ResourceLocation modelLoc = ResourceLocation.tryParse(modelPath);
                    ResourceLocation textureLoc = ResourceLocation.tryParse(texturePath);
                    ResourceLocation animationLoc = ResourceLocation.tryParse(animationPath);
                    if (modelLoc == null || textureLoc == null || animationLoc == null)
                        continue;
                    idToModel.put(id, new RecordGeoModel<>(modelLoc, textureLoc, animationLoc));
                    double[] translation = getArray3OrEmpty(modelObj, "translation");
                    double[] rotation = getArray3OrEmpty(modelObj, "rotation");
                    double[] scale = getArray3OrEmpty(modelObj, "scale");
                    if (translation != null || rotation != null || scale != null) {
                        Matrix4f matrix4f = getMatrix4(translation, rotation, scale);
                        idToMatrix.put(id, matrix4f);
                    }
                }
                // 解析 variants 段: 变种字符串 -> BlockState
                JsonObject variantsObj = root.getAsJsonObject("variants");
                for (Map.Entry<String, JsonElement> entry : variantsObj.entrySet()) {
                    String id = entry.getValue().getAsString();
                    BlockState state = resolveState(block, entry.getKey());
                    if (state == null) {
                        PaperKiteManor.LOGGER.warn("BlockGeoModel: {} 无法匹配状态 '{}'", blockLocation, entry.getKey());
                        continue;
                    }
                    if (idToModel.containsKey(id)) {
                        models.put(state, idToModel.get(id));
                    }
                    if (idToMatrix.containsKey(id)) {
                        transformations.put(state, idToMatrix.get(id));
                    }
                }
                jsonLoaded++;
            } catch (JsonParseException e) {
                PaperKiteManor.LOGGER.error("BlockGeoModel: 解析 JSON 失败: {}", key, e);
            } catch (IOException e) {
                PaperKiteManor.LOGGER.error("BlockGeoModel: 读取 JSON 失败: {}", key, e);
            }
        }
        PaperKiteManor.LOGGER.info("已加载完成BlockState -> GeoModel映射, 共成功加载 {} / {} 个 JSON 文件, {} 条映射", jsonLoaded, resources.size(), models.size());
    }

    /**
     * 把 "facing=north,open=true" 解析为 property -> value
     */
    private static Map<String, String> parseStateString(String stateString) {
        Map<String, String> map = new HashMap<>();
        if (stateString.isEmpty()) {
            return map;
        }
        String[] pairs = stateString.split(",");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2) {
                map.put(keyValue[0].trim(), keyValue[1].trim());
            }
        }
        return map;
    }

    /**
     * 把变种字符串解析成真正注册的 BlockState。
     * 不依赖属性书写顺序，也不依赖 ModelResourceLocation 的 variant 语义。
     */
    @Nullable
    private static BlockState resolveState(Block block, String stateString) {
        Map<String, String> properties = parseStateString(stateString);
        for (BlockState state : block.getStateDefinition().getPossibleStates()) {
            Map<Property<?>, Comparable<?>> values = state.getValues();
            if (values.size() != properties.size()) {
                continue;
            }
            boolean matched = true;
            for (Map.Entry<Property<?>, Comparable<?>> entry : values.entrySet()) {
                String name = entry.getKey().getName();
                if (!propertyValueName(entry.getKey(), entry.getValue()).equals(properties.get(name))) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return state;
            }
        }
        return null;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static String propertyValueName(Property property, Comparable value) {
        return property.getName(value);
    }

    private static String getStringOrEmpty(JsonObject obj, String key) {
        return obj.has(key) ? obj.get(key).getAsString() : "";
    }

    @Nullable
    private static double[] getArray3OrEmpty(JsonObject obj, String key) {
        if (obj.has(key)) {
            try {
                java.util.List<Double> values = obj.getAsJsonArray(key).asList().stream().map(JsonElement::getAsDouble).toList();
                double[] array = new double[3];
                for (int i = 0; i < Math.min(3, values.size()); i++) {
                    array[i] = values.get(i);
                }
                return array;
            } catch (RuntimeException e) {
                throw new JsonParseException("JSON 格式错误");
            }
        }
        return null;
    }

    private static Matrix4f getMatrix4(@Nullable double[] translation, @Nullable double[] rotation, @Nullable double[] scale) {
        Matrix4f matrix4f = new Matrix4f();
        if (translation != null) {
            matrix4f.translate((float) translation[0], (float) translation[1], (float) translation[2]);
        }
        if (rotation != null) {
            matrix4f.rotateX((float) Math.toRadians(rotation[0]));
            matrix4f.rotateY((float) Math.toRadians(rotation[1]));
            matrix4f.rotateZ((float) Math.toRadians(rotation[2]));
        }
        if (scale != null) {
            matrix4f.scale((float) scale[0], (float) scale[1], (float) scale[2]);
        }
        return matrix4f;
    }
}
