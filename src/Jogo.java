import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Jogo extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel painelCards = new JPanel(cardLayout);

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

        // Adiciona as telas ao CardLayout
        painelCards.add(telaInicial, "inicial");
        painelCards.add(mapas, "mapas");
        painelCards.add(telaJogo, "jogo");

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

        // Limpa o conteúdo da partida anterior
        telaJogo.removeAll();

        // Botão para voltar ao menu
        JButton voltar = new JButton("Voltar ao menu");

        voltar.addActionListener(e -> mostrarTelaInicial());

        telaJogo.add(voltar, BorderLayout.NORTH);

        // Cria o painel responsável pelo jogo
        telaJogo.add(new PainelPartida(numeroMapa), BorderLayout.CENTER);

        // Atualiza a interface
        telaJogo.revalidate();
        telaJogo.repaint();

        // Exibe a tela do jogo
        cardLayout.show(painelCards, "jogo");
    }
}
