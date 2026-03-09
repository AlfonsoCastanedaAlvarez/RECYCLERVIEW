package fesa.alfonso.holamundorecyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterItem extends RecyclerView.Adapter<AdapterItem.ViewHolder> {

    List<ProductoModel> productos;

    //Contructor que recibe los productos que serán pintados
    //uno a uno con referencia al item_layout
    public AdapterItem(List<ProductoModel> productos) {
        this.productos = productos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Aqui enlazamos el item_layout con el código
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int position) {
        //Aqui vamos a settear los datos con los componentes en este caso los
        //EditText, puede ser cualquier componente que haya colocado
        ProductoModel producto = productos.get(position);
        viewHolder.textViewNombre.setText(producto.getNombre());
        viewHolder.textViewDescripcion.setText(producto.getDescripcion());
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    /**
     * Esta clase es la que enlaza con los componente del item layout
     */
    class ViewHolder extends RecyclerView.ViewHolder{
        // 1.- Declarar los controles
        TextView textViewNombre;
        TextView textViewDescripcion;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // 2.- Enlazar los componentes con la vista
            textViewNombre = itemView.findViewById(R.id.textViewNombre);
            textViewDescripcion = itemView.findViewById(R.id.textViewDescripcion);
        }
    }
}