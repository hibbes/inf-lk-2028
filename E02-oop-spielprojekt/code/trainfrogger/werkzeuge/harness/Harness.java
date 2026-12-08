import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class Harness {
    static TrainFrogger g;

    static void key(int code) {
        for (KeyListener kl : g.getKeyListeners()) {
            kl.keyPressed(new KeyEvent(g, KeyEvent.KEY_PRESSED, 0, 0, code, KeyEvent.CHAR_UNDEFINED));
        }
    }

    static void ticks(int n) {
        for (int i = 0; i < n; i++) g.doOnTick();
    }

    static void shot(String name) throws Exception {
        BufferedImage img = new BufferedImage(g.preferredWidth, g.preferredHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = img.createGraphics();
        g.paintComponent(g2);
        g2.dispose();
        ImageIO.write(img, "png", new File(name + ".png"));
        System.out.println("shot " + name + " state=" + g.state + " score=" + g.score + " lives=" + g.lives + " level=" + g.level + " objs=" + g.gos.size() + " particles=" + g.particles.size());
    }

    /** Frosch-Bot: springt hoch, wenn auf der nächsten Reihe eine Weile nichts kommt. */
    static boolean safe(int row, double x) {
        if (row == 0 || row == TrainFrogger.START_ROW) return true;
        for (GameObject go : g.gos) {
            if (go instanceof Wagon && ((Wagon) go).track == row - 1) {
                double dx = go.getDeltaPos().x;
                for (int t = 0; t <= 26; t += 2) {
                    double gx = go.getPos().x + dx * t;
                    if (gx < x + 40 + 6 && x - 6 < gx + go.getWidth()) return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] a) throws Exception {
        g = new TrainFrogger();
        g.t.stop();
        g.sound.on = false;
        g.setSize(g.getPreferredSize());
        ticks(200);
        shot("01-titel");
        key(KeyEvent.VK_ENTER);
        ticks(120);
        key(KeyEvent.VK_UP);
        ticks(12);
        shot("02-spiel");
        g.showHitboxes = true;
        shot("03-hitboxen");
        g.showHitboxes = false;

        // Bot spielt lange; alle Zustände durchlaufen, Ausnahmen würden hier abbrechen
        int goals = 0, deaths = 0, maxLevel = 1, lastLives = g.lives, games = 0;
        boolean shotDeath = false, shotLevel = false, shotOver = false, shotPause = false;
        for (int i = 0; i < Integer.parseInt(a[0]); i++) {
            if (g.state == TrainFrogger.PLAYING && !g.frog.isHopping()) {
                int row = g.frogRow();
                double x = g.frog.getPos().x;
                // auf die nächste freie Seerose ausrichten, wenn auf der Wiese
                if (row == TrainFrogger.START_ROW) {
                    int target = -1;
                    for (int p = 0; p < TrainFrogger.PADS; p++) if (!g.padFilled[p]) { target = p; break; }
                    double want = TrainFrogger.padCenterX(Math.max(0, target)) - 20;
                    if (Math.abs(want - x) > 1) { key(want < x ? KeyEvent.VK_LEFT : KeyEvent.VK_RIGHT); g.doOnTick(); continue; }
                }
                if (safe(row - 1, x) && (safe(row, x) || Math.random() < 0.5)) key(KeyEvent.VK_UP);
                else if (!safe(row, x) && row < TrainFrogger.START_ROW && safe(row + 1, x)) key(KeyEvent.VK_DOWN);
            }
            if (i == 3000 && !shotPause) { key(KeyEvent.VK_P); ticks(5); shot("07-pause"); key(KeyEvent.VK_P); shotPause = true; }
            int before = g.state;
            g.doOnTick();
            if (before == TrainFrogger.PLAYING && g.state == TrainFrogger.DYING) {
                deaths++;
                if (!shotDeath) { ticks(6); shot("04-unfall"); shotDeath = true; }
            }
            if (g.state == TrainFrogger.LEVEL_DONE && !shotLevel) { ticks(40); shot("05-level-geschafft"); shotLevel = true; }
            if (g.state == TrainFrogger.GAME_OVER) {
                games++;
                if (!shotOver) { ticks(10); shot("06-game-over"); shotOver = true; }
                key(KeyEvent.VK_ENTER);
            }
            maxLevel = Math.max(maxLevel, g.level);
            if (g.level >= 3 && i % 5000 == 0) { shot("08-level" + g.level); }
        }
        // Gezielt: vier Seerosen voll, Frosch unter der fünften, Sprung in den Teich
        g.newGame();
        java.util.Arrays.fill(g.padFilled, true);
        g.padFilled[4] = false;
        g.gos.clear(); g.gos.add(g.frog);
        g.frog.place(TrainFrogger.padCenterX(4) - 20, TrainFrogger.frogY(1));
        key(KeyEvent.VK_UP); ticks(12);
        System.out.println("nach Sprung: state=" + g.state + " (3 = LEVEL_DONE)");
        ticks(40); shot("05-level-geschafft");
        ticks(200); System.out.println("danach level=" + g.level + " state=" + g.state);
        shot("08-level2");
        // Platsch: neben die Seerose
        g.frog.place(TrainFrogger.padCenterX(1) + 76, TrainFrogger.frogY(1));
        g.gos.clear(); g.gos.add(g.frog);
        key(KeyEvent.VK_UP); ticks(12); ticks(5); shot("09-platsch");
        System.out.println("deaths=" + deaths + " games=" + games + " maxLevel=" + maxLevel + " highscore=" + g.highscore);
        System.exit(0);
    }
}
