import java.awt.Graphics;
import java.awt.Graphics2D;

/** Eine Münze auf dem Gleis. Sie bewegt sich nicht, dreht sich aber. */
public class Coin extends MovableImage {

    double angle = Math.random() * Math.PI;

    public Coin(double x, double y) {
        super("muenze.png", x, y);
    }

    /** Überschrieben: Statt zu wandern, dreht sich die Münze ein Stück weiter. */
    @Override
    public void move() {
        angle = angle + 0.09;
    }

    /** Überschrieben: Die Drehung entsteht, weil das Bild in x-Richtung gestaucht wird. */
    @Override
    public void paintTo(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        double sx = Math.max(0.12, Math.abs(Math.cos(angle)));
        g2.translate(pos.x + width / 2, pos.y + height / 2 + Math.sin(angle * 2) * 2);
        g2.scale(sx, 1);
        icon.paintIcon(null, g2, (int) (-width / 2), (int) (-height / 2));
        g2.dispose();
    }
}
