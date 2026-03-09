package fesa.alfonso.holamundorecyclerview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // 1.- Declarar elementos
    RecyclerView recyclerView;

    AdapterItem adapterItem;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 2.- Enlazar elementos
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        //Obtenemos la lista de productos
        List<ProductoModel> productos = obtenerProductos();
        //Colocamos la lista en el adapter
        adapterItem = new AdapterItem(productos);
        //pasamos el adapter al recyclerView
        recyclerView.setAdapter(adapterItem);
    }

    /**
     * Aquí es la simulación de obtener los productos desde una db o servicio
     * @return List
     */
    public  List<ProductoModel> obtenerProductos(){
        List<ProductoModel> productos = new ArrayList<>();
        productos.add(new ProductoModel(1, "Hawaiina", "Amada por muchos y odiada por algunos"));
        productos.add(new ProductoModel(1, "Mexicana", "Por que un mexicano nace donde se le da la chingada gana"));

        return  productos;
    }
}