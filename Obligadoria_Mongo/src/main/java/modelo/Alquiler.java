package modelo;

import org.bson.Document;

import java.util.Date;

public class Alquiler {
    private String nombre;
    private String email;
    private String telefono;
    private String tituloPelicula;
    private Date fechaAlquiler;

    public Alquiler(String nombre, String email, String telefono, String tituloPelicula, Date fechaAlquiler) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.tituloPelicula = tituloPelicula;
        this.fechaAlquiler = fechaAlquiler;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getTituloPelicula() {
        return tituloPelicula;
    }

    public Date getFechaAlquiler() {
        return fechaAlquiler;
    }

    public Document toDocument() {
        return new Document("nombre", nombre.toLowerCase())
                .append("email", email.toLowerCase())
                .append("telefono", telefono)
                .append("tituloPelicula", tituloPelicula.toLowerCase())
                .append("fechaAlquiler", fechaAlquiler);
    }
}
