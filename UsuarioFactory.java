public class UsuarioFactory {


public static Usuario crearUsuario(String nombre, UsuarioType tipo) {
switch (tipo) {
case CLIENTE:
return new Cliente(nombre);
case ADMIN:
return new Administrador(nombre);
case PROVEEDOR:
return new Proveedor(nombre);
default:
return null;
}
}
}