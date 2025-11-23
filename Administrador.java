public class Administrador extends Usuario {

    public Administrador(String nombre) {
        super(nombre);
    }

    public void aprobarPedido(Pedido pedido, Administrador admin) {
        pedido.setEstado(EstadoPedido.APROBADO);
        System.out.println("El administrador " + admin.getNombre() + " aprobó el pedido # " + pedido.getId());
    }

    public void iniciarSesion(Administrador admin) {
        System.out.println( admin.getNombre()+ " inició sesión correctamente");

    }
}
