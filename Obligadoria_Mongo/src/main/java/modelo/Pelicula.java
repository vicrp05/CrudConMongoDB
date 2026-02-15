package modelo;

import org.bson.Document;

public class Pelicula {
    private String titulo;
    private String director;
    private int anio;
    private String genero;

    public Pelicula(String titulo, String director, int anio, String genero) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo; }
    public String getDirector() {
        return director; }
    public int getAnio() {
        return anio; }
    public String getGenero() {
        return genero; }

    public Document toDocument() {
        return new Document("titulo", titulo.toLowerCase())
                .append("director", director.toLowerCase())
                .append("anio", anio)
                .append("genero", genero.toLowerCase());
    }
}