package estruturas;
//desfazer movimentacoes
public class Pilha {
    private NoMovimento topo;
    private int tamanho;

    public void push(Movimento movimento) {
        if (movimento == null)
            return;
        NoMovimento novo = new NoMovimento(movimento);
        novo.proximo = topo;
        topo = novo;
        tamanho++;
    }

    public Movimento pop() {
        if (topo == null)
            return null;
        Movimento movimento = topo.movimento;
        topo = topo.proximo;
        tamanho--;
        return movimento;
    }

    public Movimento peek() {
        return topo == null ? null : topo.movimento;
    }

    public boolean isEmpty() {
        return topo == null;
    }

    public int size() {
        return tamanho;
    }
}
