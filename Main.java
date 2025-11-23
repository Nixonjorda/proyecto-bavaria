public class Main {
    public static void main(String[] args) {

        SystemManager sistema = SystemManager.getInstance();

        sistema.registrarUsuario(new Cliente("Juan"));
        sistema.registrarUsuario(new Administrador("Admin"));
        sistema.registrarUsuario(new Proveedor("Proveedor1"));

        sistema.agregarProducto(new Producto("Aguila lata 330ml"));
        sistema.agregarProducto(new Producto("Club Colombia lata 330ml"));

        Simulacion.ejecutar();
    }
}

