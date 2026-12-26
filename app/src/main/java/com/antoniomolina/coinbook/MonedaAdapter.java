package com.antoniomolina.coinbook;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MonedaAdapter extends RecyclerView.Adapter<MonedaAdapter.ViewHolder> {
    private List<Moneda> listaMonedas = new ArrayList<>();

    public void actualizar(List<Moneda> monedas){
        listaMonedas.clear();
        listaMonedas.addAll(monedas);
        notifyDataSetChanged();
    }

    public void agregar(List<Moneda> listaMonedasAAgregar){
        listaMonedas.addAll(listaMonedasAAgregar);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MonedaAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_moneda, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MonedaAdapter.ViewHolder holder, int position) {
        holder.denominacionText.setText(listaMonedas.get(position).getDenominacion());
        Integer anioMoneda = listaMonedas.get(position).getAnio();
        holder.anioText.setText(anioMoneda != null ? String.valueOf(anioMoneda) : "Sin fecha");
        holder.paisText.setText(listaMonedas.get(position).getPais());
    }

    @Override
    public int getItemCount() {
        return listaMonedas.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder{
        private final TextView denominacionText;
        private final TextView anioText;
        private final TextView paisText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            denominacionText = itemView.findViewById(R.id.denominacion);
            anioText = itemView.findViewById(R.id.anio);
            paisText = itemView.findViewById(R.id.pais);
        }
    }

}
