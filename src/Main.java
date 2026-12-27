public class Main {
    public static void main(String[] args) {

        GestorHash gestor = new GestorHash();

        Usuario u1 = new Usuario("A3", "Ana", "juan@email.com");
        Usuario u2 = new Usuario("D1", "Diego", "juan@email.com");
        Usuario u3 = new Usuario("Z9", "Zonia", "juan@email.com");

        gestor.agregarUsuario(u1);
        gestor.agregarUsuario(u2);
        gestor.agregarUsuario(u3);

        System.out.println("Buscando A3: " + gestor.buscarPorId("A3"));
        System.out.println("Buscando D1: " + gestor.buscarPorId("D1"));
        System.out.println("Buscando Z9: " + gestor.buscarPorId("Z9"));
        System.out.println("Buscando B6: " + gestor.buscarPorId("B6"));

        gestor.eliminarUsuario("B6");
        gestor.eliminarUsuario("D1");
        gestor.eliminarUsuario("A3");
        gestor.eliminarUsuario("A3");
        gestor.mostrarTodos();

    }
}