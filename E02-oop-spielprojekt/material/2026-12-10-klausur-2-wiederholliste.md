<style>
@page { size: A4; margin: 1.1cm 1.5cm 1.3cm 1.5cm; @bottom-right { content: "Seite " counter(page) " von " counter(pages); font-family: "Plus Jakarta Sans", sans-serif; font-size: 7.5pt; color: #5b6b72; } }
html { font-size: 9.3pt; }
body { line-height: 1.28; }
h1 { font-size: 15pt; margin-bottom: 0.3em; }
h2 { font-size: 11.3pt; margin: 0.8em 0 0.3em 0; }
p { margin: 0 0 0.35em 0; orphans: 3; widows: 3; }
ul, ol { margin: 0.15em 0 0.35em 1.7em; padding: 0; }
li { margin-bottom: 0.1em; break-inside: avoid; }
.kann ul { list-style: none; margin-left: 0; padding-left: 0; }
.kann li { padding-left: 1.3em; text-indent: -1.3em; }
.kann li label { display: inline; }
ul.task-list li input[type="checkbox"] { -webkit-appearance: none !important; appearance: none !important; display: inline-block !important; width: 0.75em !important; height: 0.75em !important; border: 1.2px solid #1f2a30 !important; border-radius: 1px; margin: 0 0.45em 0 0 !important; vertical-align: -0.06em !important; }
.kann ul + ul, .kann + .kann ul { margin-top: 0; }
.kann ul.erst { margin-bottom: 0; }
pre { margin: 0.2em 0 0.35em 0; padding: 3px 7px; break-inside: avoid; }
pre code { font-size: 7.7pt; line-height: 1.2; }
code { font-size: 8.4pt; }
table { width: calc(100% - 1px); table-layout: fixed; margin: 0.3em 0 0.5em 0; }
td code, th code { font-size: 7.9pt; }
td, th { padding: 2px 5px; }
.zusammen { break-inside: avoid; }
.loesung { break-before: page; }
</style>

# Klausur 2 am Di 15.12.2026: Wiederholliste

**Informatik LK J1 | Stand 10.12.2026**

Die Klausur prüft **E2 bis zu den Listen**: Objektorientierung und das Spiel nach „Java will nur spielen“ (Kapitel 3 bis 5), dazu die abstrakten Klassen aus der Präsentation vom 03.12. **Knöpfe, Listener und Timer kommen in der Klausur nicht vor.** Sie dauert **90 Minuten** (1./2. Stunde) und ist gebaut wie Klausur 1: Aufgaben wie im Abitur Teil A, du schreibst **von Hand** direkt auf das Aufgabenblatt, ohne BlueJ, ohne Rechner und ohne Unterlagen. Code kommt in karierte Felder, Text auf Linien.

**Operatoren wie im Abitur:** **angeben, nennen** (Ergebnis ohne Begründung), **bestimmen** (Ergebnis ermitteln, z. B. mit einer Tabelle), **beschreiben** (Zweck in eigenen Worten), **erläutern** (mit Begründung und Beispiel), **implementieren** (in Java schreiben), **darstellen** (z. B. als UML-Klassendiagramm).

**So gehst du vor:** Hake ab, was du sicher kannst. Bei jedem offenen Punkt steht, wo du **nachliest** (bis zum 04.11. in den Stundendokumentationen im Kurs-Repository, Ordner `E02-oop-spielprojekt/material/`, danach auf den Blättern aus den Gruppenordnern), welche **vertonte Präsentation** (6 bis 8 Minuten) du dir **anschaust** und wo du in der Schmiede **übst**: Fach Informatik, Einheit „K2 Vorbereitung“, eine Lektion je Thema mit dem Titel des Abschnitts, dazu ältere Lektionen. Zu jedem Thema gibt es eine kleine Probieraufgabe im Klausurstil. Schreib den Code erst auf Papier und prüf ihn dann in BlueJ, in der Klausur hilft dir kein Compiler. Die Lösungen stehen am Ende, schau sie erst nach deinem eigenen Versuch an. Deine offenen Fragen bringst du am Do 10.12. in die Wiederholungsstunde mit.

::: zusammen
## Fertigkeiten, die in jeder Aufgabe zählen

In Klausur 1 kosteten diese vier Fertigkeiten die meisten Punkte. In Klausur 2 stecken sie in jedem Thema.

::: kann
- ☐ **main schreiben:** Ich erzeuge Objekte mit `new`, rufe Methoden auf und gebe jeden Rückgabewert mit `System.out.println(...)` aus. Einen Rückgabewert, den ich weder ausgebe noch speichere, sieht niemand.
- ☐ **Fehler mit Testfall belegen:** Ich nenne die Eingabe (die Aufrufe), das erwartete und das tatsächliche Ergebnis. Erst dann korrigiere ich.
:::
:::

::: kann
- ☐ **Zweck beschreiben:** Ich sage in eigenen Worten, was eine Methode leistet, mit Bedingung und Rückgabe. Wer beim Operator „beschreiben“ den Code Zeile für Zeile vorliest, bekommt dafür keine Punkte.
- ☐ **Attribut oder lokale Variable:** Ein Attribut steht in der Klasse, gehört zum Objekt und behält seinen Wert zwischen den Aufrufen. Eine lokale Variable oder ein Parameter lebt nur während eines Aufrufs. Heißt eine lokale Variable wie ein Attribut, verdeckt sie es.
:::

**Üben:** Schmiede, Einheit „K1 Nacharbeit“: Lektion 3 „F3 Fehler finden und mit Testfall belegen“, Lektion 6 „F6 main: Objekte erzeugen und Ergebnisse ausgeben“, Lektion 7 „F7 Attribut oder lokale Variable“, Lektion 8 „F8 Den Zweck einer Methode beschreiben“.

::: zusammen
**Probier dich (F):** **a)** Beschreibe den Zweck dieser Methode aus `GeometricObject` (`pos` ist die linke obere Ecke der Figur).

```java
public boolean contains(Vertex v) {
    return v.x >= pos.x && v.x <= pos.x + width
        && v.y >= pos.y && v.y <= pos.y + height;
}
```
:::

::: zusammen
**b)** Die Klasse `Frosch` aus Probieraufgabe (1) hat diese fehlerhafte Fassung von `treffer()`. Belege den Fehler mit einem Testfall und erläutere die Ursache.

```java
public void treffer() {
    int leben = 3;
    if (leben > 0) {
        leben = leben - 1;
    }
}
```
:::

::: zusammen
## 1. Klassen, Objekte und Kapselung

::: kann
- ☐ Ich erkläre den Unterschied zwischen **Klasse** (Bauplan) und **Objekt** (Exemplar mit eigenem Zustand) an `Konto` oder `Vertex` und verfolge den Zustand mehrerer Objekte in einer Tabelle.
- ☐ Ich schreibe eine Klasse mit Attributen, **Konstruktor** (heißt wie die Klasse, hat keinen Rückgabetyp, auch kein `void`) und Methoden.
:::
:::

::: kann
- ☐ Ich schreibe `toString()` und weiß, dass `println` diese Methode für ein Objekt von selbst aufruft.
- ☐ Ich **kapsle**: Attribute sind `private`, gelesen wird über Getter, geändert nur über Methoden, die die Regel prüfen (`einzahlen` nur mit positivem Betrag, Rückgabe `boolean`). Ich begründe, warum `Konto` kein `setKontostand` hat.
- ☐ Ich entscheide, was ein Attribut wird und was eine Methode: Was sich aus anderen Attributen berechnen lässt (`length()`, `area()`), bekommt eine Methode.
:::

**Nachlesen:** [Stundendokumentation 06.10.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-10-06-stundendokumentation-klassen-und-objekte.md) (Konto), [22.10.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-10-22-stundendokumentation-kapselung-referenzen.md) (Aufgabe 1: das Konto absichern), [03.11.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-11-03-stundendokumentation-rueckgabe-k1-vertex.md) (Vertex, `toString`). **Anschauen:** <https://learn.schiller-offenburg.de/praesentationen/lk-k2-klassen-objekte-kapselung.html> **Üben:** „K2 Vorbereitung“, Lektion „Klassen, Objekte und Kapselung“; „E2 Das Spiel“, Lektion 1 „Vertex: Felder und Konstruktor“; „K1 Nacharbeit“, Lektion 5 „F5 Eine Klasse mit Zustand schreiben“.

**Probier dich (1):** Implementiere die Klasse `Frosch` mit dem privaten Attribut `leben`. Ein neuer Frosch hat 3 Leben. `treffer()` zieht ein Leben ab, aber nie unter 0. `istLebendig()` liefert, ob noch Leben übrig sind, `toString()` liefert zum Beispiel `Frosch mit 2 Leben`. Schreibe dann `main`: Erzeuge einen Frosch, triff ihn viermal und gib `istLebendig()` und den Frosch aus. Gib die erwartete Ausgabe an.

::: zusammen
## 2. Referenzen, null und static

::: kann
- ☐ Ich erkläre, was in einer Variablen steht: Bei `int` der Wert selbst, bei einem Objekttyp eine **Referenz** auf das Objekt.
- ☐ Ich erkläre, warum `Konto b = a;` kein neues Objekt erzeugt und `b.einzahlen(50)` auch das Konto von `a` ändert. Objekte zähle ich an den ausgeführten `new`.
:::
:::

::: kann
- ☐ Ich unterscheide `==` (dasselbe Objekt?) und `equals` (gleicher Inhalt?).
- ☐ Ich unterscheide Methoden, die ein neues Objekt liefern (`add`), von Methoden, die das Objekt selbst ändern (`addMod`), und erkläre, warum die ändernde Fassung riskant ist, wenn mehrere Variablen auf dasselbe Objekt zeigen.
- ☐ Ich erkläre `null` und die **NullPointerException** (ein Laufzeitfehler) und überspringe leere Plätze mit `if (konten[i] != null)`.
- ☐ Ich erkläre **`static`**: Ein statisches Attribut gibt es einmal für die ganze Klasse (`anzahlKonten`), eine statische Methode rufe ich über den Klassennamen auf. Eine Objektmethode wie `getKontostand()` braucht ein Objekt.
- ☐ Ich erkläre **`this`**: `this.x = x;` setzt das Attribut, wenn der Parameter genauso heißt. `x = x;` ändert nichts.
:::

**Nachlesen:** [Stundendokumentation 22.10.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-10-22-stundendokumentation-kapselung-referenzen.md) (Aufgaben 2 bis 4), [04.11.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-11-04-stundendokumentation-vertex-methoden.md) (`add` und `addMod`, `this`, `==` und `equals`); Blatt „Geometrische Figuren“ (10.11., Aufgabe 2b: Der Konstruktor ändert den übergebenen Punkt). **Anschauen:** <https://learn.schiller-offenburg.de/praesentationen/lk-k2-referenzen-null-static.html> **Üben:** „K2 Vorbereitung“, Lektion „Referenzen, null und static“; „E2 Das Spiel, Teil 2“, Lektion 1 „Kapselung, Referenzen, null und static“ und Lektion 2 „Kapselung, Referenzen, null und static: Training“; „K1 Nacharbeit“, Lektion 2 „F2 Code mit Objekten tracen“.

::: zusammen
**Probier dich (2):** `Vertex` ist die Klasse aus dem Unterricht mit `add`, `addMod`, `equals` und `toString`.

```java
Vertex p = new Vertex(1, 2);
Vertex q = p;
Vertex r = new Vertex(1, 2);
System.out.println(p == r);
System.out.println(p.equals(r));
q.addMod(new Vertex(3, 3));
System.out.println(p);
System.out.println(p.equals(r));
Vertex s = r.add(r);
System.out.println(r + " " + s);
```

**a)** Bestimme die Ausgabe. **b)** Wie viele `Vertex`-Objekte erzeugt der Code insgesamt? Auf welches Objekt zeigen `p` und `q` nach der Zeile mit `addMod`? **c)** Erläutere, warum `Konto.getAnzahlKonten()` übersetzt und `Konto.getKontostand()` einen Compilerfehler liefert.
:::

::: zusammen
## 3. Vererbung, Überschreiben und UML

::: kann
- ☐ Ich schreibe eine Unterklasse mit `extends` und nenne, was sie erbt: alle Attribute und Methoden. Konstruktoren werden nicht vererbt.
- ☐ Ich rufe im Konstruktor der Unterklasse mit **`super(...)`** einen Konstruktor der Oberklasse auf, als erste Anweisung. Fehlt der Aufruf, setzt der Compiler `super();` ein. Hat die Oberklasse keinen Konstruktor ohne Parameter, meldet er einen Fehler (`Wegpunkt extends Vertex`).
:::
:::

::: kann
- ☐ Ich **überlade** Konstruktoren und verkette sie mit `this(...)`: `new GeometricObject()` ruft `this(10)` auf, das ruft `this(10, 10)` auf.
- ☐ Ich unterscheide **Überschreiben** (gleiche Signatur, neuer Rumpf, mit `@Override`, wie `area` in `SimpleOval`) und **Überladen** (gleicher Name, andere Parameterliste, wie `move()` und `move(Vertex v)`). Mit `super.toString()` rufe ich die Fassung der Oberklasse auf.
- ☐ Ich lese ein **UML-Klassendiagramm** und übersetze es in Code: drei Fächer, `+` für `public`, `-` für `private`, der Typ hinter dem Doppelpunkt, der Konstruktor ohne Rückgabetyp.
- ☐ Ich zeichne **Vererbung** (durchgezogene Linie, hohles Dreieck an der Oberklasse) und **Assoziation** (Linie mit Rollenname und Kardinalität: Eine Figur hat genau einen `Vertex` als `pos`). In den Kasten der Unterklasse kommt nur, was neu ist oder überschrieben wird.
:::

**Nachlesen:** [Stundendokumentation 04.11.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-11-04-stundendokumentation-vertex-methoden.md) (Aufgabe 5: `Vertex` in UML); Blatt „Geometrische Figuren: Aus Punkten werden Spielobjekte“ (10.11. und 17.11.); Blatt „Unterklassen: Aus der Figur wird ein Oval“ (17.11., 19.11. und 24.11.). **Anschauen:** <https://learn.schiller-offenburg.de/praesentationen/lk-k2-vererbung-ueberschreiben-uml.html> **Üben:** „K2 Vorbereitung“, Lektion „Vererbung, Überschreiben und UML“; „E2 Das Spiel“, Lektion 3 „Geometrische Figuren“; „E2 Das Spiel, Teil 2“, Lektion 3 „Unterklassen: extends und super“ und Lektion 4 „UML-Klassendiagramme: Vererbung und Assoziation“.

::: zusammen
**Probier dich (3):** Das Diagramm zeigt eine neue Unterklasse für die Münzen im Spiel. Die Linie mit dem hohlen Dreieck `|>` führt zur Oberklasse.

```
+-------------------------------+         +---------------------------------+
|            Muenze             |         |         GeometricObject         |
+-------------------------------+         +---------------------------------+
| - wert : int                  |-------|>| + width : double                |
+-------------------------------+         | + height : double               |
| + Muenze(wert : int,          |         | + pos : Vertex                  |
|     x : double, y : double)   |         +---------------------------------+
| + getWert() : int             |         | + GeometricObject(w : double,   |
| + toString() : String         |         |     h : double, pos : Vertex)   |
+-------------------------------+         | + area() : double               |
                                          | + toString() : String           |
                                          +---------------------------------+
```

**a)** Implementiere `Muenze`. Eine Münze ist 20 breit und 20 hoch, ihre linke obere Ecke liegt bei (x, y). `toString()` liefert zum Beispiel `Muenze 5: width=20.0,height=20.0,pos=(3.0,4.0)` und nutzt dafür die Fassung der Oberklasse. **b)** Gib an, was `new Muenze(5, 3, 4).area()` liefert und aus welcher Klasse die Methode stammt. **c)** Erläutere an `toString()` und an `move()` und `move(Vertex v)` den Unterschied zwischen Überschreiben und Überladen.
:::

::: zusammen
## 4. Polymorphie und equals

::: kann
- ☐ Ich unterscheide den **Typ der Variablen** (statischer Typ) und die **Klasse des Objekts**, also das `new` (dynamischer Typ). In `GeometricObject b = new SimpleOval(20, 10, 0, 0);` hat `b` den Typ `GeometricObject`, das Objekt ist ein Oval.
- ☐ Ich wende die Regel an: **Der Typ der Variablen bestimmt, welche Methoden ich aufrufen darf. Die Klasse des Objekts bestimmt, welche Fassung läuft** (dynamisches Binden). Das gilt auch in geerbten Methoden: In `isLargerThan` läuft für ein Oval dessen `area`.
:::
:::

::: kann
- ☐ Ich nutze ein Array oder eine Liste vom Typ der Oberklasse oder einer Schnittstelle (`Paintable[] teile`) und bestimme, welche Fassung für jedes Element läuft.
- ☐ Ich prüfe mit **`instanceof`** und caste mit `(Vertex) o`. Passt die Klasse des Objekts nicht zum Cast, bricht das Programm zur Laufzeit mit einer `ClassCastException` ab.
- ☐ Ich **überschreibe `equals(Object thatObject)`** mit `instanceof`, Cast und dem Vergleich der Attribute und erkläre, warum der Parameter den Typ `Object` haben muss.
- ☐ Ich erkläre, wozu **`@Override`** dient: Der Compiler prüft, dass wirklich eine geerbte Methode ersetzt wird.
:::

**Nachlesen:** [Stundendokumentation 04.11.](https://github.com/hibbes/inf-lk-2028/blob/main/E02-oop-spielprojekt/material/2026-11-04-stundendokumentation-vertex-methoden.md) (Aufgabe 4: `equals` für `Vertex`); Blatt „Unterklassen: Aus der Figur wird ein Oval“ (Aufgabe 3b und 3d, 19.11. und 24.11.); Präsentation vom 03.12. (dynamisches Binden). **Anschauen:** <https://learn.schiller-offenburg.de/praesentationen/lk-k2-polymorphie-und-equals.html> **Üben:** „K2 Vorbereitung“, Lektion „Polymorphie und equals“; „E2 Das Spiel“, Lektion 2 „Vertex: Methoden und equals“.

::: zusammen
**Probier dich (4):** `GeometricObject` und `SimpleOval` sind die Klassen aus dem Unterricht. `SimpleOval` überschreibt `area` (π · width · height / 4), `toString` (setzt `SimpleOval(...)` um die Fassung der Oberklasse) und `equals` (verlangt zusätzlich `instanceof SimpleOval`).

```java
GeometricObject a = new GeometricObject(20, 10);
GeometricObject b = new SimpleOval(20, 10, 0, 0);
```

**a)** Bestimme für jede Zeile das Ergebnis und aus welcher Klasse die Fassung stammt, die läuft. Übersetzt eine Zeile nicht oder bricht sie ab, gib den Grund an: `b.area()`, `b.toString()`, `a.isLargerThan(b)`, `a.equals(b)`, `b.equals(a)`, `SimpleOval s = b;`, `SimpleOval t = (SimpleOval) a;`

**b)** Implementiere `equals(Object thatObject)` für `Muenze` aus (3): Zwei Münzen sind gleich, wenn sie denselben Wert haben.
:::

::: zusammen
## 5. Abstrakte Klassen und Schnittstellen

::: kann
- ☐ Ich erkläre eine **abstrakte Klasse**: `public abstract class GeometricObject` mit der abstrakten Methode `public abstract double area();` ohne Rumpf. Von ihr gibt es kein `new`, wohl aber Variablen ihres Typs, und ihr Konstruktor läuft über `super(...)` mit.
- ☐ Ich weiß: Eine Unterklasse, von der es Objekte geben soll, implementiert jede abstrakte Methode. Sonst meldet der Compiler „… ist nicht abstrakt und setzt die abstrakte Methode … nicht außer Kraft“.
:::
:::

::: kann
- ☐ Ich schreibe eine **Schnittstelle** (`interface Paintable` mit `void paintTo(Graphics g);`) und eine Klasse, die sie mit `implements` erfüllt. Dort sind die Methoden `public`.
- ☐ Ich vergleiche: Eine abstrakte Klasse darf Attribute, Konstruktoren und fertigen Code haben, eine Schnittstelle hat nur Methodenköpfe. Eine Klasse hat genau eine Oberklasse und beliebig viele Schnittstellen. Faustregel: „ist ein“ spricht für eine Oberklasse, „kann“ für eine Schnittstelle.
- ☐ Ich lese `interface GameObject extends Movable, Paintable` und weiß, dass auch geerbte Methoden (`getWidth()` aus `GeometricObject`) eine Schnittstelle erfüllen.
- ☐ Ich erkläre, warum `p.area()` nicht übersetzt, wenn `p` den Typ `Paintable` hat.
- ☐ Ich zeichne von Hand: «abstract» über dem Klassennamen, `{abstract}` hinter der abstrakten Methode, «interface» über der Schnittstelle, `implements` als gestrichelte Linie mit hohlem Dreieck.
:::

**Nachlesen:** Blatt „Das Oval wird sichtbar: Fenster und Paintable“ (26.11., Aufgabe 2); Blatt „Die Figuren lernen laufen“ (02.12., Aufgabe 1: `Movable` und `GameObject`). **Anschauen:** die Präsentation vom 03.12., <https://learn.schiller-offenburg.de/praesentationen/lk-abstrakte-klassen-und-schnittstellen.html> **Üben:** „K2 Vorbereitung“, Lektion „Abstrakte Klassen und Schnittstellen“; „E2 Das Spiel, Teil 2“, Lektion 5 „Zeichnen und Schnittstellen“; „E2 Das Spiel, Teil 3“, Lektion 1 „Zeichnen und Schnittstellen: Training“ und Lektion 10 „Abstrakte Klassen und Schnittstellen“.

::: zusammen
**Probier dich (5):** `GeometricObject` ist jetzt wie in der Präsentation abstrakt und hat `public abstract double area();`. `SimpleOval` und `SimpleRectangle` implementieren `area`, `PaintableOval` erbt von `SimpleOval` und implementiert `Paintable`.

**a)** Entscheide für jede Zeile, ob der Compiler sie übersetzt, und begründe in einem Satz.

1. `GeometricObject g = new GeometricObject(20, 10);`
2. `GeometricObject g = new SimpleOval(20, 10, 0, 0);`
3. `public class Dreieck extends GeometricObject { }`
4. `Paintable p = new PaintableOval(20, 10, 0, 0);` und danach `p.area();`
5. `public class Ball extends SimpleOval, SimpleRectangle { }`

**b)** Erläutere an je einem Beispiel aus dem Spiel, wann eine abstrakte Klasse passt und wann eine Schnittstelle. **c)** Stelle die abstrakte Klasse `GeometricObject` mit `width`, `height`, `area()` und `isLargerThan(that : GeometricObject)` als Klassenkasten von Hand dar.
:::

::: zusammen
## 6. Generische Listen

::: kann
- ☐ Ich lege eine Liste an: `List<Paintable> teile = new ArrayList<Paintable>();`. Links steht die Schnittstelle `List`, nur beim `new` die Klasse. So lässt sich die Liste später austauschen.
- ☐ Ich nutze `add(x)`, `get(i)` (der erste Index ist 0), `size()` und `remove(i)` und weiß: Nach `remove(i)` rückt alles dahinter um eins nach vorn.
:::
:::

::: kann
- ☐ Ich durchlaufe eine Liste mit **for-each** (`for (Paintable pa : teile)`) und mit der Zählschleife (`for (int i = 0; i < teile.size(); i++)`).
- ☐ Ich erkläre, warum beim **Entfernen in der Zählschleife** ein Element übersprungen wird, und behebe das, zum Beispiel durch Rückwärtszählen.
- ☐ Ich vergleiche Array und Liste: feste Länge gegen `add` und `remove`, `a.length` gegen `size()`, `a[i]` gegen `get(i)`. In spitzen Klammern steht ein Klassen- oder Schnittstellentyp, für ganze Zahlen `List<Integer>`.
:::

**Nachlesen:** Blatt „Viele Figuren: Bilder und Listen“ (01.12., Aufgabe 2 und das Listen-Rennen). **Anschauen:** <https://learn.schiller-offenburg.de/praesentationen/lk-bilder-und-listen.html> **Üben:** „K2 Vorbereitung“, Lektion „Generische Listen“; „E2 Das Spiel, Teil 3“, Lektion 2 „Bilder und Listen“ und Lektion 3 „Bilder und Listen: Training“.

::: zusammen
**Probier dich (6):** Die Schleife soll alle Loks aus der Liste entfernen.

```java
List<String> figuren = new ArrayList<String>();
figuren.add("Lok"); figuren.add("Frosch"); figuren.add("Lok");
figuren.add("Lok"); figuren.add("Baum");
for (int i = 0; i < figuren.size(); i++) {
    if (figuren.get(i).equals("Lok")) {
        figuren.remove(i);
    }
}
System.out.println(figuren.size() + " " + figuren.get(1));
```

**a)** Bestimme mit einer Tabelle (Spalten `i` und Liste), was am Ende in der Liste steht, und gib die Ausgabe an. **b)** Belege den Fehler mit einem Testfall und korrigiere die Schleife. **c)** Implementiere `public static double gesamtflaeche(List<GeometricObject> figuren)` mit einer for-each-Schleife.
:::

::: loesung
## Lösungen der Probieraufgaben

Erst nach dem eigenen Versuch lesen. Alle Ausgaben stammen aus Läufen mit `javac` und `java` 25.
:::

::: zusammen
**(F) a)** Die Methode prüft, ob der Punkt `v` in der Figur liegt, also im Rechteck mit der linken oberen Ecke `pos`, der Breite `width` und der Höhe `height`, den Rand eingeschlossen. Dann liefert sie `true`, sonst `false`.

**(F) b)** Testfall: neuer Frosch, zweimal `treffer()`, dann den Frosch ausgeben. Erwartet `Frosch mit 1 Leben`, tatsächlich `Frosch mit 3 Leben`. Ursache: `int leben = 3;` legt eine **lokale Variable** an, die das Attribut `leben` verdeckt. Die Methode zieht von der lokalen Variable ab, und die verschwindet am Ende des Aufrufs. Das Attribut bleibt 3. Korrektur: die Zeile `int leben = 3;` streichen.
:::

::: zusammen
**(1) Frosch**

```java
public class Frosch {
    private int leben;

    public Frosch() {
        leben = 3;
    }

    public void treffer() {
        if (leben > 0) {
            leben = leben - 1;
        }
    }

    public boolean istLebendig() {
        return leben > 0;
    }

    public String toString() {
        return "Frosch mit " + leben + " Leben";
    }

    public static void main(String[] args) {
        Frosch f = new Frosch();
        f.treffer();
        f.treffer();
        f.treffer();
        f.treffer();
        System.out.println(f.istLebendig());
        System.out.println(f);
    }
}
```

Ausgabe: `false` und `Frosch mit 0 Leben`. Der vierte Treffer ändert nichts mehr. `println(f)` ruft `toString()` von selbst auf.
:::

::: zusammen
**(2) Referenzen**

**a)**

```
false
true
(4.0,5.0)
false
(1.0,2.0) (2.0,4.0)
```

`q` zeigt auf dasselbe Objekt wie `p`, deshalb ändert `q.addMod(...)` auch `p`. `r` bleibt `(1.0,2.0)`, weil `add` einen neuen Punkt liefert.
:::

::: zusammen
**b)** `p` und `q` zeigen auf **dasselbe** Objekt (4.0, 5.0), `r` auf (1.0, 2.0). Insgesamt **vier** `Vertex`-Objekte: `new` in Zeile 1 und 3, `new Vertex(3, 3)` als Argument und das `new` in `add`, das den Punkt für `s` baut. `Vertex q = p;` erzeugt keins.

**c)** `getAnzahlKonten()` ist `static`: Die Methode gehört zur Klasse und liest das statische Attribut `anzahlKonten`, das es einmal für alle Konten gibt, auch ohne ein Objekt. `getKontostand()` ist eine Objektmethode: Ohne Objekt ist unklar, wessen Kontostand gemeint ist. Der Compiler meldet sinngemäß „Methode getKontostand() ist nicht statisch und kann nicht aus einem statischen Kontext referenziert werden“.
:::

::: zusammen
**(3) Muenze**

```java
public class Muenze extends GeometricObject {
    private int wert;

    public Muenze(int wert, double x, double y) {
        super(20, 20, new Vertex(x, y));
        this.wert = wert;
    }

    public int getWert() {
        return wert;
    }

    @Override
    public String toString() {
        return "Muenze " + wert + ": " + super.toString();
    }
}
```

`super(...)` steht als erste Anweisung. `this.wert = wert;` braucht `this`, weil der Parameter genauso heißt wie das Attribut.

**b)** `400.0`. `area` ist von `GeometricObject` geerbt und rechnet Breite mal Höhe.

**c)** **Überschreiben:** `toString()` in `Muenze` hat dieselbe Signatur wie in `GeometricObject` und ersetzt die geerbte Fassung für Münzen (`@Override`). **Überladen:** `move()` und `move(Vertex v)` heißen gleich und haben verschiedene Parameterlisten. Beide stehen nebeneinander, beim Aufruf entscheiden die Argumente.
:::

::: zusammen
**(4) Polymorphie**

| Zeile | Ergebnis | Fassung aus |
|-------------------------------|-----------------------------------------------|----------------------------------|
| `b.area()` | `157.07963267948966` (50 · π) | `SimpleOval` |
| `b.toString()` | `SimpleOval(width=20.0,height=10.0,pos=(0.0,0.0))` | `SimpleOval`, darin `super.toString()` aus `GeometricObject` |
| `a.isLargerThan(b)` | `true` (200 ist größer als 157,08) | `GeometricObject`, darin `that.area()` aus `SimpleOval` |
| `a.equals(b)` | `true` | `GeometricObject`: Ein Oval ist eine Figur, Breite, Höhe und Ecke stimmen |
| `b.equals(a)` | `false` | `SimpleOval`: `a instanceof SimpleOval` ist falsch |
| `SimpleOval s = b;` | Compilerfehler „Inkompatible Typen“ | Der Compiler kennt nur den Typ `GeometricObject` von `b`. Mit Cast `(SimpleOval) b` geht es |
| `SimpleOval t = (SimpleOval) a;` | übersetzt, bricht beim Laufen mit `ClassCastException` ab | Das Objekt in `a` ist kein Oval |

Wer nach dem Typ der Variablen geht, tippt bei `b.area()` auf `200.0`. Es entscheidet aber das `new`.
:::

::: zusammen
**b)**

```java
@Override
public boolean equals(Object thatObject) {
    if (thatObject instanceof Muenze) {
        Muenze that = (Muenze) thatObject;
        return this.wert == that.wert;
    }
    return false;
}
```

Probe: `new Muenze(5, 0, 0).equals(new Muenze(5, 40, 40))` ergibt `true`, mit `new Muenze(2, 0, 0)` und mit `"5"` jeweils `false`.
:::

::: zusammen
**(5) Abstrakte Klassen und Schnittstellen**

**a)**

1. **Fehler:** „GeometricObject ist abstrakt, kann nicht instanziiert werden“. Von einer abstrakten Klasse gibt es kein `new`.
2. **Übersetzt:** Eine Variable vom Typ der abstrakten Klasse darf auf ein Objekt einer Unterklasse zeigen.
3. **Fehler:** „Dreieck ist nicht abstrakt und setzt die abstrakte Methode area() in GeometricObject nicht außer Kraft“. Ausweg: `area` implementieren oder `Dreieck` ebenfalls abstrakt machen.
4. **Fehler** bei `p.area()`: „Symbol nicht gefunden“. `Paintable` verspricht nur `paintTo`, und beim Übersetzen zählt der Typ der Variablen.
5. **Fehler:** Eine Klasse erbt von genau einer Oberklasse (der Compiler meldet „'{' erwartet“). Sonst kämen zwei Fassungen von `area` an.
:::

::: zusammen
**b)** **Abstrakte Klasse `GeometricObject`:** Oval, Rechteck und Bild **sind** Figuren. Sie teilen Attribute (`width`, `height`, `pos`) und fertigen Code (`moveTo`, `isLargerThan`), nur die Fläche hängt von der Form ab. **Schnittstelle `Paintable`:** Oval, Baum und Szene **können** sich zeichnen, sind sonst aber nicht verwandt. Das Panel braucht von ihnen nur `paintTo`.

**c)**

```
+-------------------------------------------+
|                «abstract»                 |
|              GeometricObject              |
+-------------------------------------------+
| + width : double                          |
| + height : double                         |
+-------------------------------------------+
| + area() : double {abstract}              |
| + isLargerThan(that : GeometricObject)    |
|     : boolean                             |
+-------------------------------------------+
```

Am Rechner stehen der Klassenname und die abstrakte Methode kursiv. Von Hand sieht man Kursivschrift kaum, deshalb «abstract» und `{abstract}`.
:::

::: zusammen
**(6) Listen**

**a)**

| `i` | Liste vor dem Schritt | was passiert |
|-----|-----------------------------------|------------------------------------------|
| 0 | Lok, Frosch, Lok, Lok, Baum | Lok an Index 0: `remove(0)` |
| 1 | Frosch, Lok, Lok, Baum | Lok an Index 1: `remove(1)` |
| 2 | Frosch, Lok, Baum | Baum an Index 2: bleibt |
| 3 | Frosch, Lok, Baum | `3 < 3` ist falsch, Ende |

Am Ende: Frosch, Lok, Baum. Ausgabe: `3 Lok`.
:::

::: zusammen
**b)** Testfall: Eingabe Lok, Frosch, Lok, Lok, Baum. Erwartet Frosch, Baum (Größe 2), tatsächlich Frosch, Lok, Baum (Größe 3). Nach `remove(1)` rückt die zweite Lok von Index 2 auf Index 1, die Schleife zählt aber weiter auf `i = 2` und überspringt sie. Korrektur durch Rückwärtszählen (dann gibt das Programm `2 Baum` aus):

```java
for (int i = figuren.size() - 1; i >= 0; i--) {
    if (figuren.get(i).equals("Lok")) {
        figuren.remove(i);
    }
}
```

Auch richtig: nach `figuren.remove(i);` die Zeile `i--;` ergänzen, damit derselbe Index noch einmal geprüft wird.

**c)**

```java
public static double gesamtflaeche(List<GeometricObject> figuren) {
    double summe = 0;
    for (GeometricObject f : figuren) {
        summe = summe + f.area();
    }
    return summe;
}
```

Mit `new GeometricObject(20, 10)` und `new SimpleOval(20, 10, 0, 0)` in der Liste ergibt das `357.0796326794897`: Für jedes Element läuft das `area` seiner Klasse. Eine leere Liste ergibt `0.0`.
:::

