package estruturas;
//para inventario

public class ListaEncadeada {
    private NoItem inicio;
    private int tamanho;

    public void adicionar(Item item) {
        if (item == null) return;
        Item existente = consultar(item.getNome());
        if (existente != null) { existente.adicionarQuantidade(item.getQuantidade()); return; }
        NoItem novo = new NoItem(item);
        if (inicio == null) inicio = novo;
        else {
            NoItem atual = inicio;
            while (atual.proximo != null) atual = atual.proximo;
            atual.proximo = novo;
        }
        tamanho++;
    }

    public boolean remover(String nome) {
        if (nome == null) return false;
        NoItem atual = inicio, anterior = null;
        while (atual != null) {
            if (atual.item.getNome().equalsIgnoreCase(nome)) {
                if (anterior == null) inicio = atual.proximo; else anterior.proximo = atual.proximo;
                tamanho--;
                return true;
            }
            anterior = atual; atual = atual.proximo;
        }
        return false;
    }

    /**
     * Remove uma quantidade específica de um item.
     * Se a quantidade restante chegar a zero, remove também o nó da lista.
     */
    public boolean remover(String nome, int quantidade) {
        if (nome == null || quantidade <= 0)
            return false;

        NoItem atual = inicio;
        NoItem anterior = null;
        while (atual != null) {
            if (atual.item.getNome().equalsIgnoreCase(nome)) {
                if (atual.item.getQuantidade() < quantidade)
                    return false;

                int restante = atual.item.getQuantidade() - quantidade;
                if (restante == 0) {
                    if (anterior == null)
                        inicio = atual.proximo;
                    else
                        anterior.proximo = atual.proximo;
                    tamanho--;
                } else {
                    atual.item.setQuantidade(restante);
                }
                return true;
            }
            anterior = atual;
            atual = atual.proximo;
        }
        return false;
    }

    public Item consultar(String nome) {
        if (nome == null) return null;
        NoItem atual = inicio;
        while (atual != null) {
            if (atual.item.getNome().equalsIgnoreCase(nome)) return atual.item;
            atual = atual.proximo;
        }
        return null;
    }

    public String exibirInventario() {
        if (inicio == null) return "Vazio";
        StringBuilder texto = new StringBuilder();
        NoItem atual = inicio;
        while (atual != null) {
            if (texto.length() > 0) texto.append(", ");
            texto.append(atual.item);
            atual = atual.proximo;
        }
        return texto.toString();
    }

    public int calcularValorTotal() {
        int total = 0;
        NoItem atual = inicio;
        while (atual != null) { total += atual.item.getValor() * atual.item.getQuantidade(); atual = atual.proximo; }
        return total;
    }

    public boolean estaVazia() { return inicio == null; }
    public int tamanho() { return tamanho; }
}
