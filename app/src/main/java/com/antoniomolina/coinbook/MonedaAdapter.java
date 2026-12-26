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
    private AlPulsar alPulsar;

    public MonedaAdapter(AlPulsar alPulsar){
        this.alPulsar = alPulsar;
    }


    public void actualizar(List<Moneda> monedas){
        listaMonedas.clear();
        listaMonedas.addAll(monedas);
        notifyDataSetChanged();
    }

    public void agregar(List<Moneda> listaMonedasAAgregar){
        int inicio = listaMonedas.size();
        listaMonedas.addAll(listaMonedasAAgregar);
        notifyItemRangeInserted(inicio, listaMonedasAAgregar.size());
    }

    @NonNull
    @Override
    public MonedaAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_moneda, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MonedaAdapter.ViewHolder holder, int position) {

        Moneda moneda = listaMonedas.get(position);
        holder.denominacionText.setText(moneda.getDenominacion());
        Integer anioMoneda = moneda.getAnio();
        holder.anioText.setText(anioMoneda != null ? String.valueOf(anioMoneda) : "Sin fecha");
        holder.paisText.setText(moneda.getPais());
        String marcaAcunacion = moneda.getMarcaAcunacion();
        if(marcaAcunacion == null){
            holder.marcaAcunacionText.setVisibility(View.GONE);
        }
        else{
            holder.marcaAcunacionText.setVisibility(View.VISIBLE);
            holder.marcaAcunacionText.setText(marcaAcunacion);
        }

        holder.itemView.setOnClickListener(v->alPulsar.pulsado(moneda));
    }

    @Override
    public int getItemCount() {
        return listaMonedas.size();
    }

    public interface AlPulsar{
        void pulsado(Moneda moneda);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        private final TextView denominacionText;
        private final TextView anioText;
        private final TextView paisText;
        private final TextView marcaAcunacionText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            denominacionText = itemView.findViewById(R.id.denominacion);
            anioText = itemView.findViewById(R.id.anio);
            paisText = itemView.findViewById(R.id.pais);
            marcaAcunacionText = itemView.findViewById(R.id.marcaAcunacion);
        }
    }

}
