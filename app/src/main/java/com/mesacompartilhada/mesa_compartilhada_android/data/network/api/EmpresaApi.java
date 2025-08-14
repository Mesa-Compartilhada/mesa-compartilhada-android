package com.mesacompartilhada.mesa_compartilhada_android.data.network.api;

import com.mesacompartilhada.mesa_compartilhada_android.data.models.login.LoginRequest;
import com.mesacompartilhada.mesa_compartilhada_android.data.models.login.LoginResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface EmpresaApi {

    @POST("empresa/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

}
