package modelo;
import org.bson.Document;

public class Cliente {
    private String nombre;
    private String email;
    private String telefono;

    public Cliente(String nombre, String email, String telefono) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre; }
    public String getEmail() {
        return email; }
    public String getTelefono() {
        return telefono; }

    public Document toDocument() {
        return new Document("nombre", nombre.toLowerCase())
                .append("email", email.toLowerCase())
                .append("telefono", telefono);
    }
}
