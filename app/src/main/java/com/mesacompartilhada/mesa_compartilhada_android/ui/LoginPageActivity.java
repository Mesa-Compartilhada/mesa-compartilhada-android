package com.mesacompartilhada.mesa_compartilhada_android.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mesacompartilhada.mesa_compartilhada_android.R;
import com.mesacompartilhada.mesa_compartilhada_android.data.models.login.LoginRequest;
import com.mesacompartilhada.mesa_compartilhada_android.data.models.login.LoginResponse;
import com.mesacompartilhada.mesa_compartilhada_android.data.network.ApiClient;
import com.mesacompartilhada.mesa_compartilhada_android.databinding.ActivityLoginFormBinding;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginPageActivity extends AppCompatActivity {

    private ActivityLoginFormBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginFormBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());

        ApiClient.getEmpresaApi().login(new LoginRequest("doadoraa@gmail.com", "123123123"))
                .enqueue(new Callback<LoginResponse>() {
                    @Override
                    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                        if(response.isSuccessful() && response.body() != null) {
                            String token = response.body().getToken();
                            Toast.makeText(LoginPageActivity.this, "Acessando: " + token, Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(LoginPageActivity.this, "Falha", Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<LoginResponse> call, Throwable t) {
                        Toast.makeText(LoginPageActivity.this, "Falha: " + t.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }
}