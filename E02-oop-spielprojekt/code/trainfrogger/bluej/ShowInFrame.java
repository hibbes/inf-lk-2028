import javax.swing.JComponent;
import javax.swing.JFrame;

/**
 * Zeigt eine Komponente in einem eigenen Fenster (Buch 3.3).
 * pack() fragt die Komponente nach ihrer Wunschgröße und passt das Fenster daran an.
 */
public class ShowInFrame {

    public static void show(String title, JComponent c) {
        JFrame f = new JFrame(title);
        f.add(c);
        f.pack();
        f.setVisible(true);
    }

    public static void show(JComponent c) {
        show("", c);
    }
}
