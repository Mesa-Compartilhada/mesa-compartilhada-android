package com.mesacompartilhada.mesa_compartilhada_android.ui;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mesacompartilhada.mesa_compartilhada_android.R;
import com.mesacompartilhada.mesa_compartilhada_android.databinding.ActivityRegisterPageBinding;

public class RegisterPageActivity extends AppCompatActivity {

    private ActivityRegisterPageBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterPageBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
    }
}