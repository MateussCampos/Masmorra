import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import controle.ControlePartida;

public class Jogo extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel painelCards = new JPanel(cardLayout);

    private Ranking ranking = new Ranking();
    private int mapaAtual;
    private long inicio;
    private TelaFimPartida telaFim;

    private final JPanel telaJogo = new JPanel(new BorderLayout());

    public Jogo() {
        setTitle("Crônicas da Masmorra: A Última Expedição");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1366, 768);
        setResizable(false);
        setLocationRelativeTo(null);

        // Criação das telas
        TelaInicial telaInicial = new TelaInicial(this);
        Mapas mapas = new Mapas(this);
        telaFim = new TelaFimPartida(this);

        // Adiciona as telas ao CardLayout
        painelCards.add(telaInicial, "inicial");
        painelCards.add(mapas, "mapas");
        painelCards.add(telaJogo, "jogo");
        painelCards.add(telaFim, "fim");

        add(painelCards);

        setVisible(true);

    }

    // Exibe a tela inicial
    public void mostrarTelaInicial() {
        cardLayout.show(painelCards, "inicial");
    }

    // Exibe a seleção de mapas
    public void mostrarSelecaoMapa() {
        cardLayout.show(painelCards, "mapas");
    }

    // Inicia uma partida no mapa escolhido
    public void iniciarPartida(int numeroMapa) {

        // ve o mapa e calcula quando inicia o jogo
        mapaAtual = numeroMapa; 
        inicio = System.currentTimeMillis();
        
        // Limpa o conteúdo da partida anterior
        telaJogo.removeAll();

        // Botão para voltar ao menu
        JButton voltar = new JButton("Voltar ao menu");

        voltar.addActionListener(e -> mostrarTelaInicial());

        telaJogo.add(voltar, BorderLayout.NORTH);

        // Cria o painel responsável pelo jogo
        telaJogo.add(new PainelPartida(numeroMapa, this), BorderLayout.CENTER);

        // Atualiza a interface
        telaJogo.revalidate();
        telaJogo.repaint();

        // Exibe a tela do jogo
        cardLayout.show(painelCards, "jogo");
    }

    public void mostrarRanking() {
        cardLayout.show(painelCards, "fim");
    }

    public void mostrarFim(boolean venceu, int vida, int monstros, int pontuacao) {
        telaFim.exibirResultado(venceu, mapaAtual, vida, monstros, pontuacao, ranking);
        cardLayout.show(painelCards, "fim");
    }

    public void finalizarPartida(ControlePartida c) {
        int vida = c.getJogador().getVida();
        int monstros = c.getJogador().getMonstrosDerrotados();
        int tempo = (int) ((System.currentTimeMillis() - inicio) / 1000);

        int pontuacao = Math.max(0, c.getJogador().getPontos() - tempo);

        ranking.adicionar(pontuacao);
        ranking.ordenar(1, false);
        mostrarFim(c.isVenceu(), vida, monstros, pontuacao);
    }
}
