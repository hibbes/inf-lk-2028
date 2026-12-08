import java.awt.Color;
import java.awt.Graphics;

/** Ein Oval, das sich zeichnen kann (Buch 3.3.1, Farbe aus Aufgabe 3). */
public class PaintableOval extends SimpleOval implements Paintable {

    public PaintableOval(double w, double h, double x, double y) {
        super(w, h, x, y);
    }

    public PaintableOval(double w, double h, double x, double y, Color c) {
        this(w, h, x, y);
        color = c;
    }

    @Override
    public void paintTo(Graphics g) {
        g.setColor(color);
        g.fillOval((int) pos.x, (int) pos.y, (int) width, (int) height);
    }
}
