/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.unistock.utils;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import org.bson.Document;

public final class MongoConnection {

    private static final String DB_NAME = "Unistock";
    private static final String ENV_VAR = "UNISTOCK_MONGO_URI";
    private static final String CONFIG_FILE = "mongo.properties";

    private static MongoClient client;
    private static MongoDatabase database;
    private static boolean attempted;

    private MongoConnection() {
    }

    public static synchronized MongoDatabase getDatabase() {
        if (attempted) {
            return database;
        }
        attempted = true;

        String uri = readUri();
        if (uri == null) {
            System.err.println("MongoDB: no se encontro la configuracion. Se usara modo local (JSON).");
            return null;
        }
        try {
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(uri))
                    .applyToClusterSettings(b -> b.serverSelectionTimeout(5, TimeUnit.SECONDS))
                    .build();
            client = MongoClients.create(settings);
            MongoDatabase db = client.getDatabase(DB_NAME);
            db.runCommand(new Document("ping", 1));
            database = db;
        } catch (Exception e) {
            System.err.println("MongoDB: no se pudo conectar (" + e.getMessage() + "). Se usara modo local (JSON).");
            close();
        }
        return database;
    }

    public static MongoCollection<Document> getCollection(String name) {
        MongoDatabase db = getDatabase();
        return db == null ? null : db.getCollection(name);
    }

    public static synchronized void close() {
        if (client != null) {
            client.close();
            client = null;
        }
        database = null;
    }

private static String readUri() {
        String env = System.getenv(ENV_VAR);
        if (env != null && !env.isBlank()) {
            return env.trim();
        }
        Properties props = new Properties();
        File file = new File(CONFIG_FILE);
        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                props.load(reader);
            } catch (IOException ignored) {
            }
        } else {
            try (var in = MongoConnection.class.getResourceAsStream("/" + CONFIG_FILE)) {
                if (in != null) {
                    props.load(in);
                }
            } catch (IOException ignored) {
            }
        }
        String uri = props.getProperty("uri");
        return (uri == null || uri.isBlank()) ? null : uri.trim();
    }
}