import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

public class PainelInfoJogador extends JPanel {

    private JLabel lbvida = new JLabel();
    private final JProgressBar barraVida = new JProgressBar(0, 100);;
    private JLabel lbPontos = new JLabel();
    private JLabel lbInventario = new JLabel();

    public PainelInfoJogador() {
        setLayout(new BorderLayout(10, 5));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createLineBorder(new Color(33, 33, 222)));
        setPreferredSize(new Dimension(1366, 90));

        JPanel linhaTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 8));
        linhaTopo.setOpaque(false);

        personalizar(lbvida);
        personalizar(lbPontos);
        barraVida.setPreferredSize(new Dimension(220, 20));
        barraVida.setStringPainted(true);
        linhaTopo.add(lbvida);
        linhaTopo.add(barraVida);
        linhaTopo.add(lbPontos);

        JPanel linhaBaixo = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 4));
        linhaBaixo.setOpaque(false);
        personalizar(lbInventario);
        linhaBaixo.add(lbInventario);

        add(linhaTopo, BorderLayout.NORTH);
        add(linhaBaixo, BorderLayout.CENTER);
    }

    public void personalizar(JLabel label) {
        label.setFont(new Font("Monospaced", Font.BOLD, 18));
        label.setForeground(new Color(255, 255, 0));
    }

    public void atualizar(int vida, int vidaMax, int pontos, String inventario) {
        lbvida.setText("VIDA: " + vida + "/" + vidaMax);
        lbPontos.setText("Pontos: " + pontos);

        int porcentagem = vidaMax <= 0 ? 0 : Math.max(0, Math.min(100, vida * 100 / vidaMax));

        barraVida.setValue(porcentagem);
        barraVida.setString(porcentagem + "%");
        lbInventario.setText("INVENTÁRIO: " + (inventario == null || inventario.isEmpty() ? "Vazio" : inventario));

    }
}
