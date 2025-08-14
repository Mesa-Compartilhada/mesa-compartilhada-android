package com.mesacompartilhada.mesa_compartilhada_android.data.network;

import com.mesacompartilhada.mesa_compartilhada_android.data.network.api.EmpresaApi;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    private static final String API_URL = "http://10.0.2.0:8080/apimc/";
    private static Retrofit retrofit = null;
    private static EmpresaApi empresaApi;

    public static Retrofit getRetroFit() {
        if(retrofit == null) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(API_URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

    public static EmpresaApi getEmpresaApi() {
        if(empresaApi == null) {
            empresaApi = getRetroFit().create(EmpresaApi.class);
        }
        return empresaApi;
    }
}
