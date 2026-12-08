import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 * Ein Effekt-Teilchen: Rauch, Funken, Konfetti oder ein aufsteigender Text wie "+50".
 * Teilchen sind Paintable, aber keine GameObjects: Sie berühren nichts.
 */
public class Particle implements Paintable {

    Vertex pos;
    Vertex vel;
    double size;
    double grow;
    double gravity;
    int life;
    int maxLife;
    Color color;
    String text;

    public Particle(double x, double y, double vx, double vy, double size, Color color, int life) {
        pos = new Vertex(x, y);
        vel = new Vertex(vx, vy);
        this.size = size;
        this.color = color;
        this.life = life;
        maxLife = life;
    }

    /** Ein Text, der aufsteigt und verblasst. */
    public static Particle text(String text, double x, double y, Color color) {
        Particle p = new Particle(x, y, 0, -1.1, 22, color, 60);
        p.text = text;
        return p;
    }

    public void update() {
        pos.addMod(vel);
        vel.y = vel.y + gravity;
        size = Math.max(0, size + grow);
        life--;
    }

    public boolean isDead() {
        return life <= 0;
    }

    @Override
    public void paintTo(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        float alpha = (float) Math.max(0, Math.min(1, life / (double) maxLife));
        if (text != null) {
            alpha = (float) Math.min(1, 2.0 * life / maxLife);
        }
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha * color.getAlpha() / 255f));
        if (text != null) {
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, (int) size));
            int w = g2.getFontMetrics().stringWidth(text);
            g2.setColor(new Color(0, 0, 0, 160));
            g2.drawString(text, (int) pos.x - w / 2 + 2, (int) pos.y + 2);
            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue()));
            g2.drawString(text, (int) pos.x - w / 2, (int) pos.y);
        } else {
            g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue()));
            g2.fillOval((int) (pos.x - size / 2), (int) (pos.y - size / 2), (int) Math.ceil(size), (int) Math.ceil(size));
        }
        g2.dispose();
    }
}
