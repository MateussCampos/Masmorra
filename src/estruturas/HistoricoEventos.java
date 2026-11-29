package estruturas;

public class HistoricoEventos {
    private final Deque eventos = new Deque();
    private final int limite;

    public HistoricoEventos() {
        this(30);
    }

    public HistoricoEventos(int limite) {
        this.limite = Math.max(1, limite);
    }

    public void registrar(String mensagem) {
        if (mensagem == null || mensagem.trim().isEmpty())
            return;
        eventos.addLast(new Node(mensagem));
        while (eventos.size() > limite)
            eventos.removeFirst();
    }

    public void registrarInicio(String mensagem) {
        if (mensagem != null && !mensagem.trim().isEmpty()) {
            eventos.addFirst(new Node(mensagem));
            while (eventos.size() > limite)
                eventos.removeLast();
        }
    }

    public String consultarMaisRecente() {
        Node node = eventos.peekLast();
        return node == null ? null : node.getMensagem();
    }

    public String consultarMaisAntigo() {
        Node node = eventos.peekFirst();
        return node == null ? null : node.getMensagem();
    }

    public String listarCronologico() {
        // O deque não expõe os ponteiros; percorremos removendo e recolocando nós.
        if (eventos.isEmpty())
            return "Nenhum evento registrado.";
        StringBuilder resultado = new StringBuilder();
        int quantidade = eventos.size();
        for (int i = 0; i < quantidade; i++) {
            Node node = eventos.removeFirst();
            if (resultado.length() > 0)
                resultado.append("\n");
            resultado.append(node.getMensagem());
            eventos.addLast(node);
        }
        return resultado.toString();
    }

    public String listarRecentes(int quantidade) {
        String cronologico = listarCronologico();
        String[] linhas = cronologico.split("\\n");
        StringBuilder resultado = new StringBuilder();
        int inicio = Math.max(0, linhas.length - Math.max(0, quantidade));
        for (int i = inicio; i < linhas.length; i++) {
            if (resultado.length() > 0)
                resultado.append("\n");
            resultado.append(linhas[i]);
        }
        return resultado.toString();
    }

    public boolean estaVazio() {
        return eventos.isEmpty();
    }

    public int tamanho() {
        return eventos.size();
    }
}
