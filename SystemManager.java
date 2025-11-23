import java.util.HashMap;

public class SystemManager {

    private static SystemManager instance;

    private HashMap<String, Usuario> usuarios;
    private HashMap<String, Producto> productos;

    private int pedidoIdCounter = 1;

    private SystemManager() {
        usuarios = new HashMap<>();
        productos = new HashMap<>();
    }

    public static SystemManager getInstance() {
        if (instance == null) {
            instance = new SystemManager();
        }
        return instance;
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.put(usuario.getNombre(), usuario);

        if (usuario instanceof Cliente)
            System.out.println("Usuario se registró como CLIENTE: " + usuario.getNombre());
        else if (usuario instanceof Administrador)
            System.out.println("Usuario se registró como ADMIN: " + usuario.getNombre());
        else if (usuario instanceof Proveedor)
            System.out.println("Usuario se registró como PROVEEDOR: " + usuario.getNombre());
    }

    public Usuario getUsuario(String nombre) {
        return usuarios.get(nombre);
    }

    public void agregarProducto(Producto producto) {
        productos.put(producto.getNombre(), producto);
    }

    public Producto getProducto(String nombre) {
        return productos.get(nombre);
    }

    public int generarPedidoId() {
        return pedidoIdCounter++;
    }
}
