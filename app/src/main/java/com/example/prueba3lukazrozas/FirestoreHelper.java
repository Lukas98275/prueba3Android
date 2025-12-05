package com.example.prueba3lukazrozas;

import android.util.Log;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirestoreHelper {

    private static final String TAG = "FirestoreHelper";
    private static final String COLLECTION_NAME = "trabajadores";
    private FirebaseFirestore db;

    public FirestoreHelper() {
        db = FirebaseFirestore.getInstance();
    }

    // --- 1. INSERTAR (Crear) ---
    public interface OnInsertListener {
        void onSuccess(String documentId);
        void onFailure(Exception e);
    }

    public void insertarTrabajador(String nombre, String descripcion, OnInsertListener listener) {
        Map<String, Object> trabajador = new HashMap<>();
        trabajador.put("nombre", nombre);
        trabajador.put("descripcion", descripcion);

        db.collection(COLLECTION_NAME)
                .add(trabajador)
                .addOnSuccessListener(documentReference -> {
                    Log.d(TAG, "Documento agregado con ID: " + documentReference.getId());
                    if (listener != null) {
                        listener.onSuccess(documentReference.getId());
                    }
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error al agregar documento", e);
                    if (listener != null) {
                        listener.onFailure(e);
                    }
                });
    }

    // --- 2. LISTAR (Leer Todos) ---
    public interface OnListListener {
        void onSuccess(List<Trabajador> trabajadores);
        void onFailure(Exception e);
    }

    public void listarTrabajadores(OnListListener listener) {
        db.collection(COLLECTION_NAME)
                .orderBy("nombre", Query.Direction.ASCENDING)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<Trabajador> trabajadores = new ArrayList<>();
                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        Trabajador trabajador = document.toObject(Trabajador.class);
                        trabajador.setId(document.getId());
                        trabajadores.add(trabajador);
                    }
                    Log.d(TAG, "Se obtuvieron " + trabajadores.size() + " trabajadores");
                    if (listener != null) {
                        listener.onSuccess(trabajadores);
                    }
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error al obtener documentos", e);
                    if (listener != null) {
                        listener.onFailure(e);
                    }
                });
    }

    // --- 3. VER (Leer Uno) ---
    public interface OnGetListener {
        void onSuccess(Trabajador trabajador);
        void onFailure(Exception e);
    }

    public void verTrabajador(String id, OnGetListener listener) {
        db.collection(COLLECTION_NAME)
                .document(id)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        Trabajador trabajador = documentSnapshot.toObject(Trabajador.class);
                        if (trabajador != null) {
                            trabajador.setId(documentSnapshot.getId());
                        }
                        Log.d(TAG, "Documento obtenido: " + documentSnapshot.getId());
                        if (listener != null) {
                            listener.onSuccess(trabajador);
                        }
                    } else {
                        Log.d(TAG, "No existe el documento");
                        if (listener != null) {
                            listener.onSuccess(null);
                        }
                    }
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error al obtener documento", e);
                    if (listener != null) {
                        listener.onFailure(e);
                    }
                });
    }

    // --- 4. EDITAR (Actualizar) ---
    public interface OnUpdateListener {
        void onSuccess();
        void onFailure(Exception e);
    }

    public void editarTrabajador(String id, String nombre, String descripcion, OnUpdateListener listener) {
        Map<String, Object> updates = new HashMap<>();
        updates.put("nombre", nombre);
        updates.put("descripcion", descripcion);

        db.collection(COLLECTION_NAME)
                .document(id)
                .update(updates)
                .addOnSuccessListener(aVoid -> {
                    Log.d(TAG, "Documento actualizado exitosamente");
                    if (listener != null) {
                        listener.onSuccess();
                    }
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error al actualizar documento", e);
                    if (listener != null) {
                        listener.onFailure(e);
                    }
                });
    }

    // --- 5. ELIMINAR (Eliminar) ---
    public interface OnDeleteListener {
        void onSuccess();
        void onFailure(Exception e);
    }

    public void eliminarTrabajador(String id, OnDeleteListener listener) {
        db.collection(COLLECTION_NAME)
                .document(id)
                .delete()
                .addOnSuccessListener(aVoid -> {
                    Log.d(TAG, "Documento eliminado exitosamente");
                    if (listener != null) {
                        listener.onSuccess();
                    }
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error al eliminar documento", e);
                    if (listener != null) {
                        listener.onFailure(e);
                    }
                });
    }
}

