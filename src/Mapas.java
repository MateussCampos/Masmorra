import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class Mapas extends JPanel {

    private Image fundo;
    private Image titulo;
    private JLabel lbtitulo;

    public Mapas(Jogo jogo) {
        setLayout(new BorderLayout());

        fundo = new ImageIcon(getClass().getResource("/imgs/TelaFundo.jpg")).getImage();
        titulo = new ImageIcon(getClass().getResource("/imgs/nome.png")).getImage();

        JPanel painel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(fundo, 0, 0, getWidth(), getHeight(), this);
            }
        };

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setOpaque(false);

        lbtitulo = new JLabel(new ImageIcon(titulo));
        lbtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel mapas = new JPanel(new GridLayout(1, 2, 30, 10));
        mapas.setOpaque(false);
        mapas.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ====== COLOCAR IMAGEM DO MAPA 1
        JPanel mapa1 = new JPanel(new BorderLayout(10, 10));
        personalizar(mapa1);
        mapa1.setPreferredSize(new Dimension(300, 350));

        JLabel img1 = new JLabel("COLOCAR IMAGEM DO MAPA 1", SwingConstants.CENTER);
        img1.setFont(new Font("Monospaced", Font.BOLD, 20));
        img1.setForeground(new Color(255, 235, 150));

        JButton btnMapa1 = new JButton("MAPA 1");
        personalizar(btnMapa1);
        btnMapa1.setFocusPainted(false);
        btnMapa1.addActionListener(e -> jogo.iniciarPartida(1));

        mapa1.add(img1, BorderLayout.CENTER);
        mapa1.add(btnMapa1, BorderLayout.SOUTH);

        // ====== COLOCAR IMAGEM DO MAPA 2
        JPanel mapa2 = new JPanel(new BorderLayout(10, 10));
        personalizar(mapa2);
        mapa2.setPreferredSize(new Dimension(300, 350));

        JLabel img2 = new JLabel("COLOCAR IMAGEM DO MAPA 2", SwingConstants.CENTER);
        img2.setFont(new Font("Monospaced", Font.BOLD, 20));
        img2.setForeground(new Color(255, 235, 150));

        JButton btnMapa2 = new JButton("MAPA 2");
        personalizar(btnMapa2);
        btnMapa2.setFocusPainted(false);
        btnMapa2.addActionListener(e -> jogo.iniciarPartida(2));

        mapa2.add(img2, BorderLayout.CENTER);
        mapa2.add(btnMapa2, BorderLayout.SOUTH);

        mapas.add(mapa1);
        mapas.add(mapa2);

        JButton voltar = new JButton("Voltar");
        personalizar(voltar);
        voltar.setAlignmentX(Component.CENTER_ALIGNMENT);
        voltar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        voltar.setFocusPainted(false);

        menu.add(lbtitulo);
        menu.add(Box.createVerticalStrut(55));
        menu.add(mapas);
        menu.add(Box.createVerticalStrut(40));
        menu.add(voltar);

        painel.add(menu);
        add(painel, BorderLayout.CENTER);

        voltar.addActionListener(e -> jogo.mostrarTelaInicial());
        btnMapa1.addActionListener(e->jogo.iniciarPartida(1));
        btnMapa2.addActionListener(e->jogo.iniciarPartida(2));
    }

    public void personalizar(JComponent c) {
        c.setFont(new Font("Monospaced", Font.BOLD, 20));
        c.setForeground(new Color(255, 235, 150));
        c.setBackground(new Color(12, 20, 65));
        c.setBorder(BorderFactory.createLineBorder(new Color(60, 180, 255), 2));
    }
}