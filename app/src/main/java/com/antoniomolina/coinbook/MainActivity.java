package com.antoniomolina.coinbook;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SearchView;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private MonedasAPI api = ClienteAPI.obtenerApi();
    private MonedaAdapter adaptadorMonedas;
    private String busqueda = null;
    private Spinner spinnerPais;
    private Spinner spinnerMetal;
    private int paginaActual = 0;
    private int totalPaginas = 1;
    private boolean cargando = false;

    private String pais = null;
    private String metal = null;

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

        this.spinnerPais = findViewById(R.id.filtroPais);
        this.spinnerMetal = findViewById(R.id.filtroMetal);


        RecyclerView vistaMonedas = findViewById(R.id.lista);
        LinearLayoutManager manager = new LinearLayoutManager(MainActivity.this);
        vistaMonedas.setLayoutManager(manager);
        adaptadorMonedas = new MonedaAdapter(moneda ->{
            Intent intent = new Intent(this, FichaActivity.class);
            intent.putExtra("id", moneda.getId());
            startActivity(intent);

        });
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
        SearchView campoBusqueda = findViewById(R.id.buscador);
        campoBusqueda.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextChange(String newText) {
                if(newText.isEmpty()){
                    busqueda = null;
                    cargarPagina(0);
                }
                return false;
            }

            @Override
            public boolean onQueryTextSubmit(String query) {
                busqueda = query;
                cargarPagina(0);
                return false;
            }
        });

        spinnerPais.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position == 0){
                    pais=null;

                }
                else{
                    pais=parent.getItemAtPosition(position).toString();
                }
                cargarPagina(0);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spinnerMetal.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position == 0){
                    metal=null;

                }
                else{
                    metal=parent.getItemAtPosition(position).toString();
                }
                cargarPagina(0);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        cargarPagina(0);
        cargarFiltros();



    }

    private void cargarFiltros(){
        api.obtenerFiltros().enqueue(new Callback<Filtros>() {
            @Override
            public void onResponse(Call<Filtros> call, Response<Filtros> response) {
                if(response.isSuccessful() && response.body()!=null){
                    List<String> listaPaises = new ArrayList<>();
                    listaPaises.add("Todos los paises");
                    listaPaises.addAll(response.body().paises);
                    ArrayAdapter<String> adaptadorPaises = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_spinner_item, listaPaises);
                    adaptadorPaises.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerPais.setAdapter(adaptadorPaises);

                    List<String> listaMetales = new ArrayList<>();
                    listaMetales.add("Todos los metales");
                    listaMetales.addAll(response.body().metales);
                    ArrayAdapter<String> adaptadorMetales = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_spinner_item, listaMetales);
                    adaptadorMetales.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerMetal.setAdapter(adaptadorMetales);
                }
            }

            @Override
            public void onFailure(Call<Filtros> call, Throwable t) {
                Log.d("Monedas", "No se ha podido contactar a la API", t);
            }
        });
    }

    private void cargarPagina(int pagina){
        cargando = true;
            api.obtenerMonedas(pagina, busqueda, pais, metal).enqueue(new Callback<Pagina>() {
                @Override
                public void onResponse(Call<Pagina> call, Response<Pagina> response) {
                    cargando = false;
                    if(response.isSuccessful() && response.body() != null){
                        Log.d("Monedas", "Han llegado " + response.body().contenido.size() + " monedas de la API");
                        if(pagina == 0){
                            adaptadorMonedas.actualizar(response.body().contenido);
                        }
                        else{
                            adaptadorMonedas.agregar(response.body().contenido);
                        }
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