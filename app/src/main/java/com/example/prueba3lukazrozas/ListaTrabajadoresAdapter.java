package com.example.prueba3lukazrozas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// 1. Define la interfaz de escucha para manejar los clics
interface OnItemClickListener {
    void onItemClick(Trabajador trabajador);
}

public class ListaTrabajadoresAdapter extends RecyclerView.Adapter<ListaTrabajadoresAdapter.TrabajadorViewHolder> {

    private List<Trabajador> listaTrabajadores;
    private OnItemClickListener listener;

    // Constructor que recibe la lista de datos
    public ListaTrabajadoresAdapter(List<Trabajador> listaTrabajadores) {
        this.listaTrabajadores = listaTrabajadores;
    }

    // Método para establecer el listener de clics (usado en ListarActivity)
    public void setOnClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    // 2. Crea el ViewHolder (asocia la vista del diseño XML)
    @NonNull
    @Override
    public TrabajadorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Infla el diseño XML de la fila
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_item_trabajador, parent, false);
        return new TrabajadorViewHolder(view);
    }

    // 3. Asigna los datos a los componentes de la vista
    @Override
    public void onBindViewHolder(@NonNull TrabajadorViewHolder holder, int position) {
        final Trabajador trabajador = listaTrabajadores.get(position);

        // Asignar datos del objeto a los TextViews
        holder.viewNombre.setText(trabajador.getNombre());
        holder.viewDescripcion.setText(trabajador.getDescripcion());

        // Manejar el clic en el elemento completo de la lista
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                // Notifica a ListarActivity qué elemento se ha pulsado
                listener.onItemClick(trabajador);
            }
        });
    }

    // 4. Retorna la cantidad total de elementos
    @Override
    public int getItemCount() {
        return listaTrabajadores.size();
    }

    // 5. Clase interna: El ViewHolder
    public static class TrabajadorViewHolder extends RecyclerView.ViewHolder {

        // Referencias a los componentes de la vista (ej. TextViews)
        TextView viewNombre;
        TextView viewDescripcion;

        public TrabajadorViewHolder(@NonNull View itemView) {
            super(itemView);
            // Referencia a los IDs definidos en lista_item_trabajador.xml
            viewNombre = itemView.findViewById(R.id.viewNombre);
            viewDescripcion = itemView.findViewById(R.id.viewDescripcion);
        }
    }
}