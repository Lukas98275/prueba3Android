package com.example.prueba3lukazrozas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class VerActivity extends AppCompatActivity {

    TextView tvCodigo, tvNombre, tvDescripcion;
    Button btnEditar, btnEliminar;
    String id = null; // Para almacenar el ID del registro (ahora es String)
    private FirestoreHelper firestoreHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver);

        tvCodigo = findViewById(R.id.tvCodigo);
        tvNombre = findViewById(R.id.tvNombre);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        firestoreHelper = new FirestoreHelper();

        // 1. Recibir el ID del Intent
        if (savedInstanceState == null) {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                if (extras.containsKey("ID")) {
                    id = extras.getString("ID");
                } else if (extras.containsKey("CODIGO")) {
                    id = String.valueOf(extras.getInt("CODIGO"));
                }
            }
        } else {
            id = savedInstanceState.getString("ID");
        }

        mostrarDatos(id); // Cargar datos inicialmente

        // Lógica del botón Editar
        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(VerActivity.this, EditarActivity.class);
            intent.putExtra("ID", id);
            startActivity(intent);
        });

        // Lógica del botón Eliminar
        btnEliminar.setOnClickListener(v -> eliminarRegistro());
    }

    // Se vuelve a cargar cuando regresamos de EditarActivity
    @Override
    protected void onResume() {
        super.onResume();
        mostrarDatos(id);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ID", id);
    }

    private void mostrarDatos(String id) {
        if (id == null) {
            Toast.makeText(this, "ID no válido", Toast.LENGTH_LONG).show();
            return;
        }

        firestoreHelper.verTrabajador(id, new FirestoreHelper.OnGetListener() {
            @Override
            public void onSuccess(Trabajador trabajador) {
                if (trabajador != null) {
                    tvCodigo.setText(trabajador.getId());
                    tvNombre.setText(trabajador.getNombre());
                    tvDescripcion.setText(trabajador.getDescripcion());
                } else {
                    Toast.makeText(VerActivity.this, "Registro no encontrado.", Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(VerActivity.this, "ERROR AL CARGAR DATOS: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void eliminarRegistro() {
        new AlertDialog.Builder(this)
                .setMessage("¿Desea eliminar este trabajador?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    firestoreHelper.eliminarTrabajador(id, new FirestoreHelper.OnDeleteListener() {
                        @Override
                        public void onSuccess() {
                            Toast.makeText(VerActivity.this, "REGISTRO ELIMINADO", Toast.LENGTH_LONG).show();
                            // Redirige a ListarActivity
                            Intent intent = new Intent(VerActivity.this, ListarActivity.class);
                            startActivity(intent);
                            finish();
                        }

                        @Override
                        public void onFailure(Exception e) {
                            Toast.makeText(VerActivity.this, "ERROR AL ELIMINAR: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
                })
                .setNegativeButton("No", null)
                .show();
    }
}