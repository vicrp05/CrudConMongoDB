package exportarDatosMongoDB;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import modelo.MongoDBConnection;
import org.bson.Document;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ImportarDatosMongoDB {

    public static void importarDatos(String nombreArchivo) {
        try {
            // Ruta del archivo JSON
            String ruta = "exportarDatosMongoDB/" + nombreArchivo;
            File archivo = new File(ruta);

            if (!archivo.exists()) {
                System.err.println("❌ Archivo no encontrado: " + ruta);
                return;
            }

            // Leer el archivo JSON
            StringBuilder contenido = new StringBuilder();
            try (FileReader reader = new FileReader(archivo)) {
                int ch;
                while ((ch = reader.read()) != -1) {
                    contenido.append((char) ch);
                }
            }

            // Convertir el contenido a un objeto JSON
            JSONObject dbJson = new JSONObject(contenido.toString());

            // Conectar a MongoDB
            MongoDBConnection.connect();
            MongoDatabase database = MongoDBConnection.getDatabase();
            if (database == null) {
                System.err.println("❌ No se pudo conectar a la base de datos.");
                return;
            }

            // Recorrer las colecciones y restaurar los datos
            for (String nombreColeccion : dbJson.keySet()) {
                MongoCollection<Document> collection = database.getCollection(nombreColeccion);
                JSONArray coleccionJson = dbJson.getJSONArray(nombreColeccion);

                // OPCIÓN 1: Eliminar todos los documentos antes de importar (Evita duplicados)
                // collection.deleteMany(new Document());

                for (int i = 0; i < coleccionJson.length(); i++) {
                    JSONObject jsonDoc = coleccionJson.getJSONObject(i);
                    Document doc = Document.parse(jsonDoc.toString());

                    // OPCIÓN 2: Verificar si el documento ya existe para evitar duplicados
                    // if (collection.find(new Document("_id", doc.get("_id"))).first() == null) {
                    //     collection.insertOne(doc);
                    // } else {
                    //     System.out.println("⚠️ Documento duplicado ignorado: " + doc.get("_id"));
                    // }

                    // OPCIÓN 3: Eliminar el campo "_id" para que MongoDB genere uno nuevo
                    doc.remove("_id");
                    collection.insertOne(doc);
                }
            }

            System.out.println("✅ Datos importados correctamente desde: " + ruta);

        } catch (IOException e) {
            System.err.println("❌ Error al leer el archivo: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("❌ Error al importar los datos: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ImportarDatosMongoDB.importarDatos("backup_mongodb.json");
    }
}
