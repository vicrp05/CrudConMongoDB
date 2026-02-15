package metodosDao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.FindIterable;
import modelo.Cliente;
import modelo.MongoDBConnection;
import org.bson.Document;

import java.util.Scanner;

public class ClienteDao {
    private MongoCollection<Document> collection;
    private Scanner scanner;

    public ClienteDao() {
        this.collection = MongoDBConnection.getDatabase().getCollection("clientes");
        this.scanner = new Scanner(System.in);
    }

    public boolean registrarCliente(Cliente cliente) {
        Document query = new Document("email", cliente.getEmail().toLowerCase());
        Document existingClient = collection.find(query).first();

        if (existingClient != null) {
            System.out.println("El cliente con el email '" + cliente.getEmail() + "' ya está registrado.");
            return false;
        }
        collection.insertOne(cliente.toDocument());
        System.out.println("Cliente registrado con éxito: " + cliente.getNombre());
        return true;
    }

    public void listarClientes() {
        FindIterable<Document> clientes = collection.find();
        for (Document doc : clientes) {
            System.out.println("Nombre: " + doc.getString("nombre") + ", Email: " + doc.getString("email") + ", Teléfono: " + doc.getString("telefono"));
        }
    }

    public void buscarPorEmail() {
        System.out.print("Ingrese el email del cliente a buscar: ");
        String email = scanner.nextLine().trim().toLowerCase();

        Document query = new Document("email", email);
        Document cliente = collection.find(query).first();

        if (cliente != null) {
            System.out.println("Cliente encontrado: " + cliente.toJson());
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    public void modificarCliente() {
        System.out.print("Ingrese el email del cliente que desea modificar: ");
        String email = scanner.nextLine().trim().toLowerCase();

        Document query = new Document("email", email);
        Document clienteExistente = collection.find(query).first();

        if (clienteExistente != null) {
            System.out.print("Ingrese el nuevo nombre del cliente (dejar en blanco para no cambiar): ");
            String nuevoNombre = scanner.nextLine().trim();
            System.out.print("Ingrese el nuevo email del cliente (dejar en blanco para no cambiar): ");
            String nuevoEmail = scanner.nextLine().trim().toLowerCase();
            System.out.print("Ingrese el nuevo teléfono del cliente (dejar en blanco para no cambiar): ");
            String nuevoTelefono = scanner.nextLine().trim();

            Document cambios = new Document();
            if (!nuevoNombre.isEmpty()) {
                cambios.append("nombre", nuevoNombre);
            }
            if (!nuevoEmail.isEmpty()) {
                cambios.append("email", nuevoEmail);
            }
            if (!nuevoTelefono.isEmpty()) {
                cambios.append("telefono", nuevoTelefono);
            }

            if (!cambios.isEmpty()) {
                Document update = new Document("$set", cambios);
                collection.updateOne(query, update);
                System.out.println("Cliente actualizado con éxito.");
            } else {
                System.out.println("No se realizaron cambios.");
            }
        } else {
            System.out.println("No se encontró un cliente con el email: " + email);
        }
    }
    public void eliminarCliente() {
        System.out.print("Ingrese el email del cliente que desea eliminar: ");
        String email = scanner.nextLine().trim().toLowerCase();

        Document query = new Document("email", email);
        if (collection.deleteOne(query).getDeletedCount() > 0) {
            System.out.println("Cliente eliminado: " + email);
        } else {
            System.out.println("No se encontró un cliente con el email: " + email);
        }
    }
}
