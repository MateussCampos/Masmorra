package estruturas;


public class Node {

    int valor;
    Node next;
    Node prev;

    public Node(int valor) {
        this.valor = valor;
        this.next = null;
        this.prev = null;
    }
}