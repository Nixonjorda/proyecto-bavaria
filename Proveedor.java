public class Proveedor extends Usuario {

    public Proveedor(String nombre) {
        super(nombre);
    }

    public void empacarPedido(Pedido pedido) {
        pedido.setEstado(EstadoPedido.EMPAQUETADO);
        System.out.println("El proveedor1 está empacando el pedido # " + pedido.getId());
    }

    public void enviarPedido(Pedido pedido) {
        pedido.setEstado(EstadoPedido.ENVIADO);
        System.out.println("El proveedor1 está enviando el pedido # " + pedido.getId());
    }

    public void iniciarSesion(Proveedor proveedor) {
        System.out.println( proveedor.getNombre()+ " inició sesión correctamente");

    }
}

