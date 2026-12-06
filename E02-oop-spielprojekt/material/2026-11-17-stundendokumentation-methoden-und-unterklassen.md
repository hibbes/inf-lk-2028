<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Dienstag, 17.11.2026, Doppelstunde (1./2. Std., 7:40 bis 8:25 und 8:30 bis 9:15) im Rechnerraum 0.209 | Die Methoden der Figur und ihr Test, dann Unterklassen mit extends und super | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 3.2.3 (Rest vom 10.11.) und 3.2.4. **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (13) Rolle von Konstruktoren, (16) Vererbung in Modellierungen und Implementierungen anwenden; 3.3.6 (3) testgestützte Entwicklung. Wir haben mit zwei Blättern gearbeitet: **„Geometrische Figuren: Aus Punkten werden Spielobjekte“**, Aufgabe 4 und 5 (Gruppenordner KW46), und **„Unterklassen: Aus der Figur wird ein Oval“**, Aufgabe 1 und 2 (Gruppenordner KW47).

## Ziel der Stunde

Am 10.11. hatte eure Klasse `GeometricObject` Felder und Konstruktoren. Jetzt hat sie Methoden bekommen: `toString`, Fläche, Umfang, `contains`, Vergleich, Verschieben und `equals`. Geprüft habt ihr sie mit einem Test, dessen Ergebnisse ihr vorher aufgeschrieben habt. Im zweiten Teil habt ihr mit `extends` die erste **Unterklasse** geschrieben: Ein Oval ist eine Figur und erbt alles von ihr. Dabei habt ihr gesehen, dass **Konstruktoren nicht vererbt werden** und dass ein Konstruktor der Unterklasse mit `super(...)` einen Konstruktor der Oberklasse aufruft.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Methoden | Blatt vom 10.11., Aufgabe 4: die Methoden von `GeometricObject` geschrieben, von `toString` bis `equals`. |
| Test | Aufgabe 5: erst in die Tabelle eingetragen, was herauskommen soll, dann `TestGeometricObject` gestartet und verglichen. |
| Unterklasse | Blatt „Unterklassen“, Aufgabe 1: `SimpleOval extends GeometricObject` mit leerem Rumpf, im Code Pad ausprobiert, was das leere Oval schon kann. `new SimpleOval(20, 10)` versucht. |
| super(...) | Aufgabe 2: Konstruktor erst mit direkt gesetzten Feldern, dann mit `super(w, h, pos)`, ein zweiter Konstruktor mit `super(...)`, dazu `Wegpunkt extends Vertex`. |

Am Do 19.11. ging es mit Aufgabe 3 (Überschreiben) weiter.

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Hol dir das Blatt vom 10.11. aus dem Gruppenordner KW46 und bearbeite **Aufgabe 4**. Schreib die Methoden in der Reihenfolge der Tabelle.
2. Bearbeite **Aufgabe 5**: Trag zuerst ein, was du erwartest, dann leg `TestGeometricObject` an und starte es. Weicht etwas ab, such die Ursache.
3. Hol dir das Blatt „Unterklassen“ aus dem Gruppenordner KW47 und bearbeite **Aufgabe 1 und 2**. Notiere die Meldungen des Compilers, sie gehören zur Lösung.
4. Fehlt dir eine Methode oder ein Konstruktor, nimm ab Di 24.11. die Klassen aus dem Ordner `oval-fertig` im Gruppenordner KW48 (in BlueJ: Bearbeiten, „Klasse aus Datei hinzufügen“).
5. Hast du in der Schmiede in der Einheit „E2 Das Spiel“ die Lektion 3 „Geometrische Figuren“ noch offen, mach sie. Sie übt Aufgabe 4.
6. Lies erst danach den Erwartungshorizont.
:::

## Erwartungshorizont

Alle Ausgaben stammen aus Läufen mit `javac` und `java` 25.

::: zusammen
### Blatt vom 10.11., Aufgabe 4: Methoden

```java
public String toString() {
    return "width=" + width + ",height=" + height + ",pos=" + pos;
}
public double circumference() { return 2 * (width + height); }
public double area()          { return width * height; }

public boolean contains(Vertex v) {
    return v.x >= pos.x && v.x <= pos.x + width
        && v.y >= pos.y && v.y <= pos.y + height;
}
public boolean isLargerThan(GeometricObject that) {
    return this.area() > that.area();
}
public void moveTo(Vertex pos)         { this.pos = pos; }
public void moveTo(double x, double y) { moveTo(new Vertex(x, y)); }
public void move(Vertex v)             { moveTo(pos.add(v)); }

public boolean equals(Object thatObject) {
    if (thatObject instanceof GeometricObject) {
        GeometricObject that = (GeometricObject) thatObject;
        return this.width == that.width
            && this.height == that.height
            && this.pos.equals(that.pos);
    }
    return false;
}
```

`contains` braucht vier Vergleiche mit `&&`, eine Doppel-Ungleichung wie `pos.x <= v.x <= pos.x + width` kennt Java nicht. `equals` vergleicht die Position mit `pos.equals(that.pos)`, also mit dem `equals` von `Vertex`.
:::

::: zusammen
### Aufgabe 5: Der Test

| Ausdruck | erwartet |
|--------------------------------------|---------------|
| `o1.equals(o4)` | `true` |
| `o1.area()` | `200.0` |
| `o1.circumference()` | `60.0` |
| `o1.contains(new Vertex(10, 7))` | `true` |
| `o1.contains(new Vertex(30, 7))` | `false` |
| `o2.isLargerThan(o3)` | `false` |

`o1.equals(o4)` ist wahr, weil der Konstruktor `o4` umgerechnet hat: Breite 20, Höhe 10, Ecke (5, 5), genau wie `o1`. `o2` hat die Fläche 16.0, `o3` die Fläche 100.0.
:::

::: zusammen
### Blatt „Unterklassen“, Aufgabe 1: Ein Oval ist eine Figur

**a)** `new SimpleOval()` gibt mit `toString()` den Text `width=10.0,height=10.0,pos=(0.0,0.0)` aus, `area()` ergibt `100.0`, nach `moveTo(3, 4)` steht dort `pos=(3.0,4.0)`. Das leere Oval hat alle Felder und Methoden von `GeometricObject` geerbt. Weil `SimpleOval` keinen eigenen Konstruktor hat, setzt der Compiler einen ohne Parameter ein. Der ruft `super();` auf, also `GeometricObject()`: Breite und Höhe 10 im Ursprung.

**b)** Der Compiler meldet sinngemäß: „Konstruktor SimpleOval in Klasse SimpleOval kann nicht auf die angegebenen Typen angewendet werden. Erforderlich: keine Argumente, Ermittelt: int,int“. **Konstruktoren werden nicht vererbt.** Jede Klasse hat nur die Konstruktoren, die sie selbst schreibt, und ohne eigenen nur den vom Compiler.
:::

::: zusammen
### Aufgabe 2: Der Konstruktor mit super(...)

**a)** width = -20.0, height = 10.0, pos = (25.0,5.0), `area()` = -200.0. Die Umrechnung vom 10.11. fehlt. Weil kein `super(...)` dasteht, setzt der Compiler `super();` ein. Es läuft also zuerst `GeometricObject()`, danach überschreiben die drei Zeilen alles mit den rohen Werten.

**b)** width = 20.0, height = 10.0, pos = (5.0,5.0), `area()` = 200.0. Jetzt rechnet der Konstruktor von `GeometricObject` um.

**c)**

```java
public SimpleOval(double w, double h, Vertex pos) {
    super(w, h, pos);
}

public SimpleOval(double w, double h, double x, double y) {
    super(w, h, new Vertex(x, y));
}
```
:::

::: zusammen
**d)** Ohne `super(...)` meldet der Compiler sinngemäß: „Konstruktor Vertex in Klasse Vertex kann nicht auf die angegebenen Typen angewendet werden. Erforderlich: double,double, Ermittelt: keine Argumente“. Der Compiler setzt `super();` ein, aber `Vertex` hat keinen Konstruktor ohne Parameter. Beim Oval ging das gut, weil `GeometricObject` einen hat.

```java
public class Wegpunkt extends Vertex {

    public String name;

    public Wegpunkt(String name, double x, double y) {
        super(x, y);
        this.name = name;
    }
}
```

`super(...)` steht als erste Anweisung im Konstruktor. `new Wegpunkt("Start", 3, 4).length()` ergibt `5.0`: Der Wegpunkt kann alles, was ein Punkt kann.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Warum ist `o1.equals(o4)` wahr, obwohl `o4` mit der Breite -20 erzeugt wurde? | Der Konstruktor rechnet `o4` auf Breite 20, Höhe 10 und Ecke (5, 5) um. `equals` vergleicht Breite, Höhe und Position, und die stimmen mit `o1` überein. |
| **2.** Was erbt `SimpleOval` von `GeometricObject`? | Alle Felder und Methoden. Konstruktoren schreibt jede Klasse selbst. |
| **3.** Welcher Konstruktor läuft, wenn in einem Konstruktor kein `super(...)` steht? | Der Compiler setzt `super();` ein, es läuft der Konstruktor der Oberklasse ohne Parameter. |
| **4.** Warum scheitert `Wegpunkt` ohne `super(x, y)`? | `Vertex` hat keinen Konstruktor ohne Parameter, das eingesetzte `super();` passt nicht. |
| **5.** Was ergibt `new SimpleOval(-20, 10, new Vertex(25, 5)).toString()` mit `super(w, h, pos)`? | `width=20.0,height=10.0,pos=(5.0,5.0)` |
:::

## Material

- `2026-11-10-geometrische-figuren.pdf` (Blatt vom 10.11., Aufgabe 4 und 5), Gruppenordner KW46
- `2026-11-17-unterklassen.pdf` (Blatt „Unterklassen“, Aufgabe 1 bis 5 und Zusatz), Gruppenordner KW47
- Ordner `figur-stand-konstruktoren` im Gruppenordner KW47

::: zusammen
## Anschluss

- **Do 19.11.:** Aufgabe 3, Überschreiben von `area`, `toString` und `equals`.
- **Di 24.11.:** Die Polymorphie-Wette (Aufgabe 4) und das Klassendiagramm (Aufgabe 5).
- **Do 26.11.:** Fenster und Zeichnen (Buch 3.3). Dein Oval wird sichtbar, und es gibt einen Szenen-Wettbewerb.
:::
