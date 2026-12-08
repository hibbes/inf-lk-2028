import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingUtilities;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

/**
 * Das Spielfenster mit Menüleiste (Buch 6.1). Ein Menüeintrag ist wie ein Knopf:
 * Was beim Anklicken passiert, steht in einem ActionListener.
 */
public class MenuFrogger extends ControlledWindow {

    TrainFrogger frogger;
    JMenuBar menuBar = new JMenuBar();
    JMenu gameMenu = new JMenu("Spiel");
    JMenu levelMenu = new JMenu("Schwierigkeit");
    JMenu viewMenu = new JMenu("Extras");

    public MenuFrogger() {
        this(new TrainFrogger());
    }

    public MenuFrogger(TrainFrogger tf) {
        super(tf);
        frogger = tf;
        setTitle("TrainFrogger");

        // ----- Spiel -----
        JMenuItem newItem = new JMenuItem("Neues Spiel (N)");
        newItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frogger.newGame();
            }
        });
        gameMenu.add(newItem);

        JMenuItem pauseItem = new JMenuItem("Pause / weiter (P)");
        pauseItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frogger.togglePause();
                frogger.requestFocusInWindow();
            }
        });
        gameMenu.add(pauseItem);

        JMenuItem titleItem = new JMenuItem("Zum Titelbild");
        titleItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frogger.showTitle();
                frogger.requestFocusInWindow();
            }
        });
        gameMenu.add(titleItem);
        gameMenu.addSeparator();

        JMenuItem quitItem = new JMenuItem("Beenden");
        quitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        gameMenu.add(quitItem);

        // ----- Schwierigkeit: drei Knöpfe, von denen immer genau einer gewählt ist -----
        ButtonGroup group = new ButtonGroup();
        addLevel(group, "Leicht: 5 Leben, langsame Züge", 0.75, 5, 80, 0, false);
        addLevel(group, "Normal: 3 Leben", 1.0, 3, 56, 0, true);
        addLevel(group, "Schwer: schnelle, lange Züge", 1.3, 3, 40, 1, false);

        // ----- Extras -----
        final JCheckBoxMenuItem soundItem = new JCheckBoxMenuItem("Ton (M)", true);
        soundItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frogger.sound.on = soundItem.isSelected();
                frogger.requestFocusInWindow();
            }
        });
        viewMenu.add(soundItem);

        final JCheckBoxMenuItem hitboxItem = new JCheckBoxMenuItem("Hitboxen zeigen (H)", false);
        hitboxItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frogger.showHitboxes = hitboxItem.isSelected();
                frogger.requestFocusInWindow();
            }
        });
        viewMenu.add(hitboxItem);

        // Die Tasten M und H schalten am Menü vorbei: beim Aufklappen den Stand übernehmen
        viewMenu.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                soundItem.setSelected(frogger.sound.on);
                hitboxItem.setSelected(frogger.showHitboxes);
            }

            @Override
            public void menuDeselected(MenuEvent e) {
            }

            @Override
            public void menuCanceled(MenuEvent e) {
            }
        });

        menuBar.add(gameMenu);
        menuBar.add(levelMenu);
        menuBar.add(viewMenu);
        setJMenuBar(menuBar);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        frogger.requestFocusInWindow();
    }

    void addLevel(ButtonGroup group, String text, final double speed, final int lives, final int tolerance,
                  final int wagons, boolean selected) {
        JRadioButtonMenuItem item = new JRadioButtonMenuItem(text, selected);
        item.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frogger.difficulty = speed;
                frogger.startLives = lives;
                frogger.padTolerance = tolerance;
                frogger.extraWagons = wagons;
                frogger.showTitle();
                frogger.requestFocusInWindow();
            }
        });
        group.add(item);
        levelMenu.add(item);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MenuFrogger();
            }
        });
    }
}
