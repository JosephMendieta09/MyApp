package com.example.mylist;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListaLibrosActivity extends AppCompatActivity {

    ListView lista;
    String[] libros = {"Don Quijote", "Crepusculo", "Romeo y Julieta", "Percy Jackson", "La Odisea", "La Iliada", "Sangre de Campeón",
    "Soy Leyenda", "Mama Mia", "Harry Potter", "El Señor de los Anillos"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_libros);

        lista = findViewById(R.id.listalibros);
        ArrayAdapter<String> librillos = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, libros);
        lista.setAdapter(librillos);

    }
}