package ec.edu.espe.unistock.controller;

/**
 *
 * - @author Dennis Criollo, Leslye Cuichan, Francisco Demera, Byte & Fabric
 * Devs, @ESPE
 */
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import ec.edu.espe.unistock.model.Role;
import ec.edu.espe.unistock.model.User;
import ec.edu.espe.unistock.structure.FileHandler;
import ec.edu.espe.unistock.structure.MongoConnection;
import ec.edu.espe.unistock.structure.PasswordHasher;
import ec.edu.espe.unistock.structure.SimpleList;
import org.bson.Document;

public class UserController {

    private static final String FILE_PATH = "users.json";
    private static final String COLLECTION = "Usuario";

    private final SimpleList<User> users = new SimpleList<>();
    private final MongoCollection<Document> collection;

    public UserController() {
        this.collection = MongoConnection.getCollection(COLLECTION);
        if (collection != null) {
            loadFromMongo();
        } else {
            loadFromJson();
        }
        if (users.isEmpty()) {
            User admin = new User("admin", PasswordHasher.hash("admin123"), Role.ADMINISTRATOR);
            users.add(admin);
            persistNew(admin);
        }
        migratePlainPasswords();
    }

    /**
     * Convierte a hash las contraseñas que estaban guardadas en texto plano
     * (datos antiguos).
     */
    private void migratePlainPasswords() {
        SimpleList<User> migrated = new SimpleList<>();
        boolean changed = false;
        users.resetIteration();
        while (users.hasNext()) {
            User u = users.next();
            if (u.hasHashedPassword()) {
                migrated.add(u);
            } else {
                User hashed = new User(u.getUsername(), PasswordHasher.hash(u.getPassword()), u.getRole());
                migrated.add(hashed);
                changed = true;
                if (collection != null) {
                    collection.updateOne(Filters.eq("username", u.getUsername()),
                            Updates.set("password", hashed.getPassword()));
                }
            }
        }
        if (!changed) {
            return;
        }
        users.clear();
        migrated.resetIteration();
        while (migrated.hasNext()) {
            users.add(migrated.next());
        }
        if (collection == null) {
            saveJson();
        }
    }

    public boolean isUsingMongo() {
        return collection != null;
    }

    public void registerUser(String username, String password, Role role) {
        if (findByUsername(username) != null) {
            throw new IllegalArgumentException("El usuario ya existe.");
        }
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres.");
        }
        User user = new User(username, PasswordHasher.hash(password), role);
        users.add(user);
        try {
            persistNew(user);
        } catch (RuntimeException ex) {
            users.remove(user);
            throw ex;
        }
    }

    public boolean remove(String username) {
        User user = findByUsername(username);
        if (user == null) {
            return false;
        }
        if (collection != null) {
            collection.deleteOne(Filters.eq("username", user.getUsername()));
        }
        users.remove(user);
        if (collection == null) {
            saveJson();
        }
        return true;
    }

    public User authenticate(String username, String password) {
        users.resetIteration();
        while (users.hasNext()) {
            User user = users.next();
            if (user.matchesCredentials(username, password)) {
                return user;
            }
        }
        return null;
    }

    public User findByUsername(String username) {
        users.resetIteration();
        while (users.hasNext()) {
            User user = users.next();
            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }

    public SimpleList<User> getUsers() {
        return users;
    }

    public void exportReportCSV(String filePath) {
        String header = "Usuario,Rol";
        SimpleList<String> rows = new SimpleList<>();

        users.resetIteration();
        while (users.hasNext()) {
            User u = users.next();
            rows.add(String.format("%s,%s", u.getUsername(), u.getRole()));
        }

        FileHandler.exportToCSV(filePath, header, rows);
    }

    private void persistNew(User user) {
        if (collection != null) {
            collection.insertOne(new Document("username", user.getUsername())
                    .append("password", user.getPassword())
                    .append("role", user.getRole().name()));
        } else {
            saveJson();
        }
    }

    private void saveJson() {
        FileHandler.saveListToJson(FILE_PATH, users);
    }

    private void loadFromJson() {
        SimpleList<User> loaded = FileHandler.loadListFromJson(FILE_PATH, User.class);
        if (loaded == null) {
            return;
        }
        loaded.resetIteration();
        while (loaded.hasNext()) {
            users.add(loaded.next());
        }
    }

    private void loadFromMongo() {
        for (Document doc : collection.find()) {
            try {
                String username = firstString(doc, "username", "usuario", "user");
                String password = firstString(doc, "password", "contrasena", "contraseña", "clave");
                String roleText = firstString(doc, "role", "rol");
                Role role = parseRole(roleText);
                if (username != null && password != null && findByUsername(username) == null) {
                    users.add(new User(username, password, role));
                }
            } catch (IllegalArgumentException ex) {
                System.err.println("Usuario ignorado: " + ex.getMessage());
            }
        }
    }

    private static String firstString(Document doc, String... keys) {
        for (String key : keys) {
            Object value = doc.get(key);
            if (value != null) {
                return value.toString();
            }
        }
        return null;
    }

    private static Role parseRole(String text) {
        if (text == null) {
            return Role.CUSTOMER;
        }
        for (Role r : Role.values()) {
            if (r.name().equalsIgnoreCase(text.trim()) || r.getLabel().equalsIgnoreCase(text.trim())) {
                return r;
            }
        }
        return Role.CUSTOMER;
    }
}
