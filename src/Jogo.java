import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Jogo extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel painelCards = new JPanel(cardLayout);

    private JPanel telaJogo = new JPanel(new BorderLayout());
    private PainelInfoJogador info = new PainelInfoJogador();
    public Jogo() {
        setTitle("Masmorra");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1366, 768);
        setResizable(false);
        setLocationRelativeTo(null);

        TelaInicial telaInicial = new TelaInicial(this);
        Mapas mapas = new Mapas(this);
        

        painelCards.add(telaInicial, "inicial");
        painelCards.add(mapas, "mapas");
        painelCards.add(telaJogo, "jogo");
    
        

        add(painelCards);
        setVisible(true);

    }

    public void mostrarTelaInicial(){
        cardLayout.show(painelCards, "inicial");
    }
    public void mostrarSelecaoMapa(){
        cardLayout.show(painelCards, "mapas");
    }

    public void iniciarPartida(int numeroMapa){
        telaJogo.removeAll();
        //Provisorio, apenas pra ver como vai ficar as informações do jogador


        JLabel placeholder = new JLabel("MAPA " + numeroMapa + " (aguardando Masmorra)", SwingConstants.CENTER);
        placeholder.setFont(new Font("Monospaced", Font.BOLD, 24));
        placeholder.setForeground(new Color(255, 235, 150));
        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(Color.BLACK);
        centro.add(placeholder, BorderLayout.CENTER);

        telaJogo.add(info, BorderLayout.NORTH);
        telaJogo.add(centro, BorderLayout.CENTER);

        info.atualizar(100, 100, 0, "");   

        telaJogo.revalidate();
        telaJogo.repaint();
        cardLayout.show(painelCards, "jogo");
    }
}
