package com.example.mylist;

public class Libro {
    private String nombre;
    private String autor;
    private String editorial;
    private int imagenId;

    public Libro(String nombre, String autor, String editorial, int imagenId) {
        this.nombre = nombre;
        this.autor = autor;
        this.editorial = editorial;
        this.imagenId = imagenId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public int getImagenId() {
        return imagenId;
    }
}
