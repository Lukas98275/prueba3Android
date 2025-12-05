package com.example.prueba3lukazrozas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListarActivity extends AppCompatActivity {

    private RecyclerView listaTrabajadores;
    private ListaTrabajadoresAdapter adapter;
    private Button btnAgregar;
    private List<Trabajador> trabajadores; // Lista de datos
    private FirestoreHelper firestoreHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_trabajadores);

        // Configurar RecyclerView
        listaTrabajadores = findViewById(R.id.ListaTrabajadores);
        listaTrabajadores.setLayoutManager(new LinearLayoutManager(this));

        firestoreHelper = new FirestoreHelper();
        trabajadores = new ArrayList<>();

        btnAgregar = findViewById(R.id.btnAgregar);
        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(ListarActivity.this, AgregarActivity.class);
            startActivity(intent);
        });

        cargarLista();
    }

    // Se llama cada vez que la Activity vuelve al primer plano
    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista() {
        firestoreHelper.listarTrabajadores(new FirestoreHelper.OnListListener() {
            @Override
            public void onSuccess(List<Trabajador> trabajadoresList) {
                trabajadores = trabajadoresList;

                // Configurar el adaptador con la lista
                ListaTrabajadoresAdapter adapter = new ListaTrabajadoresAdapter(trabajadores);
                listaTrabajadores.setAdapter(adapter);

                // Manejar el click para ir a VerActivity (Se define en el Adapter)
                adapter.setOnClickListener(trabajador -> {
                    Intent intent = new Intent(ListarActivity.this, VerActivity.class);
                    // Pasamos el ID
                    intent.putExtra("ID", trabajador.getId());
                    startActivity(intent);
                });
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(ListarActivity.this, "ERROR AL CARGAR LISTA: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}

