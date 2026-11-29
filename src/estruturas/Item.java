package estruturas;

public class Item {
    private final String nome;
    private final String tipo;
    private final int valor;
    private int quantidade;
    private final int efeito;

    public Item(String nome, String tipo, int valor, int quantidade) {
        this(nome, tipo, valor, quantidade, 0);
    }

    public Item(String nome, String tipo, int valor, int quantidade, int efeito) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome do item obrigatório.");
        if (quantidade < 0 || valor < 0)
            throw new IllegalArgumentException("Quantidade e valor não podem ser negativos.");
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
        this.quantidade = quantidade;
        this.efeito = efeito;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public int getValor() {
        return valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getEfeito() {
        return efeito;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = Math.max(0, quantidade);
    }

    public void adicionarQuantidade(int quantidade) {
        if (quantidade > 0)
            this.quantidade += quantidade;
    }

    @Override
    public String toString() {
        return nome + " x" + quantidade;
    }
}