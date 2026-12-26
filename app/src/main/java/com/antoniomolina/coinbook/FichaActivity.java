package com.antoniomolina.coinbook;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FichaActivity extends AppCompatActivity {

    private MonedasAPI api = ClienteAPI.obtenerApi();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_ficha);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Long id = getIntent().getLongExtra("id", -1);
        if(id == -1){
            finish();
            return;
        }
        api.obtenerMonedaEspecifica(id).enqueue(new Callback<Moneda>() {
            @Override
            public void onResponse(Call<Moneda> call, Response<Moneda> response) {
                if(response.body() != null && response.isSuccessful()){
                    mostrarMoneda(response.body());
                }
            }

            @Override
            public void onFailure(Call<Moneda> call, Throwable t) {
                Log.d("Monedas", "No se ha podido contactar a la API", t);
            }
        });
    }

    private void mostrarMoneda(Moneda moneda){

        TextView denominacionText = findViewById(R.id.denominacionMoneda);
        denominacionText.setText(moneda.getDenominacion());
        mostrarDato(R.id.descripcionMoneda, "Descripción", moneda.getDescripcion());
        mostrarDato(R.id.paisMoneda, "País", moneda.getPais());
        mostrarDato(R.id.anioMoneda, "Año", moneda.getAnio());
        mostrarDato(R.id.marcaAcunacionMoneda, "Marca de acuñación", moneda.getMarcaAcunacion());
        mostrarDato(R.id.emisorMoneda, "Emisor", moneda.getEmisor());
        mostrarDato(R.id.metalMoneda, "Metal", moneda.getMetal());
        mostrarDato(R.id.pesoMoneda, "Peso", conUnidad(moneda.getPesoG(), "g"));
        mostrarDato(R.id.diametroMoneda, "Diámetro", conUnidad(moneda.getDiametroMm(), "mm"));
        mostrarDato(R.id.cecaMoneda, "Ceca", moneda.getCeca());
    }
    private void mostrarDato(int idTexto, String etiqueta, Object valor) {
        TextView texto = findViewById(idTexto);
        if (valor == null) {
            texto.setVisibility(View.GONE);
        } else {
            texto.setVisibility(View.VISIBLE);
            texto.setText(etiqueta + ": " + valor);
        }
    }

    private String conUnidad(Double valor, String unidad) {
        if(valor == null){
            return null;
        }
        else{
            return String.format(Locale.getDefault(), "%.2f %s", valor, unidad);
        }
    }

}