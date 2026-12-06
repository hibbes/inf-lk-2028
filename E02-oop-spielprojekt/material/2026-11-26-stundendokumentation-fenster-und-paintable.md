<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Donnerstag, 26.11.2026, Doppelstunde (8./9. Std., 14:00 bis 14:45 und 14:50 bis 15:35) im Rechnerraum 0.209 | Das Oval wird sichtbar: Fenster, Schnittstelle Paintable, Farben | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 3.3 „Graphische Darstellung“ mit 3.3.1 „Schnittstellen“. **Bezug Bildungsplan:** 3.3.2.1 (3) explizite Typumwandlungen, (5) eigene Klassen implementieren, (16) Vererbung anwenden, (17) Polymorphie anwenden, (22) Dokumentationen zu Bibliotheken nutzen; 3.3.6 (2) kollaborative Entwicklung mit Bibliotheken und Schnittstellen. Wir haben mit dem Blatt **„Das Oval wird sichtbar: Fenster und Paintable“** gearbeitet. Es liegt als PDF im Gruppenordner KW48.

## Ziel der Stunde

Bisher zeigten sich eure Figuren nur als Text im Code Pad. Jetzt erscheinen sie in einem **Fenster**: Ein `JFrame` ist der Rahmen, ein `JPanel` die Zeichenfläche, und was darauf erscheint, steht in `paintComponent`. Diese Methode schreibst du, aufrufen tut sie **Swing**. Mit der **Schnittstelle** `Paintable` habt ihr eine neue Art von Typ kennengelernt: Sie legt eine Methode ohne Rumpf fest, und jede Klasse, die `implements Paintable` schreibt, verspricht, sie zu liefern. Zum Schluss bekam jede Figur eine Farbe.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Fenster | Aufgabe 1: ein leeres `JFrame`, die Zeichenfläche `FirstPanel` mit `paintComponent`, Fenster in der richtigen Größe mit `SizedPanel` und `ShowInFrame`, Koordinaten im Raster. |
| Schnittstelle | Aufgabe 2: `Paintable`, `PaintableOval` mit `paintTo`, `PaintablePanel`, dazu die Meldungen des Compilers, wenn das Versprechen fehlt. |
| Farbe | Aufgabe 3: das Feld `color` in `GeometricObject`, ein zweiter Konstruktor mit Farbe, `PaintableRectangle`. |
| Szenen-Wettbewerb | Regeln, dann Bauzeit: Jedes Paar baut aus seinen Figuren eine Szene in einem `Paintable[]`-Array. |

Die Szenen sind noch nicht bei allen fertig, ihr stellt sie am Di 01.12. in den ersten Minuten fertig. Der Galerierundgang mit Abstimmung entfällt. Die Sicherung und die Schmiede-Phase liefen nicht; die Sicherung holen wir am Di 01.12. nach.

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Hol dir aus dem Gruppenordner KW48, Ordner `fenster-bausteine`, die Klassen `ShowInFrame` und `SizedPanel` (in BlueJ: Bearbeiten, „Klasse aus Datei hinzufügen“). Fehlt dir der Stand mit `SimpleOval`, nimm den Ordner `oval-fertig`.
2. Bearbeite auf dem Blatt **Aufgabe 1 a bis d**. Zieh das Fenster in 1b mit der Maus größer und beobachte, wann gezeichnet wird.
3. Bearbeite **Aufgabe 2 a bis d**. Übersetze in 2b absichtlich zuerst ohne `paintTo` und notiere die Meldung.
4. Bearbeite **Aufgabe 3 a und b**.
5. Bau deine Szene nach den Regeln in Aufgabe 4, mindestens 6 Figuren, 3 Farben, 2 Paintable-Klassen und einen Titel. Sie ist am Di 01.12. der Ausgangspunkt für Bilder und Listen.
6. In der Schmiede, Fach Informatik, Einheit „E2 Das Spiel, Teil 2“: Lektion 5 „Zeichnen und Schnittstellen“.
7. Lies erst danach den Erwartungshorizont.
:::

## Erwartungshorizont

Alle Meldungen und Ausgaben stammen aus Läufen mit `javac` und `java` 25. Die Bilder wurden ohne Bildschirm in eine Datei gezeichnet und Pixel für Pixel geprüft. BlueJ kann Meldungen anders formulieren.

::: zusammen
### Aufgabe 1: Ein Fenster und eine Zeichenfläche

a) Ein winziges, leeres Fenster, kaum mehr als die Titelleiste. Niemand hat ihm einen Inhalt oder eine Größe gegeben.

b) Nach dem Vergrößern erscheint ein dunkelgraues Rechteck. **`paintComponent` ruft Swing auf, jedes Mal wenn die Fläche gezeichnet werden muss: beim ersten Anzeigen, nach dem Vergrößern, wenn ein verdecktes Fenster wieder hervorkommt.** `super.paintComponent(g)` lässt zuerst `JPanel` seinen Hintergrund malen, so verschwindet, was vorher dort war.

c) `ShowInFrame.show` ruft `pack()` auf. `pack()` fragt die Zeichenfläche mit `getPreferredSize()` nach ihrer Wunschgröße, und `SizedPanel` antwortet 400 mal 300.

d) Das Rechteck aus `g.fillRect(40, 60, 120, 80)` beginnt bei (40, 60) und ist 120 breit und 80 hoch: im Raster zwei Kästchen von links, drei von oben, sechs Kästchen breit, vier hoch. Der Ursprung (0, 0) liegt links oben, y wächst nach unten.
:::

::: zusammen
### Aufgabe 2: Die Schnittstelle Paintable

a) Die Methode `paintTo` hat **keinen Rumpf**, nur den Kopf mit Semikolon. Gezeichnet wird erst in den Klassen.

b) Ohne `paintTo` meldet der Compiler: „PaintableOval ist nicht abstrakt und setzt die abstrakte Methode paintTo(Graphics) in Paintable nicht außer Kraft“. Wer `implements Paintable` schreibt, muss `paintTo` liefern.

```java
@Override
public void paintTo(Graphics g) {
    g.fillOval((int) pos.x, (int) pos.y, (int) width, (int) height);
}
```

Ohne die Casts: „Inkompatible Typen: Möglicher Verlust bei Konvertierung von double in int“. Ohne `public`: „Versuch, niedrigere Zugriffsberechtigungen zuzuweisen. War public“.
:::

::: zusammen
c)

```java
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
}
```

d) `new Paintable()`: „Paintable ist abstrakt, kann nicht instanziiert werden“. `p.area()` mit `Paintable p = new PaintableOval(160, 80, 40, 30);`: „Symbol nicht gefunden, Symbol: Methode area()“. **Der Typ der Variablen bestimmt, welche Methoden man aufrufen darf.** `Paintable` verspricht nur `paintTo`. Das Objekt ist ein Oval und hätte `area`, über `p` ist es nur als „etwas, das sich zeichnen kann“ erreichbar.
:::

::: zusammen
### Aufgabe 3: Farbe und ein Rechteck

a) In `GeometricObject` steht `public Color color = Color.BLACK;` mit `import java.awt.Color;`. Weil der Anfangswert direkt am Feld steht, ist jede Figur schwarz, egal welcher Konstruktor läuft. In `PaintableOval`:

```java
public PaintableOval(double w, double h, double x, double y, Color c) {
    this(w, h, x, y);
    color = c;
}

@Override
public void paintTo(Graphics g) {
    g.setColor(color);
    g.fillOval((int) pos.x, (int) pos.y, (int) width, (int) height);
}
```

b) `PaintableRectangle extends GeometricObject implements Paintable` mit denselben zwei Konstruktoren (der erste ruft `super(w, h, new Vertex(x, y))` auf) und `g.fillRect(...)` in `paintTo`. `new PaintableRectangle(100, 50, 10, 20, Color.BLUE)` färbt die Pixel von (10, 20) bis (109, 69) blau.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Wer ruft `paintComponent` auf? | Swing, immer wenn die Fläche gezeichnet werden muss. |
| **2.** Was legt eine Schnittstelle fest? | Methoden ohne Rumpf. Wer sie implementiert, liefert sie alle als `public`. |
| **3.** Warum klappt `p.area()` nicht, wenn `p` den Typ `Paintable` hat? | Der Typ der Variablen bestimmt, welche Methoden man aufrufen darf, und `Paintable` kennt nur `paintTo`. |
| **4.** Wo liegt der Punkt (0, 0) auf der Zeichenfläche? | Links oben. x wächst nach rechts, y nach unten. |
:::

::: zusammen
## Anschluss

- **Di 01.12.:** Szene fertig, dann Bilder als Figuren und viele Figuren in einer Liste (Buch 3.4 und Kapitel 4), mit dem Listen-Rennen.
- **Mi 02.12.:** Die Figuren lernen laufen: bewegliche Objekte und Knöpfe (Buch 5.1 bis 5.3).
:::
