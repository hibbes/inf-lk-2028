import javax.swing.ImageIcon;

/** Ein Bild, das sich bewegen kann (Buch 5.1). */
public class MovableImage extends GeometricImage implements GameObject {

    Vertex deltaPos = new Vertex(0, 0);

    public MovableImage(String name, double x, double y) {
        super(name, x, y);
    }

    public MovableImage(String name, double x, double y, double dX, double dY) {
        super(name, x, y);
        deltaPos = new Vertex(dX, dY);
    }

    /** Neu für TrainFrogger: mit fertig geladenem Bild (überladen, wie im Buch 5.6). */
    public MovableImage(ImageIcon icon, double x, double y, double dX, double dY) {
        super(icon, x, y);
        deltaPos = new Vertex(dX, dY);
    }

    @Override
    public Vertex getDeltaPos() {
        return deltaPos;
    }

    @Override
    public void setDeltaPos(Vertex v) {
        deltaPos = v;
    }

    @Override
    public boolean isLargerThan(GameObject that) {
        return getWidth() * getHeight() > that.getWidth() * that.getHeight();
    }

    // Aufgabe 1c
    @Override
    public void move() {
        pos.addMod(deltaPos);
    }

    @Override
    public void turn() {
        deltaPos.skalarMultMod(-1);
    }

    // Aufgabe 2
    @Override
    public boolean isLeftOf(GameObject that) {
        return this.getPos().x + this.getWidth() < that.getPos().x;
    }

    @Override
    public boolean isAbove(GameObject that) {
        return this.getPos().y + this.getHeight() < that.getPos().y;
    }

    @Override
    public boolean touches(GameObject that) {
        if (this.isLeftOf(that)) {
            return false;
        }
        if (that.isLeftOf(this)) {
            return false;
        }
        if (this.isAbove(that)) {
            return false;
        }
        if (that.isAbove(this)) {
            return false;
        }
        return true;
    }
}
