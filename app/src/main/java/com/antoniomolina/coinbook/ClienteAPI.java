package com.antoniomolina.coinbook;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ClienteAPI {
    private static Retrofit retrofit = new Retrofit.Builder().baseUrl("http://10.0.2.2:8080").addConverterFactory(GsonConverterFactory.create()).build();
    public static MonedasAPI obtenerApi(){
        MonedasAPI api = retrofit.create(MonedasAPI.class);
        return api;
    }
}
