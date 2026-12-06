<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Dienstag, 10.11.2026, Doppelstunde (1./2. Std., 7:40 bis 8:25 und 8:30 bis 9:15) im Rechnerraum 0.209 | Geometrische Figuren: Aus Punkten werden Spielobjekte, Aufgabe 1 bis 3 | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 3.2.1 bis 3.2.3. **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (13) Rolle von Konstruktoren, (20) UML-Klassendiagramme mit Assoziation. Wir haben mit dem Blatt **„Geometrische Figuren: Aus Punkten werden Spielobjekte“** gearbeitet. Es liegt als PDF im Gruppenordner KW46, daneben der Ordner `vertex-stand`.

## Ziel der Stunde

Ein Punkt hat keine Größe, eine Spielfigur schon. Ihr habt die Klasse `GeometricObject` angelegt, die eure Klasse `Vertex` benutzt. Ihr habt entschieden, was ein Feld wird und was eine Methode, und die Beziehung zwischen Figur und Punkt als UML-Diagramm gezeichnet (**Assoziation**). Der Konstruktor rechnet eine negative Breite oder Höhe um, und ihr habt gesehen, dass er dabei den übergebenen Punkt verändert. Zuletzt habt ihr den Konstruktor **überladen** und mit `this(...)` verkettet.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Start | Prüfkasten oben auf dem Blatt: Läuft dein `Vertex`? Projekt `spiel` übersetzen, `TestVertex` starten, `add` und `equals(Object thatObject)` vorhanden? |
| Aufgabe 1 | Was gehört zu einer Figur? Warum die Fläche kein Feld bekommt. Klasse mit drei Feldern und drei Get-Methoden angelegt, UML-Diagramm von `GeometricObject` und `Vertex` mit Assoziation gezeichnet. |
| Aufgabe 2 | Konstruktor mit drei Parametern, der eine negative Breite und Höhe umrechnet. Erst skizziert und vorhergesagt, dann geprüft. Im Code Pad nachgesehen, was mit dem übergebenen Punkt `p` passiert. |
| Aufgabe 3 | Vier weitere Konstruktoren mit `this(...)`, die Aufrufkette bei `new GeometricObject()` verfolgt. |

Danach hatten wir technische Probleme mit dem Schulnetz. Aufgabe 4 (Methoden), Aufgabe 5 (Test) und die Schmiede-Phase holen wir am Di 17.11. am Anfang der Stunde nach. Die Doppelstunde am Do 12.11. ist entfallen.

::: zusammen
## Wenn du gefehlt hast

1. Hol dir das Blatt aus dem Gruppenordner KW46 und öffne dein Projekt `spiel`. Arbeite den Prüfkasten oben auf dem Blatt ab. Fehlt etwas an deinem `Vertex`, nimm `Vertex.java` aus dem Ordner `vertex-stand` (in BlueJ: Bearbeiten, „Klasse aus Datei hinzufügen“).
2. Bearbeite **Aufgabe 1**: a) schriftlich, b) die Klasse in BlueJ anlegen, c) das UML-Diagramm auf Papier.
3. Bearbeite **Aufgabe 2**: zuerst das Rechteck skizzieren und die Werte vorhersagen, dann prüfen. Tippe in 2b die drei Zeilen wirklich nacheinander ins Code Pad.
4. Bearbeite **Aufgabe 3** und verfolge auf dem Blatt, welcher Konstruktor welchen aufruft.
5. Lies erst danach den Erwartungshorizont. Aufgabe 4 und 5 machen wir am Di 17.11. gemeinsam. Hast du bis dahin keinen lauffähigen Konstruktor, bekommst du am Dienstag den Ordner `figur-stand-konstruktoren` und steigst damit ein.
:::

## Erwartungshorizont

Alle Ausgaben stammen aus Läufen mit `javac` und `java` 25.

::: zusammen
### Prüfkasten: Läuft dein Vertex?

`TestVertex` aus dem Ordner `vertex-stand` gibt als erste Zeile `5.0` aus (die Länge von `(3, 4)`). Für die Figur brauchst du den Konstruktor, `toString`, `add` und `equals(Object thatObject)`. Wer `sub`, `distance` und `normalized` noch nicht hat, kommt ohne sie aus.
:::

::: zusammen
### Aufgabe 1: Was gehört zu einer Figur?

**a)** Die Fläche hängt von Breite und Höhe ab. Ein eigenes Feld wäre nach jeder Änderung von `width` oder `height` falsch, solange niemand es nachzieht. Was sich aus den Feldern berechnen lässt, bekommt eine Methode, hier `area()`.

**b)**

```java
public class GeometricObject {
    public Vertex pos;
    public double width;
    public double height;

    public double getWidth()  { return width; }
    public double getHeight() { return height; }
    public Vertex getPos()    { return pos; }
}
```
:::

::: zusammen
**c)** Zwei Klassenkästen. `GeometricObject` zeigt mit einer Linie (oder einem Pfeil) auf `Vertex`. An der Linie steht der Rollenname `pos`, am Ende bei `Vertex` die Kardinalität 1: Jede Figur **hat** genau einen Punkt. Steht `pos` zusätzlich als Feld im Kasten, ist das auch richtig.

```
+-------------------+  pos       1   +---------------------+
|  GeometricObject  |--------------->|        Vertex       |
+-------------------+                +---------------------+
| + width : double  |                | + x : double        |
| + height : double |                | + y : double        |
+-------------------+                +---------------------+
| + getWidth() :    |                | + length() : double |
|   double          |                | + add(v2 : Vertex)  |
| ...               |                |   : Vertex          |
+-------------------+                +---------------------+
```
:::

::: zusammen
### Aufgabe 2: Der Konstruktor räumt auf

**a)**

```java
public GeometricObject(double w, double h, Vertex poss) {
    pos = poss;
    width = w;
    height = h;
    if (width < 0) {
        width = -width;
        pos.x = pos.x - width;
    }
    if (height < 0) {
        height = -height;
        pos.y = pos.y - height;
    }
}
```

`new GeometricObject(-20, 10, new Vertex(25, 5))` enthält **width = 20.0, height = 10.0, pos = (5.0,5.0)**. In der Skizze reicht das Rechteck von x = 5 bis 25 und von y = 5 bis 15. Die übergebene Ecke (25, 5) war die rechte obere.

Häufiger Fehler: Das `if` steht vor `width = w;`. Dann ist `width` dort noch 0.0, die Bedingung greift nie, und das Objekt behält `width=-20.0` und `pos=(25.0,5.0)`.
:::

::: zusammen
**b)** Die letzte Zeile gibt **`(5.0,5.0)`** aus. Der Konstruktor speichert in `pos` denselben Punkt, auf den auch `p` zeigt, und verändert ihn mit `pos.x = pos.x - width`. Damit hat sich auch `p` verändert. Das ist der veränderte Punkt vom 04.11.: Alle, die das Objekt kennen, sehen die Änderung, obwohl sie bei ihnen nicht im Code steht. Kommt bei dir `(25.0,5.0)` heraus, hast du `g` vermutlich mit `new Vertex(25, 5)` erzeugt statt mit `p`. Dann gibt es zwei Punktobjekte.

Wer `p` schützen will, legt im Konstruktor eine Kopie an: `pos = new Vertex(poss.x, poss.y);`. Im Projekt bleibt die Klasse wie im Buch, damit der Code der nächsten Kapitel passt.
:::

::: zusammen
### Aufgabe 3: Mehrere Konstruktoren

```java
public GeometricObject(double w, double h) { this(w, h, new Vertex(0, 0)); }
public GeometricObject(double w)           { this(w, w); }
public GeometricObject()                   { this(10); }
public GeometricObject(Vertex pos)         { this(0, 0, pos); }
```

`new GeometricObject()` ruft `this(10)` auf, das ruft `this(10, 10)`, das ruft `this(10, 10, new Vertex(0, 0))`. Der Konstruktor mit drei Parametern setzt die Felder. Das Objekt hat danach Breite und Höhe 10 und liegt im Ursprung. Für uns gilt: `this(...)` steht als erste Anweisung im Konstruktor.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Warum bekommt der Umfang einer Figur kein Feld? | Er lässt sich aus Breite und Höhe berechnen und wäre nach einer Änderung veraltet. Er bekommt eine Methode. |
| **2.** Wie zeigt das UML-Diagramm, dass eine Figur einen Punkt hat? | Eine Linie von `GeometricObject` zu `Vertex` mit dem Rollennamen `pos` und der Kardinalität 1 (Assoziation). |
| **3.** Was enthält `new GeometricObject(10, -4, new Vertex(0, 0))`? | `width=10.0`, `height=4.0`, `pos=(0.0,-4.0)` |
| **4.** Was heißt Überladen? | Mehrere Konstruktoren oder Methoden mit gleichem Namen und unterschiedlichen Parametern. |
| **5.** Welcher Konstruktor läuft bei `new GeometricObject(new Vertex(3, 4))`, und welche Werte hat das Objekt? | Der mit `Vertex pos`, er ruft `this(0, 0, pos)` auf: Breite 0, Höhe 0, Ecke `(3.0,4.0)`. |
:::

## Material

- `2026-11-10-geometrische-figuren.pdf` (Blatt, Aufgabe 1 bis 5 und Zusatz)
- Ordner `vertex-stand` im Gruppenordner KW46 (`Vertex.java` und `TestVertex.java`)

::: zusammen
## Anschluss

- **Di 17.11.:** Zuerst Aufgabe 4 (Methoden) und Aufgabe 5 (Test) vom Blatt dieser Stunde, bring es mit. Danach geht es mit Unterklassen los: Aus der Figur wird ein Oval (Buch 3.2.4).
- **Mi 18.11.:** Die Doppelstunde entfällt (Studieninformationstag J1).
- **Do 19.11.:** Unterklassen fertig: Überschreiben und eine Wette darauf, welche Fassung einer Methode läuft.
- **Di 24.11.:** Fenster und Zeichnen (Buch 3.3). Dein Oval wird sichtbar.
:::
