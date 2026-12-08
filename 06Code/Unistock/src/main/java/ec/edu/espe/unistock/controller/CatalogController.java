package ec.edu.espe.unistock.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import ec.edu.espe.unistock.structure.FileHandler;
import ec.edu.espe.unistock.structure.MongoConnection;
import ec.edu.espe.unistock.structure.SimpleList;
import java.util.regex.Pattern;
import org.bson.Document;

/**
 *
 * @author Leslye Cuichan, Byte & Fabric Devs, @ESPE
 */
public class CatalogController {

    private SimpleList<String> brands;
    private SimpleList<String> types;
    private SimpleList<String> schools;
    private SimpleList<String> sizes;

    public CatalogController() {
        brands = loadCategory(0);
        types = loadCategory(1);
        schools = loadCategory(2);
        sizes = loadCategory(3);
    }

    private SimpleList<String> loadCategory(int index) {
        String colName = getCollectionName(index);
        String fieldName = getFieldName(index);
        String localFile = getFileName(index);

        MongoCollection<Document> col = MongoConnection.getCollection(colName);
        if (col != null) {
            SimpleList<String> cloudList = new SimpleList<>();
            for (Document doc : col.find()) {
                String val = doc.getString(fieldName);
                if (val == null) {
                    val = doc.getString("name");
                }
                if (val != null && !val.isBlank()) {
                    cloudList.add(val);
                }
            }
            FileHandler.saveList(localFile, cloudList);
            return cloudList;
        }
        return FileHandler.loadList(localFile);
    }

    public SimpleList<String> getByIndex(int index) {
        return switch (index) {
            case 0 ->
                brands;
            case 1 ->
                types;
            case 2 ->
                schools;
            case 3 ->
                sizes;
            default ->
                new SimpleList<>();
        };
    }

    public boolean addByIndex(int index, String rawValue) {
        if (rawValue == null || rawValue.trim().isEmpty()) {
            return false;
        }
        String value = (index == 3) ? rawValue.trim().toUpperCase() : rawValue.trim();
        SimpleList<String> list = getByIndex(index);

        if (exists(list, value)) {
            return false;
        }

        list.add(value);
        FileHandler.saveList(getFileName(index), list);

        MongoCollection<Document> col = MongoConnection.getCollection(getCollectionName(index));
        if (col != null) {
            col.insertOne(new Document(getFieldName(index), value));
        }
        return true;
    }

    public boolean removeByIndex(int index, String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        SimpleList<String> updated = removeFromList(getByIndex(index), value);
        setByIndex(index, updated);
        FileHandler.saveList(getFileName(index), updated);

        MongoCollection<Document> col = MongoConnection.getCollection(getCollectionName(index));
        if (col != null) {
            Pattern pattern = Pattern.compile("^" + Pattern.quote(value.trim()) + "$", Pattern.CASE_INSENSITIVE);
            col.deleteOne(Filters.or(
                    Filters.regex(getFieldName(index), pattern),
                    Filters.regex("name", pattern)
            ));
        }
        return true;
    }

    private boolean exists(SimpleList<String> list, String target) {
        list.resetIteration();
        while (list.hasNext()) {
            if (list.next().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    private SimpleList<String> removeFromList(SimpleList<String> original, String target) {
        SimpleList<String> result = new SimpleList<>();
        original.resetIteration();
        while (original.hasNext()) {
            String item = original.next();
            if (!item.equalsIgnoreCase(target.trim())) {
                result.add(item);
            }
        }
        return result;
    }

    private void setByIndex(int index, SimpleList<String> list) {
        switch (index) {
            case 0 ->
                brands = list;
            case 1 ->
                types = list;
            case 2 ->
                schools = list;
            case 3 ->
                sizes = list;
        }
    }

    private String getCollectionName(int index) {
        return switch (index) {
            case 0 ->
                "brands";
            case 1 ->
                "types";
            case 2 ->
                "schools";
            case 3 ->
                "sizes";
            default ->
                "brands";
        };
    }

    private String getFieldName(int index) {
        return switch (index) {
            case 0 ->
                "name";
            case 1 ->
                "name";
            case 2 ->
                "name";
            case 3 ->
                "name";
            default ->
                "name";
        };
    }

    private String getFileName(int index) {
        return switch (index) {
            case 0 ->
                "brands.json";
            case 1 ->
                "types.json";
            case 2 ->
                "schools.json";
            case 3 ->
                "sizes.json";
            default ->
                "brands.json";
        };
    }
}
