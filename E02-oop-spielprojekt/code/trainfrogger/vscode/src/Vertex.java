/** Ein Punkt im zweidimensionalen Raum. Stand nach Mi 04.11. (sauberer Stand für Di 10.11.) */
public class Vertex {

    public double x;
    public double y;

    public Vertex(double xx, double yy) {
        x = xx;
        y = yy;
    }

    public String toString() {
        return "(" + x + "," + y + ")";
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    public Vertex skalarMult(double s) {
        return new Vertex(x * s, y * s);
    }

    public void skalarMultMod(double s) {
        x = s * x;
        y = s * y;
    }

    public Vertex add(Vertex v2) {
        return new Vertex(x + v2.x, y + v2.y);
    }

    public void addMod(Vertex v2) {
        x = x + v2.x;
        y = y + v2.y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean equals(Object thatObject) {
        if (thatObject instanceof Vertex) {
            Vertex that = (Vertex) thatObject;
            return this.x == that.x && this.y == that.y;
        }
        return false;
    }

    public Vertex sub(Vertex that) {
        return new Vertex(x - that.x, y - that.y);
    }

    public double distance(Vertex that) {
        return sub(that).length();
    }

    public Vertex normalized() {
        return skalarMult(1 / length());
    }
}
