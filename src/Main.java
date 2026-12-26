public class Main {
    public static void main(String[] args) {

        GestorHash gestor = new GestorHash();

        Usuario u1 = new Usuario("A1", "Carlos", "juan@email.com");

        gestor.agregarUsuario(u1);

        System.out.println("Buscando A1: " + gestor.buscarPorId("A1"));
    }
}