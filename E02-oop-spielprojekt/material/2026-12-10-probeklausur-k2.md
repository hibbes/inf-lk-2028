<style>
table { width: calc(100% - 1px); }
td { height: 2.2em; }
td code { font-size: 8pt; }
.hoch td { height: 12.5em; }
.hoch2 td { height: 10.6em; }
.ccheck td { height: 4.2em; vertical-align: middle; }
.mittel td { height: 4.6em; vertical-align: middle; }
.eng td { height: 2.6em; vertical-align: middle; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
svg.uml text { font-family: "Noto Sans Mono", "DejaVu Sans Mono", monospace; font-size: 12px; }
svg.uml { display: block; margin: 0.3em 0 0.6em 0; }
* { -webkit-print-color-adjust: exact; print-color-adjust: exact; }
.karo { border: 1px solid #777; margin: 0.3em 0 0.6em 0; background-image: linear-gradient(#b4b4b4 1px, transparent 1px), linear-gradient(90deg, #b4b4b4 1px, transparent 1px); background-size: 5mm 5mm; break-inside: avoid; }
.linien { margin: 0.1em 0 0.6em 0; background-image: linear-gradient(to bottom, transparent calc(9mm - 0.8px), #8a8a8a calc(9mm - 0.8px)); background-size: 100% 9mm; break-inside: avoid; }
.uebersicht pre { font-size: 7.9pt; margin: 0.15em 0 0.35em 0; padding: 4px 7px; }
.uebersicht pre code { font-size: 7.9pt; }
.uebersicht p { margin: 0.25em 0 0.15em 0; }
.uebersicht ul { margin: 0.1em 0 0.3em 1.2em; }
.uebersicht li { margin-bottom: 0.1em; }
.spalten { display: flex; gap: 10px; align-items: flex-start; }
.spalten > div { flex: 1; min-width: 0; }
.spalten pre { margin-top: 0; }
.hinweis { border: 1.5px solid #555; background: #f4f4f4; padding: 5px 10px; margin: 0.4em 0 0.8em 0; }
.hinweis p { margin: 0 0 0.25em 0; }
@page { @bottom-left { content: "Informatik LK J1 · Probeklausur K2 · zum Üben, keine Note"; font-family: 'Noto Sans', sans-serif; font-size: 8pt; color: #555; }
  @bottom-right { content: "Seite " counter(page) " von " counter(pages); font-family: 'Noto Sans', sans-serif; font-size: 8pt; color: #555; } }
</style>

# Probeklausur K2

**Informatik LK J1 | zum Üben, keine Note | 90 Minuten | ohne Rechner, ohne Unterlagen | 42 BE**

::: hinweis
**So übst du damit:** Stell dir einen Wecker auf 90 Minuten und schreib von Hand, ohne BlueJ und ohne Hefter. Erst wenn die Zeit um ist, nimmst du die Musterlösung, zählst deine BE und verbesserst in einer anderen Farbe. Bei jeder Aufgabe steht dort unter „Wenn es hakt“, woran es meistens liegt.
:::

Schreib alle Antworten direkt auf dieses Blatt: Code in die karierten Felder, Text auf die Linien, Tabellen in die Tabellen. Reicht der Platz nicht, schreib auf den Zusatzblättern am Ende weiter und notiere dort die Aufgabe. Code muss nicht schön formatiert sein, aber übersetzbar. Kleine Schreibfehler im Code kosten nichts, solange klar ist, was gemeint ist. Importzeilen brauchst du nicht zu schreiben.

**Seite 2** fasst die Klassen aus dem Unterricht zusammen, die in den Aufgaben vorkommen. Schlag dort nach, wann immer du eine Klasse brauchst.

**Operatoren wie im Abitur:** **angeben, nennen** (Ergebnis ohne Begründung), **bestimmen** (Ergebnis ermitteln, z. B. mit einer Tabelle), **begründen** (eine Aussage mit Argumenten stützen), **beschreiben** (Zweck in eigenen Worten), **erläutern** (mit Begründung und Beispiel verständlich machen), **implementieren** (in Java umsetzen), **darstellen** (z. B. als Klassendiagramm).

| Aufgabe | 1 | 2 | 3 | 4 | 5 | 6 | Summe |
|----------------|---------|---------|---------|---------|---------|---------|------------|
| BE | 7 | 6 | 8 | 10 | 7 | 4 | 42 |
| erreicht | | | | | | | |

<div style="page-break-before: always;"></div>

::: uebersicht
## Übersicht: Klassen aus dem Unterricht

Bei jeder Klasse steht jede Methode, die in einer Aufgabe vorkommt. Weggelassen sind nur Attribute und Methoden, die in keiner Aufgabe vorkommen. Alle Attribute hier sind `public`.

**`Vertex`**: ein Punkt.

```java
public double x;
public double y;
public Vertex(double xx, double yy)
public String toString()                  // liefert zum Beispiel "(3.0,4.0)"
public boolean equals(Object thatObject)  // true bei einem Vertex mit gleichem x und y
```

**`GeometricObject`**: eine Figur, `pos` ist ihre linke obere Ecke. Die Klasse ist **nicht** abstrakt.

```java
public Vertex pos;
public double width;
public double height;
public GeometricObject(double w, double h, Vertex pos)
public String toString()   // liefert zum Beispiel "width=20.0,height=8.0,pos=(1.0,2.0)"
public boolean equals(Object thatObject)
                           // true, wenn thatObject ein GeometricObject mit gleicher Breite,
                           // gleicher Höhe und gleicher Position (equals von Vertex) ist
```

**Schnittstelle `Paintable`**: alles, was sich zeichnen kann.

```java
public interface Paintable { void paintTo(Graphics g); }
```

**`PaintableRectangle extends GeometricObject implements Paintable`**: ein Rechteck, das sich zeichnen kann.

```java
public PaintableRectangle(double w, double h, double x, double y)   // linke obere Ecke (x, y)
public void paintTo(Graphics g)
```

**Listen:** `List<Typ>` ist eine Schnittstelle, `ArrayList<Typ>` eine Klasse, die sie erfüllt. Beide stehen in `java.util`.
:::

<div style="page-break-before: always;"></div>

## Teil A: Code lesen und analysieren

## Aufgabe 1: Schilder am Weg (7\ BE)

Im Spiel stehen Schilder am Weg. Jedes Schild ist ein Rechteck, das sich zeichnen kann (`PaintableRectangle`, Seite 2).

::::: {.spalten}
:::: {}
```java
public class Schild
        extends PaintableRectangle {

    public Schild(double x, double y) {
        super(40, 30, x, y);
    }

    public String text() {
        return "Info";
    }

    @Override
    public String toString() {
        return "Schild " + text();
    }
}
```
::::
:::: {}
```java
public class Warnschild extends Schild {

    public Warnschild(double x, double y) {
        super(x, y);
    }

    @Override
    public String text() {
        return "Achtung";
    }
}
```

```java
public class Stoppschild extends Warnschild {

    public Stoppschild(double x, double y) {
        super(x, y);
    }

    @Override
    public String toString() {
        return "Halt! " + super.toString();
    }
}
```
::::
:::::

In `main` stehen diese Zeilen:

```java
1  Schild s = new Warnschild(0, 0);
2  GeometricObject g = new Stoppschild(50, 0);
3  Paintable p = new Schild(100, 0);
4  System.out.println(s + " | " + p);
5  System.out.println(g);
```

::: zusammen
a) **Bestimme** die Ausgabe. (2\ BE)

<div class="linien" style="height: 27mm;"></div>
:::

::: zusammen
b) Jeder der drei Ausdrücke steht für sich direkt nach Zeile 5. **Bestimme** für jeden Ausdruck das Ergebnis. Übersetzt ein Ausdruck nicht oder bricht er beim Ausführen ab, gib stattdessen die Fehlerart an. **Begründe** jeweils in einem Satz. (3\ BE)

::: mittel
| Nr. | Ausdruck | Ergebnis oder Fehlerart | Begründung |
|-----|--------------------------------|--------------------------------|------------------------------------------------|
| 1 | `g.text()` | | |
| 2 | `p instanceof GeometricObject` | | |
| 3 | `((Warnschild) p).text()` | | |
:::
:::

::: zusammen
c) **Erläutere** an Zeile 5, welche Fassung von `toString()` und welche Fassung von `text()` dort laufen und warum. (2\ BE)

<div class="linien" style="height: 63mm;"></div>
:::

<div style="page-break-before: always;"></div>

## Aufgabe 2: Fehler finden (6\ BE)

Eine Bestenliste sammelt die Punktzahlen aus mehreren Spielrunden. `eintragen(p)` hängt die Punktzahl `p` an die Liste an. `durchschnitt()` liefert den Mittelwert aller eingetragenen Punktzahlen, zum Beispiel `7.0` für die Punktzahlen 5, 10 und 6. Du darfst annehmen, dass `durchschnitt()` erst aufgerufen wird, wenn mindestens eine Punktzahl eingetragen ist.

```java
 1  public class Bestenliste {
 2      private List<int> punkte;
 3      public Bestenliste() {
 4          List<Integer> punkte = new ArrayList<Integer>();
 5      }
 6      public void eintragen(int p) {
 7          punkte.add(p);
 8      }
 9      public double durchschnitt() {
10          int summe = 0;
11          for (int p : punkte) {
12              summe = summe + p;
13          }
14          return summe / punkte.size();
15      }
16  }
```

Die Klasse enthält **drei Fehler**: einen Compilerfehler, einen Laufzeitfehler und einen semantischen Fehler. **Gib** zu jedem Fehler die Zeile, die Fehlerart, einen Beleg und eine Korrektur **an**. Beleg heißt: beim Compilerfehler, was der Compiler bemängelt; beim Laufzeitfehler, nach welchen Aufrufen das Programm abbricht und mit welcher Exception; beim semantischen Fehler ein Testfall mit Eingabe (die eingetragenen Punktzahlen), erwartetem und tatsächlichem Ergebnis. Bei den Belegen darfst du annehmen, dass die übrigen Fehler schon behoben sind.

::: hoch2
| Zeile | Fehler | Fehlerart | Beleg | Korrektur |
|--------|-----------------|----------------|---------------------------------|------------------------------|
| | | | | |
| | | | | |
| | | | | |
:::

<div style="page-break-before: always;"></div>

## Aufgabe 3: Die Energieleiste (8\ BE)

Über jeder Spielfigur zeigt eine Leiste, wie viel Energie sie noch hat. Die Leiste ist so breit, wie die Energie groß ist. Für alle Leisten gilt dieselbe höchste Energie `maximum`.

::::: {.spalten}
:::: {}
```java
public class Energieleiste
        extends GeometricObject {

    private int energie;
    private static int maximum = 100;

    public Energieleiste(Vertex pos, int e) {
        super(0, 8, pos);
        setEnergie(e);
    }

    public Energieleiste(Vertex pos) {
        this(pos, maximum);
    }

    public static void setMaximum(int m) {
        maximum = m;
    }

    public void setEnergie(int e) {
        energie = e;
        if (energie > maximum) {
            energie = maximum;
        }
        if (energie < 0) {
            energie = 0;
        }
        width = energie;
    }
```
::::
:::: {}
```java
    public int getEnergie() {
        return energie;
    }

    public boolean istKritisch() {
        return 4 * energie < maximum;
    }

    @Override
    public String toString() {
        return "Energie " + energie
            + " von " + maximum;
    }
}
```
::::
:::::

In der `main`-Methode einer anderen Klasse stehen diese Zeilen:

```java
1  Energieleiste a = new Energieleiste(new Vertex(10, 10), 150);
2  Energieleiste b = new Energieleiste(new Vertex(10, 30));
3  Energieleiste.setMaximum(60);
4  b.setEnergie(b.getEnergie() - 30);
5  a.setEnergie(a.getEnergie() - 90);
6  System.out.println(a.getEnergie() + " " + b.getEnergie());
7  System.out.println(a + " " + a.istKritisch());
```

::: zusammen
a) **Bestimme** die Ausgabe. (3\ BE)

<div class="linien" style="height: 36mm;"></div>
:::

<div style="page-break-before: always;"></div>

::: zusammen
b) **Beschreibe** den Zweck der Methode `istKritisch()`. (2\ BE)

<div class="linien" style="height: 54mm;"></div>
:::

::: zusammen
c) Jede der vier Zeilen steht für sich in derselben `main`-Methode nach Zeile 7. **Gib** für jede Zeile **an**, ob der Compiler sie übersetzt, und **begründe** kurz. (2\ BE)

::: ccheck
| Zeile | übersetzt? | Begründung |
|-------------------------------------------------|-----------|----------------------------------------|
| `a.energie = 50;` | | |
| `Energieleiste.setMaximum(80);` | | |
| `int e = Energieleiste.getEnergie();` | | |
| `new Energieleiste(100, 8, new Vertex(0, 0));` | | |
:::
:::

::: zusammen
d) **Gib an**, ob sich die beiden Konstruktoren von `Energieleiste` überladen oder überschreiben und ob `toString()` hier überladen oder überschrieben wird. **Nenne** jeweils das Merkmal, an dem du es erkennst. (1\ BE)

<div class="linien" style="height: 54mm;"></div>
:::

<div style="page-break-before: always;"></div>

## Teil B: Ein Gartenspiel

Im Spiel wachsen Pflanzen auf einem Beet. Der Boden liegt bei y = 300; wie im Fenster wächst y nach unten. Das Klassendiagramm zeigt den Entwurf. `GeometricObject` ist die Klasse aus dem Unterricht (Seite 2). Die Schnittstelle `Erntbar` ist schon fertig:

```java
public interface Erntbar {
    boolean istReif();
}
```

<svg class="uml" width="646" height="566" viewBox="0 0 646 566" xmlns="http://www.w3.org/2000/svg">
<g fill="#fff" stroke="#111" stroke-width="1.3">
<rect x="4" y="6" width="330" height="176"/>
<rect x="420" y="300" width="200" height="70"/>
<rect x="4" y="236" width="330" height="168"/>
<rect x="200" y="462" width="370" height="98"/>
</g>
<g stroke="#111" stroke-width="1.3" fill="none">
<line x1="4" y1="30" x2="334" y2="30"/>
<line x1="4" y1="84" x2="334" y2="84"/>
<line x1="420" y1="342" x2="620" y2="342"/>
<line x1="4" y1="278" x2="334" y2="278"/>
<line x1="4" y1="302" x2="334" y2="302"/>
<line x1="200" y1="486" x2="570" y2="486"/>
<line x1="200" y1="494" x2="570" y2="494"/>
<line x1="169" y1="200" x2="169" y2="236"/>
<line x1="260" y1="422" x2="260" y2="462"/>
<line x1="520" y1="388" x2="520" y2="462" stroke-dasharray="7,5"/>
</g>
<g fill="#fff" stroke="#111" stroke-width="1.3">
<polygon points="169,183 160,200 178,200"/>
<polygon points="260,405 251,422 269,422"/>
<polygon points="520,371 511,388 529,388"/>
</g>
<g fill="#000">
<text x="169" y="23" text-anchor="middle" font-weight="bold">GeometricObject</text>
<text x="12" y="47">+ pos : Vertex</text>
<text x="12" y="63">+ width : double</text>
<text x="12" y="79">+ height : double</text>
<text x="12" y="102">+ GeometricObject(w : double, h : double,</text>
<text x="156" y="118">pos : Vertex)</text>
<text x="12" y="136">+ toString() : String</text>
<text x="12" y="154">+ equals(thatObject : Object) : boolean</text>
<text x="12" y="172">…</text>
<text x="520" y="317" text-anchor="middle">«interface»</text>
<text x="520" y="334" text-anchor="middle" font-weight="bold">Erntbar</text>
<text x="428" y="361">+ istReif() : boolean</text>
<text x="169" y="253" text-anchor="middle">«abstract»</text>
<text x="169" y="270" text-anchor="middle" font-weight="bold">Pflanze</text>
<text x="12" y="295">- alter : int</text>
<text x="12" y="320">+ Pflanze(w : double, x : double)</text>
<text x="12" y="338">+ getAlter() : int</text>
<text x="12" y="356">+ zuwachs() : double {abstract}</text>
<text x="12" y="374">+ wachse()</text>
<text x="12" y="392">+ toString() : String</text>
<text x="385" y="479" text-anchor="middle" font-weight="bold">Tomate</text>
<text x="208" y="512">+ Tomate(x : double)</text>
<text x="208" y="530">+ zuwachs() : double</text>
<text x="208" y="548">+ istReif() : boolean</text>
</g>
</svg>

- Das Attribut `alter` zählt, wie oft die Pflanze schon gewachsen ist. Eine neue Pflanze hat das Alter 0.
- Der Konstruktor legt eine Figur mit der Breite `w` und der Höhe 0 an. Ihre linke obere Ecke liegt bei (`x`, 300), also auf dem Boden.
- `zuwachs()` liefert, um wie viele Pixel die Pflanze beim Wachsen höher wird. Das legt erst jede Unterklasse fest.
- `wachse()` macht die Pflanze um `zuwachs()` höher. Damit sie auf dem Boden stehen bleibt, wird `pos.y` um denselben Betrag kleiner. Danach ist die Pflanze um 1 älter.
- `toString()` liefert zum Beispiel `Pflanze bei (40.0,280.0), Alter 2`.
- Eine `Tomate` ist 30 breit und wird bei jedem Wachsen um 10 höher. Sie ist reif, sobald ihr Alter mindestens 4 ist.

<div style="page-break-before: always;"></div>

## Aufgabe 4: Vom Diagramm zum Code (10\ BE)

a) **Implementiere** die Klassen `Pflanze` und `Tomate`. Die Methode `toString()` darfst du weglassen. (8\ BE)

<div class="karo" style="height: 235mm;"></div>

<div style="page-break-before: always;"></div>

**Aufgabe 4a (Fortsetzung)**

<div class="karo" style="height: 240mm;"></div>

<div style="page-break-before: always;"></div>

b) Ein **Kürbis** ist eine erntbare Pflanze und 50 breit. Er hat das private Attribut `duenger` (eine ganze Zahl), das der Konstruktor zusammen mit `x` übernimmt. Er wird bei jedem Wachsen um `5 + duenger` höher und ist reif, sobald sein Alter mindestens 6 ist. **Stelle** die Klasse `Kuerbis` im Klassendiagramm **dar**: Zeichne ihren Klassenkasten und ihre Verbindungen zu `Pflanze` und `Erntbar`. Von `Pflanze` und `Erntbar` genügt je ein Kasten mit dem Namen. (2\ BE)

<div class="karo" style="height: 120mm;"></div>

<div style="page-break-before: always;"></div>

## Aufgabe 5: Zwei Tomaten (7\ BE)

Die Klassen `Pflanze` und `Tomate` sind so, wie vor Aufgabe 4 beschrieben (Klassendiagramm und Liste, auch `toString()`). In der Klasse `Gaertner` steht diese Methode:

```java
public static void giessen(Pflanze q) {
    q.wachse();
    q = new Tomate(0);
    q.wachse();
}
```

In `main` einer anderen Klasse stehen diese Zeilen:

```java
1  Tomate t = new Tomate(40);
2  Pflanze p = new Tomate(40);
3  Erntbar e = t;
4  t.wachse();
5  System.out.println(t.equals(p) + " " + (e == t) + " " + e.istReif());
6  Gaertner.giessen(p);
7  System.out.println(t.equals(p) + " " + p);
```

a) **Bestimme** die Ausgabe. (3\ BE)

<div class="linien" style="height: 36mm;"></div>

::: zusammen
b) **Gib an**, aus welcher Klasse die Fassung von `equals` stammt, die in Zeile 5 und Zeile 7 läuft, und **begründe** mit ihr die beiden Werte von `t.equals(p)`. (2\ BE)

<div class="linien" style="height: 54mm;"></div>
:::

::: zusammen
c) `alter` ist ein Attribut, `q` ist eine lokale Variable der Methode `giessen` (ein Parameter). **Erläutere** den Unterschied an diesen beiden Beispielen. Geh dabei auf die Zeilen 6 und 7 ein. (2\ BE)

<div class="linien" style="height: 72mm;"></div>
:::

<div style="page-break-before: always;"></div>

::: zusammen
## Aufgabe 6: Ein Beet voller Tomaten (4\ BE)

**Implementiere** eine Methode `public static void runde(List<Pflanze> beet)`, die jede Pflanze der Liste einmal wachsen lässt, und eine `main`-Methode, die

- eine Liste `beet` vom Typ `List<Pflanze>` anlegt, eine Tomate bei x = 0 anhängt und mit `runde` drei Runden wachsen lässt,
- dann eine Tomate bei x = 50 anhängt und noch zwei Runden wachsen lässt,
- danach jede Pflanze der Liste ausgibt und zum Schluss die Anzahl der Pflanzen in der Liste.

Die Klassen `Pflanze` und `Tomate` sind so, wie vor Aufgabe 4 beschrieben (auch `toString()`). **Gib** die Ausgabe deines Programms **an**.

<div class="karo" style="height: 155mm;"></div>
:::

::: zusammen
Ausgabe:

<div class="linien" style="height: 27mm;"></div>

**Viel Erfolg!**
:::

<div style="page-break-before: always;"></div>

**Zusatzblatt (kariert)** · Aufgabe: \_\_\_\_\_\_

<div class="karo" style="height: 235mm;"></div>

<div style="page-break-before: always;"></div>

**Zusatzblatt (liniert)** · Aufgabe: \_\_\_\_\_\_

<div class="linien" style="height: 234mm;"></div>
