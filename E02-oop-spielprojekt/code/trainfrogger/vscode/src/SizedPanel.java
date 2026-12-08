import java.awt.Dimension;
import javax.swing.JPanel;

/**
 * Eine Zeichenfläche, die ihre Wunschgröße kennt (Buch 3.3).
 * Swing fragt beim pack() mit getPreferredSize() nach, wie viel Platz sie braucht.
 */
public class SizedPanel extends JPanel {

    int preferredWidth = 400;
    int preferredHeight = 300;

    public SizedPanel(int w, int h) {
        preferredWidth = w;
        preferredHeight = h;
    }

    public SizedPanel() {
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(preferredWidth, preferredHeight);
    }
}
