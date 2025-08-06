package com.example.mylist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RecyclerLibrosActivity extends AppCompatActivity {

    RecyclerView recyclerLibros;
    LibroAdapter libritoAdapter;
    List<Libro> libritos;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_libros);

        libritos = new ArrayList<>();
        libritos.add(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "Hierba Mala", R.drawable.quijote));
        libritos.add(new Libro("Romeo y Julieta", "William Shakespiere", "La Hoguera", R.drawable.romeo));
        libritos.add(new Libro("La Odisea", "Homero", "Los Simpsons", R.drawable.odisea));
        libritos.add(new Libro("La Iliada", "Homero", "Los Simpsons", R.drawable.iliada));
        libritos.add(new Libro("Percy Jackson y El Ladron del Rayo", "Rick Riordan", "El Olimpo", R.drawable.percy));
        libritos.add(new Libro("Percy Jackson y El Mar de los Monstrous","Rick Riordan", "El Olimpo", R.drawable.percy2));

        recyclerLibros = findViewById(R.id.RecyclerLibros);
        recyclerLibros.setLayoutManager(new LinearLayoutManager(this));
        libritoAdapter = new LibroAdapter(libritos);
        recyclerLibros.setAdapter(libritoAdapter);
    }
}