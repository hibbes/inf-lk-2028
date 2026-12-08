import java.awt.Graphics;
import javax.swing.ImageIcon;

/** Ein Bild als Figur (Buch 3.4.3): Breite und Höhe kommen vom Bild. */
public class GeometricImage extends GeometricObject implements Paintable {

    ImageIcon icon;

    public GeometricImage(String fileName, double x, double y) {
        super(new Vertex(x, y));
        icon = new ImageIcon(getClass().getClassLoader().getResource(fileName));
        width = icon.getIconWidth();
        height = icon.getIconHeight();
    }

    /** Neu für TrainFrogger: Das Bild ist schon geladen (überladener Konstruktor, wie im Buch 5.6). */
    public GeometricImage(ImageIcon icon, double x, double y) {
        super(new Vertex(x, y));
        this.icon = icon;
        width = icon.getIconWidth();
        height = icon.getIconHeight();
    }

    @Override
    public void paintTo(Graphics g) {
        icon.paintIcon(null, g, (int) pos.x, (int) pos.y);
    }

    public static void main(String[] args) {
        GeometricImage frosch = new GeometricImage("frosch.png", 180, 130);
        System.out.println(frosch.width + " " + frosch.height);
        ShowInFrame.show("Frosch", new PaintablePanel(frosch));
    }
}
