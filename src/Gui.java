import java.awt.GridLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Gui
 */
public class Gui extends JFrame {
    public Gui() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 500);
        setLayout(new GridLayout());

        
        JLabel templ ;
        for (int i = 0; i < 10; i++) {
            templ= new JLabel();
            templ.setIcon(new ImageIcon(getClass().getResource("/imgs/piso.png")));
            add(templ);
            
        }

        setVisible(true);
    }

}