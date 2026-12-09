package estruturas;

import components.entidades.mobs.Monstro;

public class Fila {
    private NoMonstro inicio, fim;
    private int tamanho;

    public void enqueue(Monstro monstro) {
        if (monstro == null) return;
        NoMonstro novo = new NoMonstro(monstro);
        if (fim == null) inicio = fim = novo;
        else { fim.proximo = novo; fim = novo; }
        tamanho++;
    }

    public Monstro dequeue() {
        if (inicio == null) return null;
        Monstro monstro = inicio.monstro;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        tamanho--;
        return monstro;
    }

    public Monstro peek() { return inicio == null ? null : inicio.monstro; }
    public boolean isEmpty() { return inicio == null; }
    public int size() { return tamanho; }

    // Remove uma ocorrência sem utilizar coleções prontas.
    public boolean remover(Monstro procurado) {
        if (isEmpty() || procurado == null) return false;
        boolean removido = false;
        int quantidadeOriginal = tamanho;
        for (int i = 0; i < quantidadeOriginal; i++) {
            Monstro atual = dequeue();
            if (!removido && atual == procurado) removido = true;
            else enqueue(atual);
        }
        return removido;
    }
}

