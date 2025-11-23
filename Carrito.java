
import java.util.ArrayList;
import java.util.List;

public class Carrito {

    private final List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto, Cliente cliente) {
        if (producto == null) {
            System.out.println("ERROR: producto no encontrado en el sistema");
            return;
        }

        productos.add(producto);
        System.out.println("El cliente "+ cliente.getNombre() + " agregó producto: " + producto.getNombre() + " al carrito");
    }

    public List<Producto> getProductos() {
        return productos;
    }
}


