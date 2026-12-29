package com.antoniomolina.coinbook;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface MonedasAPI {
    @GET("/api/v1/monedas")
    Call<Pagina> obtenerMonedas(@Query("pagina") int pagina, @Query("q") String texto, @Query("pais") String pais, @Query("metal") String metal);

    @GET("/api/v1/monedas/{id}")
    Call<Moneda> obtenerMonedaEspecifica(@Path("id") long id);

    @GET("/api/v1/filtros")
    Call<Filtros> obtenerFiltros();

}
