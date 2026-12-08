import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

/**
 * Der Timer ist ein unsichtbarer Knopf, den Swing alle 16 Millisekunden drückt (Buch 5.4).
 * Sein ActionListener ruft bei jedem Druck doOnTick() auf: Das ist ein Spielschritt.
 */
public class SimpleAnimation extends MovablePanel {

    Timer t = new Timer(16, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            doOnTick();
        }
    });

    public SimpleAnimation() {
        t.start();
    }

    public static void main(String[] args) {
        MovablePanel p = new SimpleAnimation();
        p.gos.add(new MovableImage("frosch.png", 0, 0, 1, 1));
        p.gos.add(new MovableImage("lok.png", 300, 200, -1, -1));
        ShowInFrame.show(p);
    }
}
