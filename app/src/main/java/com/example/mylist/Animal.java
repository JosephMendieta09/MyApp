package com.example.mylist;

public class Animal {
    private String nombre;
    private String especie;
    private String color;

    public Animal(String nombre, String especie, String color) {
        this.nombre = nombre;
        this.especie = especie;
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getColor() {
        return color;
    }
}
