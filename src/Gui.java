import components.masmorra.Piso01;
import java.awt.GridLayout;
import javax.swing.JFrame;

/**
 * Gui
 */
public class Gui extends JFrame {
    public Gui() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 500);
        setLayout(new GridLayout());

        Piso01 p = new Piso01();
        char [][] piso = p.converterMapa();

        for (int i = 0; i < piso.length; i++) {
            System.out.println();
            for (int j = 0; j < piso[i].length; j++) {
                System.out.print(piso[i][j] + " ");
              
                
            }
        }
       

        setVisible(true);
    }

}