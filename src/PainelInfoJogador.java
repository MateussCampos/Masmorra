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
    private JLabel lbBarra = new JLabel();
    private JLabel lbPontos = new JLabel();
    private JLabel lbInventario = new JLabel();

    public  PainelInfoJogador(){
        setLayout(new BorderLayout(10, 5));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createLineBorder(new Color(33,33,222)));
        setPreferredSize(new Dimension(1366, 90));

        JPanel linhaTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 8));
        linhaTopo.setOpaque(false);

        personalizar(lbBarra);
        personalizar(lbPontos);
        personalizar(lbBarra);

        JPanel linhaBaixo = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 4));
        linhaBaixo.setOpaque(false);
        personalizar(lbInventario);
        linhaBaixo.add(lbInventario);

        add(linhaTopo, BorderLayout.NORTH);
        add(linhaBaixo, BorderLayout.CENTER);
    }

    public void personalizar(JLabel label){
        label.setFont(new Font("Monospaced", Font.BOLD, 18));
        label.setForeground(new Color(255,255,0));
    }

    public void atualizar(int vida, int vidaMax, int pontos,String inventario ){
        lbvida.setText("VIDA: " + vida + "/" + vidaMax);
        lbPontos.setText("Pontos: " + pontos);

        int porcentagemVida;
        if(vidaMax == 0){
            porcentagemVida=0;
        }else{
            porcentagemVida = vida/vidaMax;
        }

        int cheio = porcentagemVida*10;
        if(cheio < 0){
            cheio = 0;
        }
        if(cheio > 10){
            cheio = 10;
        }

        String barra = "";

    }
}
