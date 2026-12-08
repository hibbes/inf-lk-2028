import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

/** Eine Spielfläche mit beliebig vielen Spielobjekten (Buch 5.1). */
public class MovablePanel extends SizedPanel {

    List<GameObject> gos = new ArrayList<GameObject>();

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (GameObject go : gos) {
            go.paintTo(g);
        }
    }

    public void move() {
        for (GameObject go : gos) {
            go.move();
        }
    }

    public void doOnTick() {
        move();
        repaint();
    }
}
