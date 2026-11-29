package estruturas;

public class Node {

    int valor;
    String mensagem;
    Node next;
    Node prev;

    public Node(int valor) {
        this.valor = valor;
        this.mensagem = null;
        this.next = null;
        this.prev = null;
    }

    public Node(String mensagem) {
        this.valor = 0;
        this.mensagem = mensagem;
        this.next = null;
        this.prev = null;
    }

    public int getValor() {
        return valor;
    }

    public String getMensagem() {
        return mensagem;
    }
}