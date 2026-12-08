import javax.swing.ImageIcon;

/**
 * Eine Lok oder ein Wagen auf einem Gleis. Ein Zug besteht aus mehreren Wagon-Objekten
 * direkt hintereinander, die alle denselben Bewegungsvektor haben.
 */
public class Wagon extends MovableImage {

    int track;              // auf welchem Gleis (0 = oberstes)
    boolean isLoco;         // Lok vorne am Zug?
    boolean steam;          // Dampflok mit Rauch?
    boolean pantograph;     // E-Lok mit Stromabnehmer (Funken)?
    double chimneyX;        // Lage des Schornsteins von links im Bild
    boolean wasVisible;     // war im letzten Spielschritt im Bild (für das Signalhorn)

    public Wagon(ImageIcon icon, double x, double y, double speed, int track) {
        super(icon, x, y, speed, 0);
        this.track = track;
    }
}
