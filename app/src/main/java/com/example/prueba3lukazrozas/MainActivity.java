package com.example.prueba3lukazrozas;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inicializar Firebase
        FirebaseApp.initializeApp(this);

        // 2. Crear un Hilo o usar un Handler para la espera de 5 segundos
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(MainActivity.this, ListarActivity.class);
            startActivity(intent);
            finish(); // Opcional: cerrar la pantalla de inicio
        }, 5000);
    }
}