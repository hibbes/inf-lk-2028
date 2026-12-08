import java.awt.Graphics;

/** Zeigt ein Paintable-Objekt im Fenster (Buch 3.3.1). */
public class PaintablePanel extends SizedPanel {

    Paintable pa;

    public PaintablePanel(Paintable pa) {
        this.pa = pa;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        pa.paintTo(g);
    }

    /** Aufgabe 2c: zwei Ovale in zwei Fenstern. */
    public static void main(String[] args) {
        ShowInFrame.show("Oval 1", new PaintablePanel(new PaintableOval(160, 80, 40, 30)));
        ShowInFrame.show("Oval 2", new PaintablePanel(new PaintableOval(30, 30, 300, 200)));
    }
}
