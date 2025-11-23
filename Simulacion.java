public class Simulacion {

    public static void ejecutar() {

        SystemManager sistema = SystemManager.getInstance();

        Cliente cliente = (Cliente) sistema.getUsuario("Juan");
        Administrador admin = (Administrador) sistema.getUsuario("Admin");
        Proveedor proveedor = (Proveedor) sistema.getUsuario("Proveedor1");

        System.out.println("\nINICIO DE ORDEN BAVARIA S.A.S\n");

        cliente.iniciarSesion(cliente);
        admin.iniciarSesion(admin);
        proveedor.iniciarSesion(proveedor);
        System.out.println("\n------------------");

        cliente.agregarProductoAlCarrito("Aguila lata 330ml", cliente);
        cliente.agregarProductoAlCarrito("Club Colombia lata 330ml", cliente);

        Pedido pedido = cliente.confirmarPedido();
        System.out.println("\n------------------");

        admin.aprobarPedido(pedido, admin);
        System.out.println("\n------------------");
        proveedor.empacarPedido(pedido);
        proveedor.enviarPedido(pedido);
        System.out.println("\n------------------");
        cliente.confirmarEntrega(pedido);
        System.out.println("\n------------------");
        System.out.println("\nORDEN COMPLETADA");
        System.out.println("Gracias por usar nuestro sistema ");
    }
}



