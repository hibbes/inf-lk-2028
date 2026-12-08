/** Ein Oval in seinem umschließenden Rechteck (Buch 3.2.4). Stand nach Aufgabe 3 vom 19.11.: Konstruktoren mit super(...), area, toString und equals überschrieben. */
public class SimpleOval extends GeometricObject {

    public SimpleOval(double w, double h, Vertex pos) {
        super(w, h, pos);
    }

    public SimpleOval(double w, double h, double x, double y) {
        super(w, h, new Vertex(x, y));
    }

    @Override
    public double area() {
        return Math.PI * width * height / 4;
    }

    @Override
    public String toString() {
        return "SimpleOval(" + super.toString() + ")";
    }

    @Override
    public boolean equals(Object that) {
        return (that instanceof SimpleOval) && super.equals(that);
    }
}
