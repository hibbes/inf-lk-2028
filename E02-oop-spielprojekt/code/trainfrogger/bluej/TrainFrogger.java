import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.prefs.Preferences;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;
import static java.awt.event.KeyEvent.*;

/**
 * TrainFrogger: Der Frosch will über sechs Gleise zu den Seerosen im Teich (Buch 5.6).
 *
 * Aufbau wie im Buch: TrainFrogger ist ein AnimationPanel. Der Timer aus SimpleAnimation
 * ruft in jedem Spielschritt doOnTick() auf: move(), doChecks(), repaint().
 * Die Spielregeln stehen in doChecks(). Neu gegenüber dem Buch: Punkte, Leben, Zeit,
 * Seerosen als Ziel, Level, Münzen, Signale, Effekte und Ton.
 *
 * Starten: Rechtsklick auf TrainFrogger, void main(String[] args).
 */
public class TrainFrogger extends AnimationPanel {

    // ===================== Konstanten =====================

    final static int TRACK_HEIGHT = 72;         // Höhe einer Reihe (Buch: 75)
    final static int TRACK_NUMBER = 6;          // Anzahl der Gleise (Buch: 5)
    final static int HUD_HEIGHT = 48;           // Anzeigeleiste oben
    final static int FIELD_WIDTH = 960;
    final static int START_ROW = TRACK_NUMBER + 1;  // Reihe 0 ist der Teich, darunter die Gleise, ganz unten die Wiese
    final static int HOP_X = 48;                // so weit springt der Frosch zur Seite
    final static int PADS = 5;                  // Seerosen im Teich
    final static int PAD_SPACING = 192;
    final static int TIME_MAX = 1800;           // Spielschritte pro Versuch, etwa 30 Sekunden

    // Spielzustände
    final static int TITLE = 0, PLAYING = 1, DYING = 2, LEVEL_DONE = 3, GAME_OVER = 4, PAUSED = 5;

    // ===================== Felder =====================

    // Wie im Buch: Geschwindigkeit und Abstand der Züge
    double maxSpeed = 2.4;
    double minSpeed = 0.9;
    int minSpace = 200;
    int maxSpace = 520;

    Frog frog;
    int[] fillings = new int[TRACK_NUMBER];         // Länge aller Züge und Lücken je Gleis (Buch)
    double[] trackSpeed = new double[TRACK_NUMBER];
    boolean[] warning = new boolean[TRACK_NUMBER];  // naht gleich ein Zug?
    boolean[] padFilled = new boolean[PADS];
    List<Particle> particles = new ArrayList<Particle>();

    int state = TITLE;
    int stateBeforePause;
    int stateTicks;      // zählt in DYING und LEVEL_DONE herunter
    int tick;            // zählt alle Spielschritte
    int score;
    int lives;
    int level = 1;
    int timeLeft = TIME_MAX;
    int furthest;        // wie viele Reihen der Frosch in diesem Versuch schon geschafft hat
    int shake;           // Wackeln des Bildes nach einem Unfall
    int highscore = loadRecord();
    boolean newRecord;

    // Schwierigkeit, wird im Menü gesetzt
    double difficulty = 1.0;
    int startLives = 3;
    int padTolerance = 56;
    int extraWagons = 0;

    boolean showHitboxes = false;
    boolean ready = false;
    Sound sound = new Sound();
    Random random = new Random();
    Map<String, ImageIcon> icons = new HashMap<String, ImageIcon>();
    ImageIcon frogIcon = loadIcon("frosch.png");
    BufferedImage background;
    BufferedImage vignette;

    // ===================== Aufbau =====================

    public TrainFrogger() {
        super();
        setBackground(new Color(30, 40, 30));
        preferredWidth = FIELD_WIDTH;
        preferredHeight = HUD_HEIGHT + (TRACK_NUMBER + 2) * TRACK_HEIGHT;
        frog = new Frog(startX(), frogY(START_ROW));
        frog.visible = false;

        // Tastatur, wie im Buch als anonyme Unterklasse von KeyAdapter
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case VK_LEFT:
                    case VK_A:
                        hop(-HOP_X, 0);
                        break;
                    case VK_RIGHT:
                    case VK_D:
                        hop(HOP_X, 0);
                        break;
                    case VK_UP:
                    case VK_W:
                        hop(0, -TRACK_HEIGHT);
                        break;
                    case VK_DOWN:
                    case VK_S:
                        hop(0, TRACK_HEIGHT);
                        break;
                    case VK_ENTER:
                    case VK_SPACE:
                        if (state == TITLE || state == GAME_OVER) {
                            newGame();
                        }
                        break;
                    case VK_P:
                    case VK_ESCAPE:
                        togglePause();
                        break;
                    case VK_M:
                        sound.on = !sound.on;
                        break;
                    case VK_H:
                        showHitboxes = !showHitboxes;
                        break;
                    case VK_N:
                        newGame();
                        break;
                    default:
                        break;
                }
            }
        });

        // Ein Mausklick holt die Tastatur zurück ins Spielfeld
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
            }
        });

        background = paintBackground();
        vignette = paintVignette();
        reset();
        frog.visible = false;
        setFocusable(true);
        requestFocusInWindow();
        ready = true;
    }

    ImageIcon loadIcon(String fileName) {
        return new ImageIcon(getClass().getClassLoader().getResource(fileName));
    }

    /** Lädt jedes Bild nur einmal. Für Fahrt nach rechts gibt es ein gespiegeltes Bild mit "-r". */
    ImageIcon icon(String name, boolean facingRight) {
        String file = name + (facingRight ? "-r" : "") + ".png";
        if (!icons.containsKey(file)) {
            icons.put(file, loadIcon(file));
        }
        return icons.get(file);
    }

    // ===================== Geometrie =====================

    static int rowTop(int row) {
        return HUD_HEIGHT + row * TRACK_HEIGHT;
    }

    static int frogY(int row) {
        return rowTop(row) + 16;
    }

    /** Oberkante der Schiene auf einem Gleis. */
    static int railY(int track) {
        return rowTop(track + 1) + TRACK_HEIGHT - 12;
    }

    static int startX() {
        return FIELD_WIDTH / 2 - 20;
    }

    static int padCenterX(int i) {
        return FIELD_WIDTH / 2 + (i - PADS / 2) * PAD_SPACING;
    }

    int frogRow() {
        return (int) ((frog.getPos().y - HUD_HEIGHT) / TRACK_HEIGHT);
    }

    /** Wie im Buch: Länge aller Züge und Lücken auf dem Gleis bei der Höhe y. */
    int getFill(double y) {
        return fillings[(int) ((y - HUD_HEIGHT) / TRACK_HEIGHT) - 1];
    }

    double speedFactor() {
        return difficulty * Math.min(2.2, 1 + 0.15 * (level - 1));
    }

    // ===================== Gleise mit Zügen füllen (Buch) =====================

    void addTracks() {
        for (int i = 0; i < TRACK_NUMBER; i++) {
            addTrains(i);
        }
    }

    void addTrains(int trackNr) {
        double speed = (minSpeed + Math.random() * (maxSpeed - minSpeed)) * speedFactor();
        if (trackNr % 2 == 0) {
            speed = -speed;    // Gleise abwechselnd nach links und nach rechts
        }
        trackSpeed[trackNr] = speed;
        int filled = 0;
        while (filled < preferredWidth + 300) {
            filled = addTrain(trackNr, filled, speed);
            filled = filled + minSpace + (int) (Math.random() * (maxSpace - minSpace));
        }
        fillings[trackNr] = filled;
    }

    /** Setzt einen ganzen Zug ab Position x aufs Gleis und liefert das Ende des Zugs. */
    int addTrain(int trackNr, int x, double speed) {
        boolean right = speed > 0;
        int wagons = random.nextInt(2) + Math.min(2, extraWagons + (level - 1) / 2);
        List<String> names = new ArrayList<String>();      // von vorne nach hinten
        String loco;
        int kind = random.nextInt(9);
        if (kind < 2) {
            loco = "dampflok";
            addWagons(names, wagons + 1, "wagen-personen", "wagen-holz", "wagen-kessel");
        } else if (kind < 4) {
            loco = "e-lok";
            addWagons(names, wagons + 1, "wagen-personen", "wagen-container");
        } else if (kind < 6) {
            loco = "diesel";
            addWagons(names, wagons + 1, "wagen-container", "wagen-kessel", "wagen-holz");
        } else if (kind < 8) {
            loco = "ice";
            for (int i = 0; i < wagons; i++) {
                names.add("ice-wagen");
            }
            names.add("ice*");      // hinterer Triebkopf, schaut nach hinten
        } else {
            loco = "lok";           // die Lok aus unserem Unterricht
            addWagons(names, Math.min(1, wagons), "wagen-personen");
        }
        names.add(0, loco);

        // Für Fahrt nach rechts steht die Lok rechts, also von hinten nach vorne aufbauen.
        int n = names.size();
        for (int k = 0; k < n; k++) {
            int i = right ? n - 1 - k : k;
            String name = names.get(i);
            boolean backwards = name.endsWith("*");
            if (backwards) {
                name = name.substring(0, name.length() - 1);
            }
            ImageIcon ic = icon(name, right != backwards);
            Wagon w = new Wagon(ic, x, railY(trackNr) + 1 - ic.getIconHeight(), speed, trackNr);
            if (i == 0) {
                w.isLoco = true;
                w.steam = name.equals("dampflok") || name.equals("lok");
                w.pantograph = name.equals("e-lok");
                double chimney = name.equals("lok") ? 16 : 17;
                w.chimneyX = right ? w.getWidth() - chimney : chimney;
            }
            gos.add(w);
            x = x + (int) w.getWidth();
        }
        return x;
    }

    void addWagons(List<String> names, int count, String... kinds) {
        for (int i = 0; i < count; i++) {
            names.add(kinds[random.nextInt(kinds.length)]);
        }
    }

    void addCoins() {
        int count = Math.min(6, 2 + level);
        List<String> used = new ArrayList<String>();
        while (count > 0) {
            int row = 1 + random.nextInt(TRACK_NUMBER);
            int col = random.nextInt(19) - 9;
            if (!used.contains(row + "/" + col)) {
                used.add(row + "/" + col);
                gos.add(new Coin(startX() + col * HOP_X + 10, rowTop(row) + 26));
                count--;
            }
        }
    }

    // ===================== Spielablauf =====================

    /** Wie im Buch: Frosch zurück an den Start. */
    void resetFrog() {
        frog.place(startX(), frogY(START_ROW));
        frog.visible = true;
        timeLeft = TIME_MAX;
        furthest = 0;
    }

    /** Wie im Buch: Gleise neu belegen, Münzen verteilen, Frosch zuletzt (er liegt oben). */
    void reset() {
        gos = new LinkedList<GameObject>();
        Arrays.fill(padFilled, false);
        addCoins();
        addTracks();
        gos.add(frog);
        resetFrog();
    }

    void newGame() {
        score = 0;
        lives = startLives;
        level = 1;
        newRecord = false;
        particles.clear();
        reset();
        state = PLAYING;
        sound.play(sound.start);
        requestFocusInWindow();
    }

    void showTitle() {
        level = 1;
        reset();
        frog.visible = false;
        state = TITLE;
    }

    void togglePause() {
        if (state == PAUSED) {
            state = stateBeforePause;
        } else if (state == PLAYING || state == DYING || state == LEVEL_DONE) {
            stateBeforePause = state;
            state = PAUSED;
        }
    }

    void hop(double dx, double dy) {
        if (state != PLAYING) {
            return;
        }
        double nx = frog.getPos().x + dx;
        double ny = frog.getPos().y + dy;
        if (nx < 0 || nx + frog.getWidth() > preferredWidth || ny < HUD_HEIGHT || ny > frogY(START_ROW)) {
            return;
        }
        if (frog.hop(dx, dy)) {
            sound.play(sound.hop);
        }
    }

    // ===================== Ein Spielschritt =====================

    /** Wie im AnimationPanel, dazu Pause und Effekte. */
    @Override
    public void doOnTick() {
        if (!ready) {
            return;
        }
        tick++;
        if (state == PAUSED) {
            repaint();
            return;
        }
        super.doOnTick();     // move(), doChecks(), repaint()
        updateEffects();
    }

    /** Die Spielregeln (Buch 5.6, erweitert). */
    @Override
    public void doChecks() {
        Arrays.fill(warning, false);
        List<GameObject> collected = new ArrayList<GameObject>();
        for (GameObject go : gos) {
            if (go != frog) {
                // Berührt der Frosch etwas? Münze einsammeln, Lok: Unfall.
                if (state == PLAYING && frog.visible && go.touches(frog)) {
                    if (go instanceof Coin) {
                        collected.add(go);
                    } else {
                        frogDies("AUTSCH!", true);
                    }
                }
                // Wie im Buch: Wer hinausgefahren ist, reiht sich am anderen Ende wieder ein.
                if (go.getDeltaPos().x > 0 && go.getPos().x > preferredWidth) {
                    go.getPos().addMod(new Vertex(-getFill(go.getPos().y), 0));
                } else if (go.getDeltaPos().x < 0 && go.getPos().x + go.getWidth() < 0) {
                    go.getPos().addMod(new Vertex(getFill(go.getPos().y), 0));
                }
                if (go instanceof Wagon) {
                    trainEffects((Wagon) go);
                }
            }
        }
        // Erst nach der Schleife entfernen, sonst gibt es eine ConcurrentModificationException (Buch 5.4).
        for (GameObject go : collected) {
            gos.remove(go);
            score = score + 25;
            sound.play(sound.coin);
            burst(go.getPos().x + 10, go.getPos().y + 10, 14, new Color(255, 215, 60), 2.5, 30);
            particles.add(Particle.text("+25", go.getPos().x + 10, go.getPos().y - 4, new Color(255, 225, 90)));
        }
        if (state == PLAYING) {
            checkFrog();
        }
    }

    void checkFrog() {
        timeLeft--;
        if (timeLeft <= 0) {
            frogDies("ZEIT UM!", true);
            return;
        }
        if (frog.isHopping()) {
            return;
        }
        int row = frogRow();
        int rowsUp = START_ROW - row;
        if (rowsUp > furthest) {
            score = score + 10 * (rowsUp - furthest);
            furthest = rowsUp;
        }
        if (row == 0) {
            reachPond();
        }
    }

    void reachPond() {
        double cx = frog.getPos().x + frog.getWidth() / 2;
        int best = 0;
        for (int i = 1; i < PADS; i++) {
            if (Math.abs(padCenterX(i) - cx) < Math.abs(padCenterX(best) - cx)) {
                best = i;
            }
        }
        if (padFilled[best] || Math.abs(padCenterX(best) - cx) > padTolerance) {
            frogDies("PLATSCH!", false);
            return;
        }
        padFilled[best] = true;
        int points = 50 + timeLeft / 30;
        score = score + points;
        sound.play(sound.goal);
        double py = rowTop(0) + TRACK_HEIGHT / 2;
        confetti(padCenterX(best), py, 40);
        particles.add(Particle.text("+" + points, padCenterX(best), py - 18, new Color(170, 255, 140)));
        boolean all = true;
        for (boolean b : padFilled) {
            all = all && b;
        }
        if (all) {
            levelDone();
        } else {
            resetFrog();
        }
    }

    void frogDies(String message, boolean crash) {
        state = DYING;
        stateTicks = 75;
        lives--;
        frog.visible = false;
        double x = frog.getPos().x + 20;
        double y = frog.getPos().y + 20;
        if (crash) {
            shake = 18;
            sound.play(sound.crash);
            burst(x, y, 34, new Color(70, 170, 60), 4.5, 45);
            burst(x, y, 16, new Color(40, 110, 40), 3, 50);
            smoke(x, y, 10);
        } else {
            sound.play(sound.splash);
            for (int i = 0; i < 36; i++) {
                double a = Math.PI + Math.random() * Math.PI;
                Particle p = new Particle(x, y, Math.cos(a) * 2.6 * Math.random(), Math.sin(a) * 4.5 * Math.random() - 1,
                                          4 + Math.random() * 4, new Color(150, 210, 255), 40);
                p.gravity = 0.22;
                particles.add(p);
            }
        }
        particles.add(Particle.text(message, x, Math.max(y - 20, HUD_HEIGHT + 30), crash ? new Color(255, 110, 90) : new Color(140, 200, 255)));
    }

    void levelDone() {
        state = LEVEL_DONE;
        stateTicks = 200;
        frog.visible = false;
        int bonus = 100 * level;
        score = score + bonus;
        sound.play(sound.level);
    }

    void gameOver() {
        state = GAME_OVER;
        if (score > highscore) {
            highscore = score;
            newRecord = true;
            saveRecord(highscore);
        }
        sound.play(sound.gameOver);
    }

    void updateEffects() {
        Iterator<Particle> it = particles.iterator();
        while (it.hasNext()) {
            Particle p = it.next();
            p.update();
            if (p.isDead()) {
                it.remove();
            }
        }
        if (shake > 0) {
            shake--;
        }
        if (state == DYING) {
            stateTicks--;
            if (stateTicks <= 0) {
                if (lives <= 0) {
                    gameOver();
                } else {
                    resetFrog();
                    state = PLAYING;
                }
            }
        } else if (state == LEVEL_DONE) {
            stateTicks--;
            if (stateTicks % 14 == 0) {
                confetti(120 + Math.random() * (FIELD_WIDTH - 240), 140 + Math.random() * 260, 46);
            }
            if (stateTicks <= 0) {
                level++;
                reset();
                state = PLAYING;
            }
        }
    }

    /** Rauch, Funken, Signalhorn und Warnsignal für eine Lok oder einen Wagen. */
    void trainEffects(Wagon w) {
        if (!w.isLoco) {
            return;
        }
        double x = w.getPos().x;
        boolean visible = x < preferredWidth && x + w.getWidth() > 0;
        if (visible && w.steam && (tick + w.track) % 6 == 0) {
            Particle p = new Particle(x + w.chimneyX, w.getPos().y + 2, -w.getDeltaPos().x * 0.3 + Math.random() * 0.4 - 0.2,
                                      -0.6 - Math.random() * 0.5, 7, new Color(235, 235, 235, 170), 55);
            p.grow = 0.32;
            particles.add(p);
        }
        if (visible && w.pantograph && Math.random() < 0.012) {
            burst(x + w.getWidth() / 2, w.getPos().y + 2, 6, new Color(190, 235, 255), 1.6, 14);
        }
        if (visible && !w.wasVisible && state == PLAYING && Math.random() < 0.18) {
            sound.play(sound.horn);
        }
        w.wasVisible = visible;
        if (w.getDeltaPos().x < 0 && x > preferredWidth && x < preferredWidth + 280) {
            warning[w.track] = true;
        }
        if (w.getDeltaPos().x > 0 && x + w.getWidth() < 0 && x + w.getWidth() > -280) {
            warning[w.track] = true;
        }
    }

    void burst(double x, double y, int count, Color color, double speed, int life) {
        for (int i = 0; i < count; i++) {
            double a = Math.random() * 2 * Math.PI;
            double v = speed * (0.3 + Math.random());
            Particle p = new Particle(x, y, Math.cos(a) * v, Math.sin(a) * v, 3 + Math.random() * 4, color, life);
            p.gravity = 0.08;
            particles.add(p);
        }
    }

    void confetti(double x, double y, int count) {
        Color[] colors = {new Color(255, 90, 90), new Color(255, 210, 60), new Color(90, 220, 120),
                          new Color(90, 170, 255), new Color(220, 120, 255)};
        for (int i = 0; i < count; i++) {
            double a = Math.random() * 2 * Math.PI;
            double v = 1.5 + Math.random() * 3.5;
            Particle p = new Particle(x, y, Math.cos(a) * v, Math.sin(a) * v - 1.5, 4 + Math.random() * 3,
                                      colors[random.nextInt(colors.length)], 50 + random.nextInt(30));
            p.gravity = 0.09;
            particles.add(p);
        }
    }

    void smoke(double x, double y, int count) {
        for (int i = 0; i < count; i++) {
            Particle p = new Particle(x, y, Math.random() * 2 - 1, -Math.random() * 1.2, 10, new Color(90, 90, 90, 150), 60);
            p.grow = 0.5;
            particles.add(p);
        }
    }

    // ===================== Zeichnen =====================

    @Override
    public void paintComponent(Graphics g) {
        if (background == null) {
            super.paintComponent(g);
            return;
        }
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, getWidth(), getHeight());

        int sx = shake > 0 ? random.nextInt(shake + 1) - shake / 2 : 0;
        int sy = shake > 0 ? random.nextInt(shake + 1) - shake / 2 : 0;
        g2.translate(sx, sy);
        g2.drawImage(background, 0, 0, null);
        paintWater(g2);
        paintPads(g2);
        for (GameObject go : gos) {          // wie im MovablePanel
            go.paintTo(g2);
        }
        paintSignals(g2);
        for (Particle p : particles) {
            p.paintTo(g2);
        }
        if (showHitboxes) {
            paintHitboxes(g2);
        }
        g2.translate(-sx, -sy);

        g2.drawImage(vignette, 0, 0, null);
        paintHud(g2);
        if (state == TITLE) {
            paintTitle(g2);
        } else if (state == PAUSED) {
            paintCenterBox(g2, "PAUSE", "P drücken: weiter", new Color(255, 255, 255), new Color(160, 200, 255));
        } else if (state == LEVEL_DONE) {
            paintCenterBox(g2, "LEVEL " + level + " GESCHAFFT!", "+" + (100 * level) + " Bonus  ·  Die Züge werden schneller ...",
                           new Color(255, 240, 120), new Color(255, 170, 40));
        } else if (state == GAME_OVER) {
            paintGameOver(g2);
        }
        Toolkit.getDefaultToolkit().sync();
    }

    void paintWater(Graphics2D g2) {
        int top = rowTop(0) + 8;
        g2.setColor(new Color(255, 255, 255, 55));
        g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int i = 0; i < 26; i++) {
            int x = (int) ((i * 137 + tick * (0.3 + (i % 3) * 0.15)) % (FIELD_WIDTH + 60)) - 30;
            int y = top + 6 + (i * 23) % (TRACK_HEIGHT - 26);
            g2.drawArc(x, y, 22, 6, 0, 180);
        }
    }

    void paintPads(Graphics2D g2) {
        int cy = rowTop(0) + TRACK_HEIGHT / 2 + 2;
        for (int i = 0; i < PADS; i++) {
            int cx = padCenterX(i);
            if (!padFilled[i] && (state == PLAYING || state == DYING)) {
                double pulse = 0.5 + 0.5 * Math.sin(tick * 0.08 + i);
                g2.setColor(new Color(255, 255, 160, (int) (40 + 60 * pulse)));
                g2.fillOval(cx - 34, cy - 24, 68, 48);
            }
            g2.setColor(new Color(20, 70, 30, 120));
            g2.fill(new Arc2D.Double(cx - 28, cy - 17, 58, 38, 20, 320, Arc2D.PIE));
            g2.setColor(new Color(60, 150, 60));
            g2.fill(new Arc2D.Double(cx - 30, cy - 20, 60, 38, 20, 320, Arc2D.PIE));
            g2.setColor(new Color(110, 200, 90));
            g2.fill(new Arc2D.Double(cx - 24, cy - 16, 46, 28, 30, 300, Arc2D.PIE));
            g2.setColor(new Color(40, 110, 45));
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawLine(cx, cy - 1, cx - 18, cy - 9);
            g2.drawLine(cx, cy - 1, cx - 20, cy + 6);
            g2.drawLine(cx, cy - 1, cx + 2, cy + 14);
            if (padFilled[i]) {
                frogIcon.paintIcon(null, g2, cx - 20, cy - 24);
            }
        }
    }

    void paintSignals(Graphics2D g2) {
        for (int t = 0; t < TRACK_NUMBER; t++) {
            boolean fromRight = trackSpeed[t] < 0;
            int x = fromRight ? FIELD_WIDTH - 16 : 6;
            int y = rowTop(t + 1) + 14;
            g2.setColor(new Color(60, 60, 60));
            g2.fillRect(x + 4, y + 22, 3, 22);
            g2.setColor(new Color(25, 25, 25));
            g2.fillRoundRect(x, y, 11, 24, 5, 5);
            boolean blink = warning[t] && (tick / 6) % 2 == 0;
            g2.setColor(blink ? new Color(255, 60, 40) : new Color(80, 20, 20));
            g2.fillOval(x + 2, y + 2, 7, 7);
            g2.setColor(warning[t] ? new Color(20, 60, 25) : new Color(70, 255, 110));
            g2.fillOval(x + 2, y + 14, 7, 7);
            if (blink) {
                g2.setPaint(new RadialGradientPaint(x + 5.5f, y + 5.5f, 22f, new float[]{0f, 1f},
                                                    new Color[]{new Color(255, 60, 40, 150), new Color(255, 60, 40, 0)}));
                g2.fillOval(x - 17, y - 17, 45, 45);
            }
        }
    }

    void paintHitboxes(Graphics2D g2) {
        g2.setStroke(new BasicStroke(1.5f));
        for (GameObject go : gos) {
            Color c = go == frog ? new Color(60, 255, 60) : go instanceof Coin ? new Color(255, 220, 0) : new Color(255, 60, 60);
            int x = (int) go.getPos().x;
            int y = (int) go.getPos().y;
            int w = (int) go.getWidth();
            int h = (int) go.getHeight();
            if (go != frog && frog.visible && go.touches(frog)) {
                g2.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 90));
                g2.fillRect(x, y, w, h);
            }
            g2.setColor(c);
            g2.drawRect(x, y, w, h);
        }
        g2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRoundRect(8, preferredHeight - 30, 470, 22, 8, 8);
        g2.setColor(Color.WHITE);
        g2.drawString("Hitboxen (H): touches() vergleicht genau diese Rechtecke", 16, preferredHeight - 14);
    }

    void paintHud(Graphics2D g2) {
        g2.setPaint(new GradientPaint(0, 0, new Color(22, 32, 44), 0, HUD_HEIGHT, new Color(12, 18, 26)));
        g2.fillRect(0, 0, FIELD_WIDTH, HUD_HEIGHT);
        g2.setColor(new Color(255, 255, 255, 30));
        g2.drawLine(0, HUD_HEIGHT - 1, FIELD_WIDTH, HUD_HEIGHT - 1);

        Font label = new Font(Font.SANS_SERIF, Font.BOLD, 11);
        Font number = new Font(Font.MONOSPACED, Font.BOLD, 22);
        g2.setFont(label);
        g2.setColor(new Color(150, 170, 190));
        g2.drawString("PUNKTE", 16, 15);
        g2.drawString("LEBEN", 170, 15);
        g2.drawString("REKORD", FIELD_WIDTH - 120, 15);
        g2.setFont(number);
        g2.setColor(Color.WHITE);
        g2.drawString(String.format("%06d", score), 16, 36);
        g2.setColor(new Color(255, 215, 90));
        g2.drawString(String.format("%06d", Math.max(highscore, score)), FIELD_WIDTH - 120, 36);
        for (int i = 0; i < lives; i++) {
            Graphics2D gl = (Graphics2D) g2.create();
            gl.translate(170 + i * 26, 18);
            gl.scale(0.55, 0.55);
            frogIcon.paintIcon(null, gl, 0, 0);
            gl.dispose();
        }

        String lv = "LEVEL " + level;
        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        int w = g2.getFontMetrics().stringWidth(lv);
        g2.setColor(new Color(140, 230, 120));
        g2.drawString(lv, FIELD_WIDTH / 2 - w / 2, 26);

        // Zeitbalken
        int bx = 330;
        int bw = 300;
        double f = timeLeft / (double) TIME_MAX;
        g2.setColor(new Color(255, 255, 255, 35));
        g2.fillRoundRect(bx, 33, bw, 8, 8, 8);
        Color c = f > 0.5 ? new Color(90, 220, 110) : f > 0.25 ? new Color(250, 210, 60) : new Color(250, 80, 60);
        if (f <= 0.2 && (tick / 8) % 2 == 0 && state == PLAYING) {
            c = c.brighter();
        }
        g2.setColor(c);
        g2.fillRoundRect(bx, 33, (int) (bw * f), 8, 8, 8);
        g2.setFont(label);
        g2.setColor(new Color(150, 170, 190));
        g2.drawString("ZEIT", bx - 34, 41);
        if (!sound.on) {
            g2.drawString("TON AUS", FIELD_WIDTH - 210, 41);
        }
    }

    void paintTitle(Graphics2D g2) {
        g2.setColor(new Color(5, 12, 20, 165));
        g2.fillRect(0, HUD_HEIGHT, FIELD_WIDTH, preferredHeight - HUD_HEIGHT);

        double bounce = Math.abs(Math.sin(tick * 0.07));
        Graphics2D gf = (Graphics2D) g2.create();
        gf.translate(FIELD_WIDTH / 2, 150 - bounce * 26);
        gf.scale(2.2, 2.2 - 0.25 * (1 - bounce));
        frogIcon.paintIcon(null, gf, -20, -20);
        gf.dispose();

        paintBigText(g2, "TRAIN FROGGER", 78, FIELD_WIDTH / 2, 280,
                     new GradientPaint(0, 220, new Color(200, 255, 110), 0, 285, new Color(40, 190, 90)), new Color(10, 50, 20));
        paintCentered(g2, "Bring den Frosch über die Gleise zu den Seerosen!", 22, 322, new Color(235, 245, 235));

        g2.setColor(new Color(255, 255, 255, 25));
        g2.fillRoundRect(FIELD_WIDTH / 2 - 270, 350, 540, 128, 18, 18);
        g2.setColor(new Color(255, 255, 255, 60));
        g2.drawRoundRect(FIELD_WIDTH / 2 - 270, 350, 540, 128, 18, 18);
        paintCentered(g2, "Pfeiltasten oder W A S D:  springen", 18, 382, new Color(220, 230, 240));
        paintCentered(g2, "P: Pause    M: Ton    H: Hitboxen    N: neues Spiel", 18, 412, new Color(220, 230, 240));
        paintCentered(g2, "Alle fünf Seerosen besetzt: nächstes Level.  Münzen: +25", 16, 446, new Color(180, 200, 215));

        if ((tick / 30) % 2 == 0) {
            paintCentered(g2, "ENTER drücken", 30, 530, new Color(255, 225, 80));
        }
        paintCentered(g2, "Rekord: " + highscore, 16, 566, new Color(255, 215, 90));
        paintCentered(g2, "Informatik-LK J1  ·  nach „Java will nur spielen“, Abschnitt 5.6", 13, preferredHeight - 14,
                      new Color(160, 175, 190));
    }

    void paintGameOver(Graphics2D g2) {
        g2.setColor(new Color(10, 0, 0, 190));
        g2.fillRect(0, HUD_HEIGHT, FIELD_WIDTH, preferredHeight - HUD_HEIGHT);
        paintBigText(g2, "GAME OVER", 86, FIELD_WIDTH / 2, 280,
                     new GradientPaint(0, 210, new Color(255, 150, 120), 0, 285, new Color(200, 30, 30)), new Color(60, 0, 0));
        paintCentered(g2, "Punkte: " + score + "    Level: " + level, 26, 340, Color.WHITE);
        if (newRecord && (tick / 15) % 2 == 0) {
            paintCentered(g2, "NEUER REKORD!", 34, 400, new Color(255, 220, 60));
        }
        paintCentered(g2, "ENTER: nochmal spielen", 22, 470, new Color(220, 230, 240));
    }

    void paintCenterBox(Graphics2D g2, String title, String sub, Color c1, Color c2) {
        g2.setColor(new Color(0, 0, 0, 120));
        g2.fillRect(0, 250, FIELD_WIDTH, 150);
        paintBigText(g2, title, 56, FIELD_WIDTH / 2, 330, new GradientPaint(0, 285, c1, 0, 335, c2), new Color(30, 20, 0));
        paintCentered(g2, sub, 20, 376, Color.WHITE);
    }

    /** Großer Text mit Umriss und Schatten: TextLayout liefert die Buchstaben als Form (Shape). */
    void paintBigText(Graphics2D g2, String text, int size, int centerX, int baseline, Paint fill, Color outline) {
        Font f = new Font(Font.SANS_SERIF, Font.BOLD, size);
        TextLayout tl = new TextLayout(text, f, g2.getFontRenderContext());
        double x = centerX - tl.getAdvance() / 2;
        Shape shadow = tl.getOutline(AffineTransform.getTranslateInstance(x + 5, baseline + 6));
        Shape shape = tl.getOutline(AffineTransform.getTranslateInstance(x, baseline));
        g2.setColor(new Color(0, 0, 0, 120));
        g2.fill(shadow);
        g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(outline);
        g2.draw(shape);
        g2.setPaint(fill);
        g2.fill(shape);
    }

    void paintCentered(Graphics2D g2, String text, int size, int baseline, Color color) {
        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, size));
        int w = g2.getFontMetrics().stringWidth(text);
        g2.setColor(new Color(0, 0, 0, 150));
        g2.drawString(text, FIELD_WIDTH / 2 - w / 2 + 2, baseline + 2);
        g2.setColor(color);
        g2.drawString(text, FIELD_WIDTH / 2 - w / 2, baseline);
    }

    // ===================== Hintergrund (einmal vorab gemalt) =====================

    BufferedImage paintBackground() {
        BufferedImage img = new BufferedImage(preferredWidth, preferredHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Random r = new Random(7);

        // Teich
        int pt = rowTop(0);
        g.setPaint(new GradientPaint(0, pt, new Color(28, 92, 140), 0, pt + TRACK_HEIGHT, new Color(44, 140, 190)));
        g.fillRect(0, pt, preferredWidth, TRACK_HEIGHT);
        g.setColor(new Color(70, 120, 50));
        g.fillRect(0, pt, preferredWidth, 7);
        for (int x = 0; x < preferredWidth; x = x + 7) {
            g.setColor(new Color(60 + r.nextInt(40), 130 + r.nextInt(50), 50));
            g.fillRect(x, pt + 5, 3, 3 + r.nextInt(5));
        }
        for (int i = 0; i < 14; i++) {     // Schilf am Rand
            int x = i < 7 ? 4 + i * 6 : preferredWidth - 46 + (i - 7) * 6;
            g.setColor(new Color(70 + r.nextInt(30), 120 + r.nextInt(40), 40));
            g.setStroke(new BasicStroke(2.5f));
            int h = 30 + r.nextInt(30);
            g.drawLine(x, pt + TRACK_HEIGHT, x + r.nextInt(7) - 3, pt + TRACK_HEIGHT - h);
            g.setColor(new Color(110, 70, 40));
            g.fillRoundRect(x - 2, pt + TRACK_HEIGHT - h - 8, 5, 12, 4, 4);
        }

        // Gleise
        for (int t = 0; t < TRACK_NUMBER; t++) {
            int top = rowTop(t + 1);
            int rail = railY(t);
            g.setPaint(new GradientPaint(0, top, new Color(78, 112, 52), 0, top + TRACK_HEIGHT, new Color(62, 92, 42)));
            g.fillRect(0, top, preferredWidth, TRACK_HEIGHT);
            for (int i = 0; i < 500; i++) {   // Grasbüschel
                g.setColor(new Color(55 + r.nextInt(45), 95 + r.nextInt(50), 35 + r.nextInt(20)));
                int x = r.nextInt(preferredWidth);
                int y = top + r.nextInt(TRACK_HEIGHT - 22);
                g.drawLine(x, y, x + r.nextInt(3) - 1, y - 3);
            }
            // Schotterbett
            Path2D bed = new Path2D.Double();
            bed.moveTo(0, rail - 8);
            bed.lineTo(preferredWidth, rail - 8);
            bed.lineTo(preferredWidth, top + TRACK_HEIGHT - 1);
            bed.lineTo(0, top + TRACK_HEIGHT - 1);
            bed.closePath();
            g.setColor(new Color(128, 118, 104));
            g.fill(bed);
            for (int i = 0; i < 2600; i++) {
                int gray = 80 + r.nextInt(100);
                g.setColor(new Color(gray + 10, gray, gray - 10));
                int x = r.nextInt(preferredWidth);
                int y = rail - 8 + r.nextInt(top + TRACK_HEIGHT - rail + 7);
                g.fillRect(x, y, 2, 2);
            }
            // Schwellen
            for (int x = 4; x < preferredWidth; x = x + 22) {
                g.setColor(new Color(92, 62, 38));
                g.fillRect(x, rail + 3, 14, 6);
                g.setColor(new Color(60, 40, 24));
                g.fillRect(x, rail + 7, 14, 2);
            }
            // Schiene
            g.setColor(new Color(70, 74, 80));
            g.fillRect(0, rail, preferredWidth, 5);
            g.setColor(new Color(170, 176, 184));
            g.fillRect(0, rail, preferredWidth, 2);
            g.setColor(new Color(230, 234, 238));
            g.drawLine(0, rail, preferredWidth, rail);
            // Oberleitung mit Masten
            g.setColor(new Color(40, 44, 48));
            g.drawLine(0, top + 8, preferredWidth, top + 8);
            for (int x = 120 + t * 37 % 80; x < preferredWidth; x = x + 260) {
                g.setColor(new Color(85, 90, 96));
                g.fillRect(x, top + 2, 4, rail - top - 6);
                g.fillRect(x - 6, top + 6, 16, 3);
            }
            g.setColor(new Color(0, 0, 0, 50));
            g.fillRect(0, top, preferredWidth, 2);
        }

        // Startwiese
        int mt = rowTop(START_ROW);
        g.setPaint(new GradientPaint(0, mt, new Color(96, 160, 70), 0, mt + TRACK_HEIGHT, new Color(70, 130, 50)));
        g.fillRect(0, mt, preferredWidth, TRACK_HEIGHT);
        for (int i = 0; i < 900; i++) {
            g.setColor(new Color(70 + r.nextInt(60), 130 + r.nextInt(60), 40 + r.nextInt(30)));
            int x = r.nextInt(preferredWidth);
            int y = mt + 4 + r.nextInt(TRACK_HEIGHT - 4);
            g.drawLine(x, y, x + r.nextInt(5) - 2, y - 4 - r.nextInt(3));
        }
        Color[] flowers = {new Color(255, 240, 120), new Color(255, 160, 200), Color.WHITE, new Color(200, 170, 255)};
        for (int i = 0; i < 60; i++) {
            int x = r.nextInt(preferredWidth);
            int y = mt + 8 + r.nextInt(TRACK_HEIGHT - 14);
            if (Math.abs(x - FIELD_WIDTH / 2) > 40) {
                g.setColor(flowers[r.nextInt(flowers.length)]);
                g.fillOval(x, y, 5, 5);
                g.setColor(new Color(255, 210, 60));
                g.fillOval(x + 1, y + 1, 3, 3);
            }
        }
        ImageIcon tree = loadIcon("baum.png");
        int[] treeX = {8, 58, preferredWidth - 98, preferredWidth - 48};
        for (int x : treeX) {
            g.setColor(new Color(0, 0, 0, 60));
            g.fillOval(x - 4, mt + TRACK_HEIGHT - 10, 48, 10);
            tree.paintIcon(null, g, x, mt + TRACK_HEIGHT - 80);
        }
        g.dispose();
        return img;
    }

    BufferedImage paintVignette() {
        BufferedImage img = new BufferedImage(preferredWidth, preferredHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setPaint(new RadialGradientPaint(preferredWidth / 2f, preferredHeight / 2f, preferredWidth * 0.72f,
                                           new float[]{0.55f, 1f}, new Color[]{new Color(0, 0, 0, 0), new Color(0, 0, 0, 120)}));
        g.fillRect(0, 0, preferredWidth, preferredHeight);
        g.dispose();
        return img;
    }

    // ===================== Rekord speichern =====================

    static int loadRecord() {
        try {
            return Preferences.userRoot().node("trainfrogger").getInt("rekord", 0);
        } catch (Exception e) {
            return 0;
        }
    }

    static void saveRecord(int value) {
        try {
            Preferences.userRoot().node("trainfrogger").putInt("rekord", value);
        } catch (Exception e) {
            // ohne Speicherplatz gibt es eben keinen dauerhaften Rekord
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MenuFrogger(new TrainFrogger());
            }
        });
    }
}
