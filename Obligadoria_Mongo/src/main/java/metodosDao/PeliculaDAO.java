package metodosDao;
import com.mongodb.client.MongoCollection;
import modelo.MongoDBConnection;
import modelo.Pelicula;
import org.bson.Document;

public class PeliculaDAO {
    private MongoCollection<Document> collection;

    public PeliculaDAO() {
        this.collection = MongoDBConnection.getDatabase().getCollection("peliculas");
    }

    public void insertarPelicula(Pelicula pelicula) {
        Document query = new Document("titulo", pelicula.getTitulo().toLowerCase());
        if (collection.find(query).first() != null) {
            System.out.println("La película '" + pelicula.getTitulo() + "' ya existe en la base de datos.");
        } else {
            collection.insertOne(pelicula.toDocument());
            System.out.println("Película insertada: " + pelicula.getTitulo());
        }
    }

    public void listarPeliculas() {
        if (collection.countDocuments() == 0) {
            System.out.println("No hay películas registradas en el videoclub.");
        } else {
            System.out.println("Lista de películas:");
            for (Document doc : collection.find()) {
                System.out.println(doc.toJson());
            }
        }
    }

    public void buscarPorTitulo(String titulo) {
        Document pelicula = collection.find(new Document("titulo", titulo.toLowerCase())).first();
        if (pelicula != null) {
            System.out.println("Película encontrada: " + pelicula.toJson());
        } else {
            System.out.println("Película no encontrada");
        }
    }

    public void modificarPelicula(String titulo, Pelicula nuevaPelicula) {
        Document query = new Document("titulo", titulo.toLowerCase());
        if (collection.find(query).first() != null) {
            collection.updateOne(query, new Document("$set", nuevaPelicula.toDocument()));
            System.out.println("Película modificada con éxito: " + nuevaPelicula.getTitulo());
        } else {
            System.out.println("No se encontró una película con el título: " + titulo);
        }
    }

    public void eliminarPelicula(String titulo) {
        if (collection.deleteOne(new Document("titulo", titulo.toLowerCase())).getDeletedCount() > 0) {
            System.out.println("Película eliminada: " + titulo);
        } else {
            System.out.println("No se encontró la película: " + titulo);
        }
    }

    public void listarPorDirector(String director) {
        Document query = new Document("director", director.toLowerCase());
        if (collection.find(query).first() != null) {
            for (Document doc : collection.find(query)) {
                System.out.println(doc.toJson());
            }
        } else {
            System.out.println("No se encontraron películas dirigidas por: " + director);
        }
    }

    public void listarPorGenero(String genero) {
        Document query = new Document("genero", genero.toLowerCase());
        if (collection.find(query).first() != null) {
            for (Document doc : collection.find(query)) {
                System.out.println(doc.toJson());
            }
        } else {
            System.out.println("No se encontraron películas del género: " + genero);
        }
    }

    public void listarPorAnio(int anio) {
        Document query = new Document("anio", anio);
        if (collection.find(query).first() != null) {
            for (Document doc : collection.find(query)) {
                System.out.println(doc.toJson());
            }
        } else {
            System.out.println("No se encontraron películas del año: " + anio);
        }
    }

    public boolean existePelicula(String titulo) {
        Document filtro = new Document("titulo", titulo.toLowerCase());
        return collection.find(filtro).first() != null;
    }
}