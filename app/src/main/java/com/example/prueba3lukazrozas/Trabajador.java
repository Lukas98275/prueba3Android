package com.example.prueba3lukazrozas;

public class Trabajador {
    private String id; // Cambiado de int a String para Firestore
    private String nombre;
    private String descripcion;

    // Constructor vacío (REQUERIDO para Firestore)
    public Trabajador() {}

    // Constructor para insertar (sin id)
    public Trabajador(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Constructor completo
    public Trabajador(String id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Método de compatibilidad para código antiguo (convierte id a int)
    public int getCodigo() {
        try {
            return Integer.parseInt(id);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // Método de compatibilidad para código antiguo
    public void setCodigo(int codigo) {
        this.id = String.valueOf(codigo);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}