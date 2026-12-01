package ec.edu.espe.unistock.structure;

/**
 *
 * @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric Devs,
 * @ESPE
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import ec.edu.espe.unistock.model.Product;
import ec.edu.espe.unistock.model.Stationery;
import ec.edu.espe.unistock.model.Uniform;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import java.util.List;

public class FileHandler {

    private static final Gson GSON = createGson();

    private static Gson createGson() {
        GsonBuilder builder = new GsonBuilder().setPrettyPrinting();

        builder.registerTypeAdapter(LocalDateTime.class, new JsonSerializer<LocalDateTime>() {
            @Override
            public JsonElement serialize(LocalDateTime src, Type typeOfSrc, JsonSerializationContext context) {
                return new JsonPrimitive(src.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            }
        });

        builder.registerTypeAdapter(LocalDateTime.class, new JsonDeserializer<LocalDateTime>() {
            @Override
            public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                    throws JsonParseException {
                return LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            }
        });

        builder.registerTypeAdapter(Product.class, new JsonSerializer<Product>() {
            @Override
            public JsonElement serialize(Product src, Type typeOfSrc, JsonSerializationContext context) {
                return context.serialize(src, src.getClass());
            }
        });

        builder.registerTypeAdapter(Product.class, new JsonDeserializer<Product>() {
            @Override
            public Product deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                    throws JsonParseException {
                JsonObject obj = json.getAsJsonObject();
                if (obj.has("size") || obj.has("school")
                        || (obj.has("category") && "UNIFORM".equals(obj.get("category").getAsString()))) {
                    return context.deserialize(json, Uniform.class);
                }
                return context.deserialize(json, Stationery.class);
            }
        });

        builder.registerTypeAdapter(SimpleList.class, new JsonSerializer<SimpleList<?>>() {
            @Override
            public JsonElement serialize(SimpleList<?> src, Type typeOfSrc, JsonSerializationContext context) {
                JsonArray array = new JsonArray();
                if (src != null) {
                    src.resetIteration();
                    while (src.hasNext()) {
                        Object item = src.next();
                        array.add(context.serialize(item));
                    }
                }
                return array;
            }
        });

        builder.registerTypeAdapter(SimpleList.class, new JsonDeserializer<SimpleList<?>>() {
            @Override
            public SimpleList<?> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
                    throws JsonParseException {
                SimpleList<Object> list = new SimpleList<>();
                if (json == null || !json.isJsonArray()) {
                    return list;
                }
                Type elementType = Object.class;
                if (typeOfT instanceof ParameterizedType parameterizedType) {
                    Type[] args = parameterizedType.getActualTypeArguments();
                    if (args.length > 0) {
                        elementType = args[0];
                    }
                }
                for (JsonElement element : json.getAsJsonArray()) {
                    Object item = context.deserialize(element, elementType);
                    if (item != null) {
                        list.add(item);
                    }
                }
                return list;
            }
        });

        return builder.create();
    }

    public static <T> void saveListToJson(String filePath, SimpleList<T> list) {
        if (filePath == null || filePath.isBlank() || list == null) {
            return;
        }

        String jsonPath = filePath.endsWith(".json") ? filePath : filePath + ".json";

        List<T> javaList = new ArrayList<>();
        list.resetIteration();
        while (list.hasNext()) {
            T item = list.next();
            if (item != null) {
                javaList.add(item);
            }
        }

        try (FileWriter writer = new FileWriter(jsonPath)) {
            GSON.toJson(javaList, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar JSON en " + jsonPath + ": " + e.getMessage());
        }
    }

    public static <T> SimpleList<T> loadListFromJson(String filePath, Class<T> clazz) {
        SimpleList<T> list = new SimpleList<>();
        if (filePath == null || filePath.isBlank()) {
            return list;
        }

        String jsonPath = filePath.endsWith(".json") ? filePath : filePath + ".json";
        File file = new File(jsonPath);
        if (!file.exists()) {
            return list;
        }

        try (FileReader reader = new FileReader(file)) {
            Type listType = TypeToken.getParameterized(ArrayList.class, clazz).getType();
            List<T> javaList = GSON.fromJson(reader, listType);

            if (javaList != null) {
                for (T item : javaList) {
                    if (item != null) {
                        list.add(item);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar JSON desde " + jsonPath + ": " + e.getMessage());
        }
        return list;
    }

    public static void saveList(String filePath, SimpleList<String> list) {
        saveListToJson(filePath, list);
    }

    public static SimpleList<String> loadList(String filePath) {
        return loadListFromJson(filePath, String.class);
    }

    public static void exportToCSV(String filePath, String header, SimpleList<String> rows) {
        if (filePath == null || filePath.isBlank() || rows == null) {
            return;
        }

        String csvPath = filePath.endsWith(".csv") ? filePath : filePath + ".csv";

        try (PrintWriter writer = new PrintWriter(new FileWriter(csvPath))) {
            if (header != null && !header.isBlank()) {
                writer.println(header);
            }
            rows.resetIteration();
            while (rows.hasNext()) {
                String row = rows.next();
                if (row != null) {
                    writer.println(row);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al generar reporte CSV en " + csvPath + ": " + e.getMessage());
        }
    }
}
