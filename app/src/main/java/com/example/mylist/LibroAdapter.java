package com.example.mylist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LibroAdapter extends RecyclerView.Adapter<LibroAdapter.LibroViewHolder> {
    private List<Libro> listaLibros;

    public LibroAdapter(List<Libro> listaLibros) {
        this.listaLibros = listaLibros;
    }

    @NonNull
    @Override
    public LibroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_libro, parent, false);
        return new LibroViewHolder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull LibroViewHolder holder, int position) {
        Libro libro = listaLibros.get(position);
        holder.bind(libro);
    }

    @Override
    public int getItemCount() {
        return listaLibros.size();
    }

    public class LibroViewHolder extends RecyclerView.ViewHolder {
        private TextView txtnombre, txtautor, txteditorial;
        private ImageView imagenId;
        public LibroViewHolder(@NonNull View itemView) {
            super(itemView);
            txtnombre = itemView.findViewById(R.id.tvNombre);
            txtautor = itemView.findViewById(R.id.tvAutor);
            txteditorial = itemView.findViewById(R.id.tvEditorial);
            imagenId = itemView.findViewById(R.id.imgLibro);
        }

        public void bind(Libro libro) {
            txtnombre.setText(libro.getNombre());
            txtautor.setText(libro.getAutor());
            txteditorial.setText(libro.getEditorial());
            imagenId.setImageResource(libro.getImagenId());
        }
    }
}
