
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TelaInicial extends JPanel {

    private Image fundo;
    private Image titulo;

    private JButton btnPartida = new JButton("Nova Partida");
    private JButton btnRanking = new JButton("Ranking");
    private JButton btnSair = new JButton("Sair");

    private JLabel lbtitulo;

    public TelaInicial(Jogo jogo) {

        setLayout(new BorderLayout());

        fundo = new ImageIcon(
                getClass().getResource("/imgs/TelaFundo.jpg")
        ).getImage();

        titulo = new ImageIcon(
                getClass().getResource("/imgs/nome.png")
        ).getImage();

        JPanel painel = new JPanel(new GridBagLayout()) {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(fundo, 0, 0,
                        getWidth(), getHeight(), this);
            }
        };

        JPanel menu = new JPanel();

        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setOpaque(false);

        lbtitulo = new JLabel(new ImageIcon(titulo));
        lbtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnPartida.setPreferredSize(new Dimension(300, 60));
        btnPartida.setMaximumSize(new Dimension(300, 60));
        btnPartida.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnRanking.setPreferredSize(new Dimension(300, 60));
        btnRanking.setMaximumSize(new Dimension(300, 60));
        btnRanking.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnSair.setPreferredSize(new Dimension(300, 60));
        btnSair.setMaximumSize(new Dimension(300, 60));
        btnSair.setAlignmentX(Component.CENTER_ALIGNMENT);

        personalizarBotao(btnPartida);
        personalizarBotao(btnRanking);
        personalizarBotao(btnSair);

        menu.add(lbtitulo);
        menu.add(Box.createVerticalStrut(55));

        menu.add(btnPartida);
        menu.add(Box.createVerticalStrut(30));

        menu.add(btnRanking);
        menu.add(Box.createVerticalStrut(30));

        menu.add(btnSair);

        painel.add(menu);

        add(painel, BorderLayout.CENTER);

        btnSair.addActionListener(e -> System.exit(0));
        btnPartida.addActionListener(e-> jogo.mostrarSelecaoMapa());
        btnRanking.addActionListener(e->{
           // new TelaRanking(jogo).setVisible(true);
        });
    }

    public void personalizarBotao(JButton botao) {

        botao.setFont(new Font("Monospaced", Font.BOLD, 20));

        botao.setForeground(new Color(255, 235, 150));

        botao.setBackground(new Color(12, 20, 65));

        botao.setFocusPainted(false);

        botao.setBorder(BorderFactory.createLineBorder(
                new Color(60, 180, 255), 2
        ));
    }
}
