public class Cliente extends Usuario {

    private Carrito carrito = new Carrito();

    public Cliente(String nombre) {
        super(nombre);
    }

    public void agregarProductoAlCarrito(String nombreProducto, Cliente cliente) {
        Producto producto = SystemManager.getInstance().getProducto(nombreProducto);
        carrito.agregarProducto(producto, cliente);
    }

    public Pedido confirmarPedido() {
        Pedido pedido = new Pedido(SystemManager.getInstance().generarPedidoId(), carrito);
        System.out.println("El cliente juan creó el pedido # " + pedido.getId());
        return pedido;
    }

    public void confirmarEntrega(Pedido pedido) {
        if (pedido.getEstado() == EstadoPedido.ENVIADO) {
            pedido.marcarEntregado();
        }
    }

    public void iniciarSesion(Cliente cliente) {

        System.out.println( cliente.getNombre()+ " inició sesión correctamente");
    }
}


