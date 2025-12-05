package com.example.prueba3lukazrozas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AgregarActivity extends AppCompatActivity {

    private EditText txtNombre, txtDescripcion;
    private Button btnGuarda;
    private FirestoreHelper firestoreHelper;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        txtNombre = findViewById(R.id.txtNombre);
        txtDescripcion = findViewById(R.id.txtDescripcion);
        btnGuarda = findViewById(R.id.btnGuarda);

        firestoreHelper = new FirestoreHelper();

        btnGuarda.setOnClickListener(v -> {
            String nombre = txtNombre.getText().toString();
            String descripcion = txtDescripcion.getText().toString();

            if (!nombre.isEmpty() && !descripcion.isEmpty()) {
                // Llamar al método de inserción de Firestore
                firestoreHelper.insertarTrabajador(nombre, descripcion, new FirestoreHelper.OnInsertListener() {
                    @Override
                    public void onSuccess(String documentId) {
                        Toast.makeText(AgregarActivity.this, "REGISTRO GUARDADO", Toast.LENGTH_LONG).show();
                        // Redirigir a ListarActivity
                        Intent intent = new Intent(AgregarActivity.this, ListarActivity.class);
                        startActivity(intent);
                        finish(); // Cierra esta Activity
                    }

                    @Override
                    public void onFailure(Exception e) {
                        Toast.makeText(AgregarActivity.this, "ERROR AL GUARDAR REGISTRO: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
            } else {
                Toast.makeText(AgregarActivity.this, "DEBE LLENAR TODOS LOS CAMPOS", Toast.LENGTH_LONG).show();
            }
        });
    }
}