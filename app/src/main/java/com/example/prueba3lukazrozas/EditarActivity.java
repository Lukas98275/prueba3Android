package com.example.prueba3lukazrozas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditarActivity extends AppCompatActivity {

    EditText txtNombre, txtDescripcion;
    Button btnGuarda;
    Trabajador trabajador;
    String id = null;

    // Declarar FirestoreHelper
    private FirestoreHelper firestoreHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        // Inicializar FirestoreHelper
        firestoreHelper = new FirestoreHelper();

        txtNombre = findViewById(R.id.editNombreTrabajador);
        txtDescripcion = findViewById(R.id.editDescripcion);
        btnGuarda = findViewById(R.id.btnEditar);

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

        // 2. Cargar datos existentes en el formulario
        if (id != null) {
            firestoreHelper.verTrabajador(id, new FirestoreHelper.OnGetListener() {
                @Override
                public void onSuccess(Trabajador trabajadorData) {
                    trabajador = trabajadorData;
                    if (trabajador != null) {
                        txtNombre.setText(trabajador.getNombre());
                        txtDescripcion.setText(trabajador.getDescripcion());
                    } else {
                        Toast.makeText(EditarActivity.this, "Registro no encontrado", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Exception e) {
                    Toast.makeText(EditarActivity.this, "ERROR AL CARGAR DATOS: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }

        // 3. Lógica para guardar la edición
        btnGuarda.setOnClickListener(v -> {
            String nuevoNombre = txtNombre.getText().toString();
            String nuevaDescripcion = txtDescripcion.getText().toString();

            if (!nuevoNombre.isEmpty() && !nuevaDescripcion.isEmpty()) {
                // Llamar al método de actualización
                firestoreHelper.editarTrabajador(id, nuevoNombre, nuevaDescripcion, new FirestoreHelper.OnUpdateListener() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(EditarActivity.this, "REGISTRO MODIFICADO", Toast.LENGTH_LONG).show();

                        // Redirigir de vuelta a VerActivity
                        Intent intent = new Intent(EditarActivity.this, VerActivity.class);
                        intent.putExtra("ID", id);
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onFailure(Exception e) {
                        Toast.makeText(EditarActivity.this, "ERROR AL MODIFICAR REGISTRO: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
            } else {
                Toast.makeText(EditarActivity.this, "DEBE LLENAR TODOS LOS CAMPOS", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ID", id);
    }
}