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

public class MainActivity extends AppCompatActivity {

    Button btnRecycler, btnList, btnListaLibros, btnRecyclerLibros;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnList = findViewById(R.id.btnListView);
        btnList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent lista = new Intent(MainActivity.this, ListViewActivity.class);
                startActivity(lista);
            }
        });

        btnRecycler = findViewById(R.id.btnRecyclerView);
        btnRecycler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent recicla = new Intent(MainActivity.this, RecyclerViewActivity.class);
                startActivity(recicla);
            }
        });

        btnListaLibros = findViewById(R.id.btnListlibro);
        btnListaLibros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent libro = new Intent(MainActivity.this, ListaLibrosActivity.class);
                startActivity(libro);
            }
        });

        btnRecyclerLibros = findViewById(R.id.btnRecyclerLibro);
        btnRecyclerLibros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent reciclo = new Intent(MainActivity.this, RecyclerLibrosActivity.class);
                startActivity(reciclo);
            }
        });
    }
}