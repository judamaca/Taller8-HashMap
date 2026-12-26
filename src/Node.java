public class Node {
    Usuario user;
    Node next;

    public Node(Usuario user) {
        this.user = user;
        this.next = null;
    }

    @Override
    public String toString() {
        return "Node{" +
                "user=" + user +
                ", siguiente=" + next +
                '}';
    }
}
