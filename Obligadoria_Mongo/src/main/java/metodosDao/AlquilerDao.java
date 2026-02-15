package metodosDao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import modelo.Alquiler;
import modelo.MongoDBConnection;
import org.bson.Document;

public class AlquilerDao {
    private MongoCollection<Document> coleccionAlquileres;

    public AlquilerDao() {
        MongoDatabase database = MongoDBConnection.getDatabase();
        this.coleccionAlquileres = database.getCollection("alquileres");
    }

    public void alquilarPelicula(Alquiler alquiler) {
        Document documento = alquiler.toDocument();
        coleccionAlquileres.insertOne(documento);
    }

    public boolean devolverPelicula(String email, String tituloPelicula) {
        Document filtro = new Document("email", email.toLowerCase())
                .append("tituloPelicula", tituloPelicula.toLowerCase());

        if (coleccionAlquileres.find(filtro).first() != null) {
            coleccionAlquileres.deleteOne(filtro);
            return true;
        }
        return false;
    }
}
