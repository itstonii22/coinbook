package com.antoniomolina.coinbook;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {


    private Retrofit retrofit = new Retrofit.Builder().baseUrl("http://10.0.2.2:8080").addConverterFactory(GsonConverterFactory.create()).build();
    private MonedasAPI api = retrofit.create(MonedasAPI.class);
    private MonedaAdapter adaptadorMonedas;

    private int paginaActual = 0;
    private int totalPaginas = 1;
    private boolean cargando = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        RecyclerView vistaMonedas = findViewById(R.id.lista);
        LinearLayoutManager manager = new LinearLayoutManager(MainActivity.this);
        vistaMonedas.setLayoutManager(manager);
        adaptadorMonedas = new MonedaAdapter();
        vistaMonedas.setAdapter(adaptadorMonedas);
        vistaMonedas.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override

            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                int ultimaVisible = manager.findLastVisibleItemPosition();
                int cuantasHay = adaptadorMonedas.getItemCount();
                if(!cargando && paginaActual + 1 < totalPaginas && ultimaVisible >= cuantasHay-5) {
                    cargarPagina(paginaActual+1);
                }

            }
        });
        cargarPagina(0);



    }

    private void cargarPagina(int pagina){
        cargando = true;
            api.obtenerMonedas(pagina).enqueue(new Callback<Pagina>() {
                @Override
                public void onResponse(Call<Pagina> call, Response<Pagina> response) {
                    cargando = false;
                    if(response.isSuccessful() && response.body() != null){
                        Log.d("Monedas", "Han llegado " + response.body().contenido.size() + " monedas de la API");
                        adaptadorMonedas.agregar(response.body().contenido);
                        paginaActual = pagina;
                        totalPaginas = response.body().totalPaginas;
                    }
                }
                @Override
                public void onFailure(Call<Pagina> call, Throwable t) {
                    Log.d("Monedas", "No se ha podido contactar a la API", t);
                    cargando = false;
                }
            });
    }
}