<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Dienstag, 24.11.2026, Doppelstunde (1./2. Std., 7:40 bis 8:25 und 8:30 bis 9:15) im Rechnerraum 0.209 | Polymorphie an equals, Klassendiagramm mit Vererbung, SimpleRectangle | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 3.2.4 (Abschluss). **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (16) Vererbung in Modellierungen und Implementierungen anwenden, (17) Polymorphie erläutern und anwenden, (20) UML-Klassendiagramme mit Vererbung und Assoziation. Wir haben mit dem Blatt **„Unterklassen: Aus der Figur wird ein Oval“** gearbeitet. Es liegt als PDF im Gruppenordner KW47.

## Ziel der Stunde

Eine Variable vom Typ `GeometricObject` kann auf ein Oval zeigen. Welche Fassung von `equals` läuft dann? Ihr habt gesehen: **Es entscheidet die Klasse des Objekts, also das `new`.** Das heißt **Polymorphie**. Danach habt ihr die Vererbung in einem UML-Klassendiagramm gezeichnet und mit `SimpleRectangle` eine weitere Unterklasse von `GeometricObject` geschrieben.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Polymorphie an `equals` | Am Beispiel `equals` besprochen, welche Fassung einer Methode läuft, wenn eine Variable vom Typ der Oberklasse auf ein Objekt der Unterklasse zeigt. Dazu gehört Aufgabe 3d auf dem Blatt: Ist `equals` symmetrisch? |
| Klassendiagramm | Aufgabe 5: `GeometricObject`, `SimpleOval`, `Wegpunkt` und `Vertex` mit Vererbung und Assoziation. |
| `SimpleRectangle` | Eine eigene Unterklasse von `GeometricObject` für Rechtecke geschrieben. |

Die Polymorphie-Wette (Aufgabe 4) entfiel. Die Schmiede-Phase entfiel ebenfalls; die Lektionen „Unterklassen: extends und super“ und „UML-Klassendiagramme: Vererbung und Assoziation“ sind noch offen.

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Fehlt dir der Stand vom 19.11., nimm die Klassen aus dem Ordner `oval-fertig` im Gruppenordner KW48 (in BlueJ: Bearbeiten, „Klasse aus Datei hinzufügen“).
2. Bearbeite **Aufgabe 3d** auf dem Blatt „Unterklassen“: `equals` überschreiben, dann `g.equals(s)` und `s.equals(g)` im Code Pad vergleichen.
3. Zeichne in **Aufgabe 5** das Klassendiagramm.
4. Schreibe `SimpleRectangle extends GeometricObject` mit zwei Konstruktoren wie bei `SimpleOval` und prüfe im Code Pad `new SimpleRectangle(20, 10, 5, 5)` mit `area()` und `toString()`.
5. In der Schmiede, Fach Informatik, Einheit „E2 Das Spiel, Teil 2“: Lektion 3 „Unterklassen: extends und super“ und Lektion 4 „UML-Klassendiagramme: Vererbung und Assoziation“.
6. Lies erst danach den Erwartungshorizont.
:::

::: zusammen
## Erwartungshorizont

Alle Ausgaben stammen aus Läufen mit `javac` und `java` 25.

### Polymorphie an equals (Aufgabe 3d)

```java
@Override
public boolean equals(Object that) {
    return (that instanceof SimpleOval) && super.equals(that);
}
```

Mit `GeometricObject g = new GeometricObject(20, 10);` und `SimpleOval s = new SimpleOval(20, 10, 0, 0);` ergibt `g.equals(s)` **`true`**, `s.equals(g)` ergibt **`false`**. Das `equals` von `SimpleOval` fragt, ob das andere Objekt ein Oval ist, das von `GeometricObject` nur, ob es eine Figur ist. Ein Oval ist eine Figur, eine Figur ist aber kein Oval. Deshalb verletzt das Paar die Symmetrie.

**Welche Fassung läuft, bestimmt die Klasse des Objekts.** Steht `GeometricObject b = new SimpleOval(20, 10, 0, 0);`, dann läuft bei `b.equals(g)` das `equals` von `SimpleOval` und liefert `false`, obwohl `b` den Typ `GeometricObject` hat.
:::

::: zusammen
### Aufgabe 5: Das Klassendiagramm

```
+--------------------------------+  pos       1  +--------------------+
|        GeometricObject         |-------------->|       Vertex       |
+--------------------------------+               +--------------------+
| + width : double               |               | + x : double       |
| + height : double              |               | + y : double       |
+--------------------------------+               +--------------------+
| + area() : double              |               | + add(...) : Vertex|
| + toString() : String          |               | ...                |
| ...                            |               +--------------------+
+--------------------------------+                         ^
               ^ (hohles Dreieck)                          | (hohles Dreieck)
               |                                           |
+--------------------------------+               +--------------------+
|           SimpleOval           |               |      Wegpunkt      |
+--------------------------------+               +--------------------+
| + SimpleOval(w, h, pos)        |               | + name : String    |
| + SimpleOval(w, h, x, y)       |               +--------------------+
| + area() : double              |               | + Wegpunkt(name :  |
| + toString() : String          |               |   String, x, y)    |
| + equals(that : Object):boolean|               +--------------------+
+--------------------------------+
```

Erwartet: zwei Vererbungspfeile mit hohlem Dreieck an der Oberklasse (`SimpleOval` zu `GeometricObject`, `Wegpunkt` zu `Vertex`) und eine Assoziation von `GeometricObject` zu `Vertex` mit dem Rollennamen `pos` und der Kardinalität 1. In den Kasten einer Unterklasse kommt nur, was neu ist oder überschrieben wird.
:::

::: zusammen
### SimpleRectangle

So kann die Klasse aussehen:

```java
public class SimpleRectangle extends GeometricObject {

    public SimpleRectangle(double w, double h, Vertex pos) {
        super(w, h, pos);
    }

    public SimpleRectangle(double w, double h, double x, double y) {
        super(w, h, new Vertex(x, y));
    }

    @Override
    public String toString() {
        return "SimpleRectangle(" + super.toString() + ")";
    }
}
```

`new SimpleRectangle(20, 10, 5, 5).area()` ergibt `200.0`: `area` muss ein Rechteck nicht überschreiben, die Fassung aus `GeometricObject` rechnet schon Breite mal Höhe. `toString()` ergibt `SimpleRectangle(width=20.0,height=10.0,pos=(5.0,5.0))`. Wer `equals` wie bei `SimpleOval` mit `instanceof SimpleRectangle` überschreibt, bekommt dieselbe Symmetrie-Frage wie in Aufgabe 3d.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** `GeometricObject b = new SimpleOval(20, 10, 0, 0);` Welches `equals` läuft bei `b.equals(...)`? | Das von `SimpleOval`, denn die Klasse des Objekts entscheidet. |
| **2.** Wie zeichnest du Vererbung im Klassendiagramm? | Durchgezogene Linie mit hohlem Dreieck an der Oberklasse. |
| **3.** Warum braucht `SimpleRectangle` kein eigenes `area`? | Die geerbte Fassung rechnet schon Breite mal Höhe. |
:::

::: zusammen
## Anschluss

- **Do 26.11.:** Das Oval wird sichtbar: Fenster, Zeichenfläche und die Schnittstelle `Paintable` (Buch 3.3).
:::
