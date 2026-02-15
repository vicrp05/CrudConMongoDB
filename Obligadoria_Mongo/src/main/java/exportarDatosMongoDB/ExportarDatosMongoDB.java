package exportarDatosMongoDB;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import modelo.MongoDBConnection;
import org.bson.Document;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ExportarDatosMongoDB {

    public static void exportarDatos(String nombreArchivo) {
        try {
            // Ruta dentro del proyecto (carpeta en la raíz del proyecto)
            String ruta = "exportarDatosMongoDB/" + nombreArchivo;

            // Crear la carpeta si no existe
            File carpeta = new File("exportarDatosMongoDB");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }

            // Conectar a MongoDB
            MongoDBConnection.connect();
            MongoDatabase database = MongoDBConnection.getDatabase();
            if (database == null) {
                System.err.println("❌ No se pudo conectar a la base de datos.");
                return;
            }

            // Crear un objeto JSON principal
            JSONObject dbJson = new JSONObject();

            // Obtener todas las colecciones
            for (String nombreColeccion : database.listCollectionNames()) {
                MongoCollection<Document> collection = database.getCollection(nombreColeccion);
                FindIterable<Document> documentos = collection.find();

                // Convertir documentos a JSON
                JSONArray coleccionJson = new JSONArray();
                for (Document doc : documentos) {
                    coleccionJson.put(new JSONObject(doc.toJson()));
                }

                // Agregar la colección al objeto principal
                dbJson.put(nombreColeccion, coleccionJson);
            }

            // Guardar el JSON en un archivo
            try (FileWriter file = new FileWriter(ruta)) {
                file.write(dbJson.toString(4)); // 4 espacios de indentación
                System.out.println("✅ Datos exportados exitosamente a: " + new File(ruta).getAbsolutePath());
            }

        } catch (IOException e) {
            System.err.println("❌ Error al guardar el archivo: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error al exportar los datos: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        ExportarDatosMongoDB.exportarDatos("backup_mongodb.json");
    }
}