import java.util.HashMap;
import java.util.Map;

public class GestorHash {
    private Node[] tabla;
    private int stabla;

    public GestorHash() {
        this.stabla = 11;
        this.tabla = new Node[stabla];
    }

    public void agregarUsuario(Usuario usuario) {
        int pos = funcionHash(usuario.getId());
        Node actual = tabla[pos];
        while  (actual != null) {
            if (actual.user.getId().equals(usuario.getId())) {
                actual.user = usuario;
                return;
            }
            actual = actual.next;
        }

        // Guardas el usuario en esa posición del arreglo
        Node nuevo = new Node(usuario);
        nuevo.next = tabla[pos];
        tabla[pos] = nuevo;

        // Imprimes la confirmación directamente desde el Gestor
        System.out.println("Guardando a " + usuario.getNombre() + " (ID: " + usuario.getId() + ") en el índice Hash: " + pos);
    }

    public Usuario buscarPorId(String id) {
        int pos = funcionHash(id);
        Node actual = tabla[pos];
        while  (actual != null) {
            if (actual.user.getId().equals(id)) {
                return actual.user;
            }
            actual = actual.next;
        }
        return null; // Retorna null si no existe
    }

    private int funcionHash(String clave) {
        int[] primos = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97};
        int sumaHash = 0;

        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            sumaHash = sumaHash + (clave.charAt(i)*primos[i]);
        }
        int indice = Math.abs(sumaHash) % stabla;
        return indice;
    }

    public boolean existeId(String id) {
        return mapaUsuarios.containsKey(id);
    }

    public boolean eliminarUsuario(String id) {
        if (mapaUsuarios.containsKey(id)) {
            mapaUsuarios.remove(id);
            return true;
        }
        return false;
    }

    public void mostrarTodos() {
        if (mapaUsuarios.isEmpty()) {
            System.out.println("La tabla hash está vacía.");
            return;
        }
        System.out.println("\n--- LISTA DE USUARIOS EN TABLA HASH ---");
        for (Map.Entry<String, Usuario> entry : mapaUsuarios.entrySet()) {
            System.out.println("Clave (ID): " + entry.getKey() + " => Valor: " + entry.getValue());
        }
    }
}
