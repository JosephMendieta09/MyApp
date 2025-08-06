package com.example.mylist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>{
    public AnimalAdapter(List<Animal> listaAnimales) {
        this.listaAnimales = listaAnimales;
    }

    private List<Animal> listaAnimales;

    @NonNull
    @Override
    public AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_animal, parent, false);
        return new AnimalViewHolder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalViewHolder holder, int position) {
        Animal animal = listaAnimales.get(position);
        holder.bind(animal);
    }

    @Override
    public int getItemCount() {
        return listaAnimales.size();
    }

    public class AnimalViewHolder extends RecyclerView.ViewHolder{
        private TextView nombreT, especieT, colorT;

        public AnimalViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreT = itemView.findViewById(R.id.textNombre);
            especieT = itemView.findViewById(R.id.textEspecie);
            colorT = itemView.findViewById(R.id.textColor);
        }

        public void bind(Animal animal) {
            nombreT.setText("Nombre: " + animal.getNombre());
            especieT.setText("Especie: " + animal.getEspecie());
            colorT.setText("Color: " + animal.getColor());
        }
    }
}
