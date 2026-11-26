package estruturas;


public class Deque {

    private Node head;
    private Node tail;
    private int size;

    public Deque() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addFirst(Node node) {

        if (head == null) {
            head = node;
            tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }

        size++;
    }

    public void addLast(Node node) {

        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }

        size++;
    }

    public Node removeFirst() {

        if (head == null) {
            return null;
        }

        Node removido = head;

        head = head.next;

        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }

        removido.next = null;
        size--;

        return removido;
    }

    public Node removeLast() {

        if (tail == null) {
            return null;
        }

        Node removido = tail;

        tail = tail.prev;

        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }

        removido.prev = null;
        size--;

        return removido;
    }

    public Node peekFirst() {
        return head;
    }

    public Node peekLast() {
        return tail;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}