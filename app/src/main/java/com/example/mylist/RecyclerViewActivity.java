package com.example.mylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewActivity extends AppCompatActivity {

    private RecyclerView recycleranimal;
    private AnimalAdapter animalAdapt;
    private List<Animal> listaAnimal;
    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        listaAnimal = new ArrayList<>();
        listaAnimal.add(new Animal("Garfield", "Gato", "Naranja"));
        listaAnimal.add(new Animal("Tayson", "Perro", "Negro"));
        listaAnimal.add(new Animal("Manfred", "Mamut", "Cafe"));
        listaAnimal.add(new Animal("Pato", "Pez Payaso", "Naranja y Blanco"));
        listaAnimal.add(new Animal("Lucas", "Pato", "Negro"));
        listaAnimal.add(new Animal("Bugs Bunny", "Conejo", "Plomo"));

        recycleranimal = findViewById(R.id.RecyclerVista);
        recycleranimal.setLayoutManager(new LinearLayoutManager(this));
        animalAdapt = new AnimalAdapter(listaAnimal);
        recycleranimal.setAdapter(animalAdapt);

        btnVolver = findViewById(R.id.btnVolver);
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent volv = new Intent(RecyclerViewActivity.this, MainActivity.class);
                startActivity(volv);
            }
        });
    }
}