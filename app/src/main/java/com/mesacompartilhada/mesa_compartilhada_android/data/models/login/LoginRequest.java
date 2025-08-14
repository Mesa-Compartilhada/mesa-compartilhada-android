package com.mesacompartilhada.mesa_compartilhada_android.data.models.login;

public class LoginRequest {
    private String email;
    private String senha;

    public LoginRequest(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }
}
