package com.example.mylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class ListViewActivity extends AppCompatActivity {

    ListView ListaAnimal;
    String[] animales = {"Perro", "Gato", "Loro", "Elefante", "Tiburon", "Pato", "Pollo", "Lagarto", "Cocodrilo", "Armadillo", "Capiguara"};
    Button btnSiguiente;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);

        ListaAnimal = findViewById(R.id.Listaview);
        ArrayAdapter<String> animal = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, animales);
        ListaAnimal.setAdapter(animal);

        btnSiguiente = findViewById(R.id.btnIr);
        btnSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent lolo = new Intent(ListViewActivity.this, RecyclerViewActivity.class);
                startActivity(lolo);
            }
        });
    }
}