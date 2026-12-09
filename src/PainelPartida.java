import controle.ControlePartida;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;


public class PainelPartida extends JPanel {
    private final ControlePartida controle;
    private final PainelInfoJogador info = new PainelInfoJogador();
    private final JPanel grade = new JPanel();
    private final JLabel mensagem = new JLabel(" ");
    private final JTextArea eventos = new JTextArea(8, 25);
    private boolean dialogoFinalExibido;
    private final Jogo jogo;

    public PainelPartida(int numeroMapa, Jogo jogo) {
        this.jogo = jogo;
        controle = new ControlePartida(numeroMapa);
        setLayout(new BorderLayout(8, 8));
        setBackground(Color.BLACK);
        add(info, BorderLayout.NORTH);

        grade.setBackground(Color.BLACK);
        grade.setLayout(new GridLayout(controle.getMapa().length, controle.getMapa()[0].length, 1, 1));
        add(grade, BorderLayout.CENTER);

        JPanel lateral = new JPanel(new BorderLayout(5, 5));
        lateral.setBackground(new Color(20, 20, 35));
        eventos.setEditable(false);
        eventos.setLineWrap(true);
        eventos.setWrapStyleWord(true);
        lateral.add(new JLabel("  EVENTOS RECENTES", JLabel.LEFT), BorderLayout.NORTH);
        lateral.add(new JScrollPane(eventos), BorderLayout.CENTER);
        JPanel botoes = new JPanel(new GridLayout(0, 1, 5, 5));
        JButton desfazer = new JButton("Desfazer movimento (U)");
        JButton pocao = new JButton("Usar poção (I)");
        JButton espada = new JButton("Equipar espada");
        JButton atacar = new JButton("Atacar monstro (Espaço)");
        JButton verHistorico = new JButton("Histórico completo");
        desfazer.addActionListener(e -> {
            controle.desfazerMovimento();
            atualizar();
        });
        pocao.addActionListener(e -> {
            controle.usarPocao();
            atualizar();
        });
        espada.addActionListener(e -> {
            controle.usarEspada();
            atualizar();
        });
        atacar.addActionListener(e -> {
            controle.atacarMonstroAdjacente();
            atualizar();
        });
        verHistorico.addActionListener(
                e -> JOptionPane.showMessageDialog(this, controle.getHistoricoEventos().listarCronologico(),
                        "Histórico da partida", JOptionPane.INFORMATION_MESSAGE));
        botoes.add(desfazer);
        botoes.add(pocao);
        botoes.add(espada);
        botoes.add(atacar);
        botoes.add(verHistorico);
        lateral.add(botoes, BorderLayout.SOUTH);
        lateral.setPreferredSize(new Dimension(300, 600));
        add(lateral, BorderLayout.EAST);

        mensagem.setForeground(Color.YELLOW);
        mensagem.setFont(new Font("Monospaced", Font.BOLD, 14));
        mensagem.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(mensagem, BorderLayout.SOUTH);
        configurarTeclas();
        atualizar();
    }

    private void configurarTeclas() {

        registrarTecla("W", 'W');
        registrarTecla("UP", 'W');
        registrarTecla("S", 'S');
        registrarTecla("DOWN", 'S');
        registrarTecla("A", 'A');
        registrarTecla("LEFT", 'A');
        registrarTecla("D", 'D');
        registrarTecla("RIGHT", 'D');
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('U'), "undo");
        getActionMap().put("undo", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                controle.desfazerMovimento();
                atualizar();
            }
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('I'), "item");
        getActionMap().put("item", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                controle.usarPocao();
                atualizar();
            }
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "atacar");
        getActionMap().put("atacar", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                controle.atacarMonstroAdjacente();
                atualizar();
            }
        });
    }

    private void registrarTecla(String tecla, char direcao) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(tecla), "mover" + tecla);
        getActionMap().put("mover" + tecla, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                boolean moveu = controle.mover(direcao);

                // --------- DEBUG MOV

                // System.out.println(
                //         "direcao=" + direcao
                //                 + ", moveu=" + moveu
                //                 + ", pos=(" + controle.getJogador().getPositionX()
                //                 + ", " + controle.getJogador().getPositionY() + ")"
                //                 + ", mensagem=" + controle.getUltimaMensagem());

                // -----------
               
                showTerminalMap(controle.getMapa());
                atualizar();
            }
        });
    }

    private void atualizar() {
        char[][] mapa = controle.getMapa();
        grade.removeAll();
        for (int y = 0; y < mapa.length; y++) {
            for (int x = 0; x < mapa[y].length; x++) {
                char c = mapa[y][x];
                JLabel celula = new JLabel(String.valueOf(c), JLabel.CENTER);
                celula.setOpaque(true);
                celula.setFont(new Font("Monospaced", Font.BOLD, 14));
                celula.setForeground(corTexto(c));
                celula.setBackground(c == '#' ? new Color(55, 55, 65) : new Color(15, 15, 20));
                celula.setBorder(BorderFactory.createLineBorder(new Color(35, 35, 45)));
                grade.add(celula);
            }
        }
        info.atualizar(controle.getJogador().getVida(), controle.getJogador().getVidaMaxima(),
                controle.getJogador().getPontos(), controle.getInventario().exibirInventario());
        mensagem.setText(controle.getUltimaMensagem() + "   |   WASD/setas: mover | U: desfazer | I: poção | Espaço: atacar");
        eventos.setText(controle.getHistoricoEventos().listarRecentes(8));
        grade.revalidate();
        grade.repaint();
        if (controle.isFinalizada() && !dialogoFinalExibido) {
            dialogoFinalExibido = true;
            jogo.finalizarPartida(controle);
        }

    }

    private Color corTexto(char c) {
        switch (c) {
            case 'P':
                return Color.CYAN;
            case 'M':
            case 'B':
                return Color.RED;
            case 'T':
                return Color.YELLOW;
            case 'C':
                return Color.ORANGE;
            case 'E':
                return Color.GREEN;
            default:
                return new Color(210, 210, 210);
        }
    }

    public void showTerminalMap(char[][] mapa) {
        System.out.println("\nvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv");
        for (int i = 0; i < mapa.length; i++) {
            System.out.println();
            for (int j = 0; j < mapa[i].length; j++) {
                System.out.print(mapa[i][j]);

            }
        }

    }

 

    
}
