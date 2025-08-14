package com.mesacompartilhada.mesa_compartilhada_android;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.mesacompartilhada.mesa_compartilhada_android.databinding.ActivityMainBinding;
import com.mesacompartilhada.mesa_compartilhada_android.ui.LoginPageActivity;
import com.mesacompartilhada.mesa_compartilhada_android.ui.RegisterPageActivity;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.buttonLoginPage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginPageActivity.class);
            startActivity(intent);
        });

        binding.buttonRegisterPage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterPageActivity.class);
            startActivity(intent);
        });

    }
}