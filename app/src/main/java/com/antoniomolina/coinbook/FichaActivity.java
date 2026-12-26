package com.antoniomolina.coinbook;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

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
        TextView denominacionTexto = findViewById(R.id.denominacionMoneda);
        TextView anioTexto = findViewById(R.id.anioMoneda);
        TextView emisorTexto = findViewById(R.id.emisorMoneda);
        TextView metalTexto = findViewById(R.id.metalMoneda);
        TextView pesoTexto = findViewById(R.id.pesoMoneda);
        TextView diametroTexto = findViewById(R.id.diametroMoneda);
        TextView cecaTexto = findViewById(R.id.cecaMoneda);

        denominacionTexto.setText(moneda.getDenominacion());
        Integer anioMoneda = moneda.getAnio();
        if(anioMoneda!=null){
            anioTexto.setText(String.valueOf(anioMoneda));
        }
        emisorTexto.setText(moneda.getEmisor());
        metalTexto.setText(moneda.getMetal());
        pesoTexto.setText(moneda.getPesoG()+"");
        diametroTexto.setText(moneda.getDiametroMm()+"");
        cecaTexto.setText(moneda.getCeca());

    }
}