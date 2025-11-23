public class Pedido {

    private int id;
    private EstadoPedido estado;
    private Carrito carrito;

    public Pedido(int id, Carrito carrito) {
        this.id = id;
        this.carrito = carrito;
        this.estado = EstadoPedido.CREADO;
    }

    public int getId() {
        return id;
    }

   public void setEstado(EstadoPedido estado) {
    this.estado = estado;
}

public EstadoPedido getEstado() {
    return estado;
}

public void marcarEntregado() {
    this.estado = EstadoPedido.ENTREGADO;
    System.out.println("El cliente juan confirmó su entrega del pedido # " + id);
}
}

