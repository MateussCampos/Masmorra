import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;

import controle.Partida;

public class TelaFimPartida extends JPanel {

    private Image derrota;
    private Image derrotaPac;
    private Image vitoria;
    private Image vitoriaPac;
    private Image proxima;
    private Image proximaPac;
    private Image fundo;

    // --- painel resumo ---
    private JPanel painel = new JPanel();
    private JLabel lbTitulo = new JLabel();
    private JLabel lbPersonagens = new JLabel();
    private JLabel lbResultado = new JLabel();
    private JLabel lbVida = new JLabel();
    private JLabel lbMonstros = new JLabel();
    private JLabel lbPontuacao = new JLabel();
    private JButton btnAcao = new JButton();
    private JButton btnMenu = new JButton("Menu Inicial");

    // --- painel ranking ---
    private JPanel painelRanking = new JPanel();
    private JTextArea areaRanking = new JTextArea();
    private JButton btnInsertion = new JButton("Insertion");
    private JButton btnMerge = new JButton("Merge");
    private JButton btnOrdem = new JButton("Decrescente");
    private JTextField campoBusca = new JTextField();
    private JButton btnBuscarNome = new JButton("Buscar nome");
    private JButton btnBuscarPontos = new JButton("Buscar pontos");
    private JLabel lbBusca = new JLabel(" ");

    private boolean crescente = false;
    private int algoritmoAtual = 1;

    private Ranking ranking;
    private int mapaParaJogar;

    public TelaFimPartida(Jogo jogo) {

        setLayout(null);

        fundo = new ImageIcon(
                getClass().getResource("/imgs/TelaFundo.jpg")).getImage();

        derrotaPac = carregar("/imgs/derrotapac.png", 480);
        derrota = carregar("/imgs/Derrota.png", 700);
        vitoria = carregar("/imgs/Vitoria.png", 700);
        vitoriaPac = carregar("/imgs/vitoriapac.png", 480);
        proxima = carregar("/imgs/proxima.png", 700);
        proximaPac = carregar("/imgs/proximapac.png", 480);

        lbTitulo.setBounds(0, 10, 1366, 130);
        lbTitulo.setHorizontalAlignment(JLabel.CENTER);
        add(lbTitulo);

        Border borda = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 180, 255), 3),
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // ===== painel resumo (esquerda) =====
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(new Color(10, 15, 45));
        painel.setBorder(borda);
        painel.setBounds(150, 155, 500, 500);

        lbPersonagens.setAlignmentX(CENTER_ALIGNMENT);
        painel.add(lbPersonagens);
        painel.add(Box.createVerticalStrut(15));

        lbResultado.setAlignmentX(CENTER_ALIGNMENT);
        lbResultado.setFont(new Font("Monospaced", Font.BOLD, 26));
        lbResultado.setForeground(Color.YELLOW);
        painel.add(lbResultado);
        painel.add(Box.createVerticalStrut(25));

        personalizarTexto(lbVida);
        personalizarTexto(lbMonstros);
        personalizarTexto(lbPontuacao);
        lbVida.setAlignmentX(CENTER_ALIGNMENT);
        lbMonstros.setAlignmentX(CENTER_ALIGNMENT);
        lbPontuacao.setAlignmentX(CENTER_ALIGNMENT);

        painel.add(lbVida);
        painel.add(Box.createVerticalStrut(8));
        painel.add(lbMonstros);
        painel.add(Box.createVerticalStrut(8));
        painel.add(lbPontuacao);
        painel.add(Box.createVerticalStrut(25));

        personalizarBotao(btnAcao);
        personalizarBotao(btnMenu);

        JPanel linhaBotoes = new JPanel();
        linhaBotoes.setLayout(new BoxLayout(linhaBotoes, BoxLayout.X_AXIS));
        linhaBotoes.setOpaque(false);
        linhaBotoes.add(btnAcao);
        linhaBotoes.add(Box.createHorizontalStrut(15));
        linhaBotoes.add(btnMenu);
        linhaBotoes.setAlignmentX(CENTER_ALIGNMENT);
        painel.add(linhaBotoes);

        add(painel);

        // ===== painel ranking (direita) =====
        painelRanking.setLayout(new BoxLayout(painelRanking, BoxLayout.Y_AXIS));
        painelRanking.setBackground(new Color(10, 15, 45));
        painelRanking.setBorder(borda);
        painelRanking.setBounds(700, 155, 500, 500);

        JLabel lbRankingTitulo = new JLabel("RANKING");
        personalizarTexto(lbRankingTitulo);
        lbRankingTitulo.setAlignmentX(CENTER_ALIGNMENT);

        areaRanking.setEditable(false);
        areaRanking.setOpaque(false);
        areaRanking.setForeground(new Color(255, 235, 150));
        areaRanking.setFont(new Font("Monospaced", Font.BOLD, 16));
        areaRanking.setMargin(new Insets(10, 20, 10, 10));

        JScrollPane scroll = new JScrollPane(areaRanking);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setPreferredSize(new Dimension(400, 150));
        scroll.setMaximumSize(new Dimension(400, 150));
        scroll.setAlignmentX(CENTER_ALIGNMENT);

        personalizarBotao(btnInsertion);
        personalizarBotao(btnMerge);
        personalizarBotao(btnOrdem);
        personalizarBotao(btnBuscarNome);
        personalizarBotao(btnBuscarPontos);
        personalizarTexto(lbBusca);
        lbBusca.setAlignmentX(CENTER_ALIGNMENT);

        campoBusca.setMaximumSize(new Dimension(300, 30));
        campoBusca.setAlignmentX(CENTER_ALIGNMENT);

        JPanel linhaOrdenar = new JPanel();
        linhaOrdenar.setLayout(new BoxLayout(linhaOrdenar, BoxLayout.X_AXIS));
        linhaOrdenar.setOpaque(false);
        linhaOrdenar.add(btnInsertion);
        linhaOrdenar.add(Box.createHorizontalStrut(8));
        linhaOrdenar.add(btnMerge);
        linhaOrdenar.add(Box.createHorizontalStrut(8));
        linhaOrdenar.add(btnOrdem);
        linhaOrdenar.setAlignmentX(CENTER_ALIGNMENT);

        JPanel linhaBusca = new JPanel();
        linhaBusca.setLayout(new BoxLayout(linhaBusca, BoxLayout.X_AXIS));
        linhaBusca.setOpaque(false);
        linhaBusca.add(btnBuscarNome);
        linhaBusca.add(Box.createHorizontalStrut(8));
        linhaBusca.add(btnBuscarPontos);
        linhaBusca.setAlignmentX(CENTER_ALIGNMENT);

        painelRanking.add(lbRankingTitulo);
        painelRanking.add(Box.createVerticalStrut(10));
        painelRanking.add(scroll);
        painelRanking.add(Box.createVerticalStrut(10));
        painelRanking.add(linhaOrdenar);
        painelRanking.add(Box.createVerticalStrut(15));
        painelRanking.add(campoBusca);
        painelRanking.add(Box.createVerticalStrut(8));
        painelRanking.add(linhaBusca);
        painelRanking.add(Box.createVerticalStrut(8));
        painelRanking.add(lbBusca);

        add(painelRanking);

        // ===== ações =====
        btnAcao.addActionListener(e -> jogo.iniciarPartida(mapaParaJogar));
        btnMenu.addActionListener(e -> jogo.mostrarTelaInicial());

        btnInsertion.addActionListener(e -> {
            algoritmoAtual = 1;
            ranking.ordenar(algoritmoAtual, crescente);
            atualizarRanking();
        });
        btnMerge.addActionListener(e -> {
            algoritmoAtual = 2;
            ranking.ordenar(algoritmoAtual, crescente);
            atualizarRanking();
        });
        btnOrdem.addActionListener(e -> {
            crescente = !crescente;
            btnOrdem.setText(crescente ? "Crescente" : "Decrescente");
            ranking.ordenar(algoritmoAtual, crescente);
            atualizarRanking();
        });

        btnBuscarNome.addActionListener(e -> {
            int pos = ranking.buscaSequencial(campoBusca.getText().trim());
            lbBusca.setText(pos == -1 ? "Nome não encontrado"
                                : "Encontrado na posição " + (pos + 1));
        });

        btnBuscarPontos.addActionListener(e -> {
            try {
                int pontos = Integer.parseInt(campoBusca.getText().trim());
                int pos = ranking.buscaBinaria(pontos);
                lbBusca.setText(pos == -1 ? "Pontuação não encontrada"
                                : "Encontrada na posição " + (pos + 1));
            } catch (NumberFormatException ex) {
                lbBusca.setText("Digite um número");
            }
        });
    }

    public void exibirResultado(boolean venceu, int mapaJogado, int vida,
                                int monstros, int pontuacao, Ranking ranking) {

        this.ranking = ranking;

        if (!venceu) {
            lbTitulo.setIcon(new ImageIcon(derrota));
            lbPersonagens.setIcon(new ImageIcon(derrotaPac));
            lbResultado.setText("GAME OVER");
            btnAcao.setText("Jogar Novamente");
            mapaParaJogar = mapaJogado;
        } else if (mapaJogado == 1) {
            lbTitulo.setIcon(new ImageIcon(proxima));
            lbPersonagens.setIcon(new ImageIcon(proximaPac));
            lbResultado.setText("FASE 1 CONCLUÍDA!");
            btnAcao.setText("Ir para a Fase 2");
            mapaParaJogar = 2;
        } else {
            lbTitulo.setIcon(new ImageIcon(vitoria));
            lbPersonagens.setIcon(new ImageIcon(vitoriaPac));
            lbResultado.setText("VOCÊ VENCEU O JOGO!");
            btnAcao.setText("Jogar Novamente");
            mapaParaJogar = 1;
        }

        lbVida.setText("Vida restante: " + vida);
        lbMonstros.setText("Monstros derrotados: " + monstros);
        lbPontuacao.setText("Pontuação: " + pontuacao);

        lbBusca.setText(" ");
        campoBusca.setText("");

        atualizarRanking();
        revalidate();
        repaint();
    }

    private void atualizarRanking() {
        StringBuilder sb = new StringBuilder();
        Partida[] p = ranking.getPartidas();
        for (int i = 0; i < ranking.getQuantidade(); i++) {
            sb.append(String.format("%2dº %-10s %6d pts%n",
                    i + 1, p[i].getNome(), p[i].getPontuacao()));
        }
        areaRanking.setText(sb.length() == 0 ? "Nenhuma partida ainda." : sb.toString());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(fundo, 0, 0, getWidth(), getHeight(), this);
    }

    private void personalizarBotao(JButton botao) {
        botao.setFont(new Font("Monospaced", Font.BOLD, 15));
        botao.setForeground(new Color(255, 235, 150));
        botao.setBackground(new Color(12, 20, 65));
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createLineBorder(new Color(60, 180, 255), 2));
        botao.setOpaque(true);
    }

    private void personalizarTexto(JLabel texto) {
        texto.setFont(new Font("Monospaced", Font.BOLD, 18));
        texto.setForeground(new Color(255, 235, 150));
    }

    private Image carregar(String caminho, int largura) {
        Image img = new ImageIcon(getClass().getResource(caminho)).getImage();
        return img.getScaledInstance(largura, -1, Image.SCALE_FAST);
    }
}