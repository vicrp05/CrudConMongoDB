package modelo;
import com.mongodb.client.*;
import org.bson.Document;
import java.util.*;

public class MongoDBConnection {

        private static final String URI = "mongodb://localhost:27017";
        private static final String DATABASE_NAME = "videoClubBD";
        private static MongoClient mongoClient;
        private static MongoDatabase database;

    public static void connect() {
            mongoClient = MongoClients.create(URI);
            database = mongoClient.getDatabase(DATABASE_NAME);
            System.out.println("Conectado a MongoDB");
    }

    public static MongoDatabase getDatabase() {
             return database;
    }

    public static void close() {
            if (mongoClient != null) {
                mongoClient.close();
                System.out.println("Conexión cerrada");
        }
    }
}