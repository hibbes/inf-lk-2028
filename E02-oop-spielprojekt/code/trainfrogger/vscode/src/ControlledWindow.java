import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

/**
 * Ein Fenster, das auf Fensterereignisse reagiert (Buch 5.5).
 * Verliert das Fenster den Fokus, hält der Timer an; kommt es zurück, läuft er weiter.
 */
public class ControlledWindow extends JFrame {

    SimpleAnimation p;

    public ControlledWindow(final SimpleAnimation p) {
        this.p = p;
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
                p.t.stop();
            }

            @Override
            public void windowActivated(WindowEvent e) {
                p.t.start();
            }
        });
        add(p);
        pack();
        setVisible(true);
    }
}
