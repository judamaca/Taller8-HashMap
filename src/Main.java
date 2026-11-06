public class Main {
    public static void main(String[] args) {

        GestorHash gestor = new GestorHash();

        Usuario u1 = new Usuario("A1", "Carlos");

        gestor.agregarUsuario(u1);

        System.out.println("Guardando a " + u1.getNombre() + " con ID: " + u1.getId());
    }
}