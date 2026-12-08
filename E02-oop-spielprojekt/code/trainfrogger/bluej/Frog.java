import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 * Der Frosch. Er springt immer genau ein Feld weit, verteilt auf HOP_TICKS Spielschritte.
 * Dafür nutzt er seinen Bewegungsvektor deltaPos: Für die Dauer eines Sprungs zeigt er
 * auf das Ziel, danach steht der Frosch wieder still.
 */
public class Frog extends MovableImage {

    final static int HOP_TICKS = 8;

    int hopTicks = 0;
    boolean visible = true;

    public Frog(double x, double y) {
        super("frosch.png", x, y);
    }

    public boolean isHopping() {
        return hopTicks > 0;
    }

    /** Startet einen Sprung um (dx, dy). Liefert false, wenn der Frosch noch in der Luft ist. */
    public boolean hop(double dx, double dy) {
        if (isHopping()) {
            return false;
        }
        setDeltaPos(new Vertex(dx / HOP_TICKS, dy / HOP_TICKS));
        hopTicks = HOP_TICKS;
        return true;
    }

    /** Stellt den Frosch sofort auf (x, y) und bricht einen Sprung ab. */
    public void place(double x, double y) {
        pos.setX(x);
        pos.setY(y);
        setDeltaPos(new Vertex(0, 0));
        hopTicks = 0;
    }

    /** Überschrieben: Bewegt sich nur, solange der Sprung dauert. */
    @Override
    public void move() {
        if (hopTicks > 0) {
            super.move();
            hopTicks--;
            if (hopTicks == 0) {
                setDeltaPos(new Vertex(0, 0));
                pos.setX(Math.round(pos.x));
                pos.setY(Math.round(pos.y));
            }
        }
    }

    /** Überschrieben: Schatten, und im Sprung hebt sich der Frosch und wird etwas größer. */
    @Override
    public void paintTo(Graphics g) {
        if (!visible) {
            return;
        }
        double t = 1 - hopTicks / (double) HOP_TICKS;           // 0 bis 1 während des Sprungs
        double lift = isHopping() ? Math.sin(Math.PI * t) : 0;  // 0 am Boden, 1 ganz oben
        Graphics2D g2 = (Graphics2D) g.create();
        int cx = (int) (pos.x + width / 2);
        int cy = (int) (pos.y + height / 2);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.35f));
        g2.setColor(Color.BLACK);
        int sw = (int) (30 - 8 * lift);
        g2.fillOval(cx - sw / 2, (int) (pos.y + height - 6), sw, 8);
        g2.setComposite(AlphaComposite.SrcOver);
        g2.translate(cx, cy - 12 * lift);
        double s = 1 + 0.22 * lift;
        g2.scale(s, s);
        icon.paintIcon(null, g2, (int) (-width / 2), (int) (-height / 2));
        g2.dispose();
    }
}
