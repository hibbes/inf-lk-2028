<style>
table { width: calc(100% - 1px); }
td code { font-size: 8pt; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
p, li { orphans: 3; widows: 3; }
h2 { break-after: avoid; }
pre { break-inside: avoid; }
svg.uml text { font-family: "Noto Sans Mono", "DejaVu Sans Mono", monospace; font-size: 12px; }
svg.uml { display: block; margin: 0.3em 0 0.6em 0; }
.hakt { border-left: 4px solid #ffd566; background: #fff9e6; padding: 4px 10px 2px 10px; margin: 0.5em 0 0.9em 0; break-inside: avoid; }
.hakt p { margin: 0 0 0.3em 0; }
.hakt ul { margin: 0.1em 0 0.3em 1.2em; }
.hakt li { margin-bottom: 0.15em; }
@page { @bottom-left { content: "Informatik LK J1 · Probeklausur K2 · Musterlösung"; font-family: 'Noto Sans', sans-serif; font-size: 8pt; color: #555; }
  @bottom-right { content: "Seite " counter(page) " von " counter(pages); font-family: 'Noto Sans', sans-serif; font-size: 8pt; color: #555; } }
</style>

# Probeklausur K2: Musterlösung

**Informatik LK J1 | zum Üben, keine Note | 42 BE**

Lies das erst, wenn deine 90 Minuten um sind. Verbessere in einer anderen Farbe und zähl deine BE in die Tabelle auf Seite 1 der Probeklausur. Alle Ausgaben und Compilermeldungen stammen aus Läufen mit `javac` und `java` 25 auf Deutsch; BlueJ formuliert manche Meldungen etwas anders.

**So zählst du deine BE:** Es gibt nur ganze BE. Eine andere Lösung, die dasselbe leistet, zählt genauso. Kleine Schreibfehler im Code (fehlendes Semikolon, Klammer, Groß- und Kleinschreibung) kosten nichts, wenn klar ist, was gemeint ist. Hast du dich früh verrechnet und danach mit deinem falschen Wert richtig weitergerechnet, bekommst du die BE für die weiteren Schritte (Folgefehler). Beim Operator **beschreiben** reicht es nicht, den Code Zeile für Zeile vorzulesen.

| Nr. | Inhalt | BE | Richtzeit |
|-----|------------------------------------------------------------------------------|------|-----------|
| 1 | Polymorphie über drei Stufen: welche Fassung läuft, `super.toString()`, Typ der Variablen, `instanceof`, `ClassCastException` | 7 | 11 min |
| 2 | Drei Fehler in `Bestenliste`: `List<int>`, verdecktes Attribut mit NullPointerException, Ganzzahldivision | 6 | 10 min |
| 3 | `Energieleiste`: Setter mit Prüfung, `static`, Kapselung, Zweck beschreiben, Überladen und Überschreiben | 8 | 12 min |
| 4 | Abstrakte Klasse `Pflanze` und `Tomate` mit Schnittstelle aus dem Diagramm; `Kuerbis` darstellen | 10 | 22 min |
| 5 | Zwei Tomaten: `equals` und `==`, Verweis als Parameter, Attribut und lokale Variable | 7 | 10 min |
| 6 | Statische Methode mit Liste und `main`: Objekte erzeugen, Ausgabe angeben | 4 | 8 min |
| | **Summe** | **42** | **73 min** |

Dazu etwa 6 Minuten zum Lesen und 11 Minuten Puffer zum Durchsehen.

**Wo stehst du?** So viele Notenpunkte entsprächen deinen BE in einer Klausur mit 42 BE:

| BE | 42–40 | 39–38 | 37–36 | 35–34 | 33–32 | 31–30 | 29–28 | 27–26 |
|---------|---------|---------|---------|---------|---------|---------|---------|---------|
| **NP** | **15** | **14** | **13** | **12** | **11** | **10** | **9** | **8** |

| BE | 25–24 | 23–21 | 20–19 | 18–17 | 16–14 | 13–12 | 11–9 | 8–0 |
|---------|---------|---------|---------|---------|---------|---------|---------|---------|
| **NP** | **7** | **6** | **5** | **4** | **3** | **2** | **1** | **0** |

<div style="page-break-before: always;"></div>

## Aufgabe 1: Schilder am Weg (7 BE)

**a) (2 BE)** Ausgabe:

```
Schild Achtung | Schild Info
Halt! Schild Achtung
```

1 BE je Zeile. Zeile 4: `s` zeigt auf einen `Warnschild`. `Warnschild` hat kein eigenes `toString()`, es läuft das aus `Schild`, und darin ruft `text()` die Fassung aus `Warnschild` auf. `p` zeigt auf ein gewöhnliches `Schild`: `Schild Info`. Zeile 5: siehe c).

**b) (3 BE)** 1 BE je Zeile, wenn Ergebnis oder Fehlerart **und** Begründung stimmen. Bei Nr. 3 reicht „Laufzeitfehler“, der Name `ClassCastException` ist keine Bedingung.

| Nr. | Ausdruck | Ergebnis oder Fehlerart | Begründung |
|-----|----------------------------|--------------------------|---------------------------------------------------------------|
| 1 | `g.text()` | Compilerfehler | Der Typ der Variablen `g` ist `GeometricObject`, und dort gibt es kein `text()`. Dass das Objekt ein `Stoppschild` ist, sieht der Compiler nicht. Meldung: „Symbol nicht gefunden … Symbol: Methode text() Ort: Variable g von Typ GeometricObject“. |
| 2 | `p instanceof GeometricObject` | `true` | `instanceof` fragt nach der Klasse des Objekts. Das Objekt ist ein `Schild`, und `Schild` erbt über `PaintableRectangle` von `GeometricObject`. |
| 3 | `((Warnschild) p).text()` | Laufzeitfehler: `ClassCastException` | Der Cast übersetzt, weil `p` auf einen `Warnschild` zeigen könnte. Das Objekt ist aber ein gewöhnliches `Schild`, und ein `Schild` ist kein `Warnschild` (umgekehrt ist jeder `Warnschild` ein `Schild`). |

**c) (2 BE)** *So könnte deine Antwort lauten:* „`g` hat den Typ `GeometricObject`, das Objekt ist ein `Stoppschild`. Welche Fassung läuft, entscheidet die Klasse des Objekts. Also läuft `toString()` aus `Stoppschild`, und `super.toString()` ruft die Fassung der nächsten Oberklasse auf, die eine hat: `Warnschild` hat keine, also die aus `Schild`. Dort steht der Aufruf `text()`. Auch er geht an dasselbe Objekt, den `Stoppschild`, und auch hier entscheidet die Klasse des Objekts: `Stoppschild` hat `text()` von `Warnschild` geerbt, deshalb kommt `Achtung` heraus, obwohl der Aufruf in der Klasse `Schild` steht.“

1 BE: `toString()` aus `Stoppschild`, über `super` die Fassung aus `Schild`. 1 BE: `text()` aus `Warnschild`, mit dem Grund, dass auch in geerbten Methoden die Klasse des Objekts entscheidet.

::: hakt
**Wenn es hakt**

- **`Schild Info` in Zeile 4 für `s`?** Du bist nach dem Typ der Variablen gegangen. Beim Ausführen zählt das Objekt hinter `new`, auch für Aufrufe, die in einer geerbten Methode stehen.
- **`Halt! Schild Info` in Zeile 5?** `super.toString()` wechselt nur die Fassung von `toString()`. Das Objekt bleibt der `Stoppschild`, und dessen `text()` liefert `Achtung`.
- **Nr. 1 als Laufzeitfehler?** Ob eine Methode aufgerufen werden darf, prüft der Compiler am Typ der Variablen, also vor dem Ausführen.
- **Nr. 3 als Compilerfehler?** Ein Cast nach unten übersetzt fast immer; erst beim Ausführen prüft Java, ob das Objekt passt.
- Nachlesen und üben: Wiederholliste Abschnitt 4, Schmiede-Einheit „K2 Vorbereitung“, Lektion „Polymorphie und equals“.
:::

<div style="page-break-before: always;"></div>

## Aufgabe 2: Fehler finden (6 BE)

Je Fehler 2 BE: 1 BE für Zeile, Fehlerart und Beleg, 1 BE für eine Korrektur, die den Fehler behebt.

**Zeile 2, Compilerfehler.** In spitzen Klammern muss ein Referenztyp stehen (eine Klasse oder eine Schnittstelle wie `Paintable`), `int` ist ein einfacher Datentyp. *Beleg:* Der Compiler meldet „Unerwarteter Typ. Erforderlich: Referenz, Ermittelt: int“. *Korrektur:* `private List<Integer> punkte;`

**Zeile 4, Laufzeitfehler.** `List<Integer> punkte = …` legt im Konstruktor eine **lokale Variable** an, die das Attribut verdeckt. Das Attribut `punkte` bleibt `null`. *Beleg:* `Bestenliste b = new Bestenliste();` und danach `b.eintragen(3);` bricht in Zeile 7 mit einer `NullPointerException` ab. *Korrektur:* `punkte = new ArrayList<Integer>();` (oder `this.punkte = new ArrayList<Integer>();`)

**Zeile 14, semantischer Fehler.** `summe / punkte.size()` teilt zwei ganze Zahlen. Java schneidet dabei die Nachkommastellen ab, erst danach wird das Ergebnis zum `double`. *Beleg:* Eingabe `eintragen(3)`, `eintragen(4)`, dann `durchschnitt()`. Erwartet `3.5`, tatsächlich `3.0`. *Korrektur:* `return (double) summe / punkte.size();`

Gleichwertige Korrekturen (gelaufen, liefern `3.5`): in Zeile 10 `double summe = 0;` oder in Zeile 14 `summe * 1.0 / punkte.size()`. Für den Laufzeitfehler zählt auch die Angabe „Zeile 7“, wenn du als Ursache das verdeckte Attribut aus Zeile 4 nennst und dort korrigierst.

::: hakt
**Wenn es hakt**

- **Testfall `5, 10, 6` aus dem Aufgabentext?** Damit siehst du den Fehler nicht: 21 / 3 ist genau 7. Nimm Punktzahlen, deren Mittelwert keine ganze Zahl ist, etwa 3 und 4.
- **Korrektur `(double) (summe / punkte.size())`?** Sie ändert nichts (gelaufen: wieder `3.0`): Die Klammer teilt zuerst ganzzahlig, der Cast kommt zu spät.
- **Zeile 4 übersehen?** Steht vor einem Namen ein Typ, wird eine neue Variable angelegt. Im Rumpf des Konstruktors ist das fast immer ein Fehler, wenn es ein Attribut mit demselben Namen gibt. In der Parameterliste ist es dagegen richtig, wie bei `Kuerbis(double x, int duenger)` in Aufgabe 4.
- **Beleg ohne „erwartet“?** Zu einem Testfall gehören immer drei Dinge: Eingabe, erwartetes und tatsächliches Ergebnis.
- Nachlesen und üben: Wiederholliste „Fertigkeiten, die in jeder Aufgabe zählen“ und Abschnitt 6, Schmiede-Einheit „K1 Nacharbeit“, Lektion „F3 Fehler finden und mit Testfall belegen“ und „F7 Attribut oder lokale Variable“.
:::

<div style="page-break-before: always;"></div>

## Aufgabe 3: Die Energieleiste (8 BE)

**a) (3 BE)** Ausgabe:

```
10 60
Energie 10 von 60 true
```

So läuft es ab (`maximum` ist am Anfang 100):

| Zeile | was passiert | `energie` von `a` | `energie` von `b` | `maximum` |
|-------|-----------------------------------------------------------|-------------|-------------|-----------|
| 1 | Der Konstruktor ruft `setEnergie(150)` auf, der Setter kappt auf 100 | 100 | | 100 |
| 2 | `this(pos, maximum)` ruft den anderen Konstruktor mit 100 auf | 100 | 100 | 100 |
| 3 | Das statische Attribut gibt es einmal für alle Leisten | 100 | 100 | 60 |
| 4 | `setEnergie(70)`: 70 ist größer als das neue Maximum 60 | 100 | 60 | 60 |
| 5 | `setEnergie(10)` | 10 | 60 | 60 |
| 7 | `4 * 10 < 60` ist wahr | 10 | 60 | 60 |

1 BE für die `10` (die 150 wurde schon beim Erzeugen auf 100 gekappt). 1 BE für die `60` (das neue Maximum gilt auch für `b`). 1 BE für `Energie 10 von 60 true`.

**b) (2 BE)** *So könnte deine Antwort lauten:* „`istKritisch()` meldet, ob die Leiste fast leer ist: Die Methode liefert `true`, wenn die Energie weniger als ein Viertel der höchsten Energie beträgt, sonst `false`. Bei `maximum` 60 ist das bis 14 der Fall. Das Spiel kann dann zum Beispiel warnen oder die Leiste rot färben.“ 1 BE für die Bedingung in eigenen Worten (weniger als ein Viertel des Maximums), 1 BE für die Bedeutung der Rückgabe (fast leer, Warnung). „Rechnet 4 mal `energie` und vergleicht mit `maximum`“ liest nur vor: höchstens 1 BE.

**c) (2 BE)** 2 BE bei vier richtigen Zeilen mit Begründung, 1 BE bei drei.

| Zeile | übersetzt? | Begründung |
|-----------------------------------|------------|-----------------------------------------------------|
| `a.energie = 50;` | nein | `energie` ist `private`, nur der Code in `Energieleiste` darf es lesen und ändern. Meldung: „energie hat private-Zugriff in Energieleiste“. |
| `Energieleiste.setMaximum(80);` | ja | `setMaximum` ist `static` und gehört zur Klasse, man ruft sie über den Klassennamen auf. |
| `int e = Energieleiste.getEnergie();` | nein | `getEnergie()` ist eine Objektmethode: Ohne Objekt ist unklar, wessen Energie gemeint ist. Meldung: „Methode getEnergie() ist nicht statisch und kann nicht aus einem statischen Kontext referenziert werden“. |
| `new Energieleiste(100, 8, new Vertex(0, 0));` | nein | `Energieleiste` hat nur die Konstruktoren mit `(Vertex, int)` und `(Vertex)`. Konstruktoren werden nicht vererbt, den von `GeometricObject` gibt es für `Energieleiste` nicht. Meldung: „Konstruktor für Energieleiste(int,int,Vertex) nicht geeignet“. |

::: zusammen
**d) (1 BE)** Die beiden Konstruktoren sind **überladen**: gleicher Name, verschiedene Parameterlisten, beide stehen nebeneinander in derselben Klasse. `toString()` ist **überschrieben**: dieselbe Signatur wie `toString()` in `GeometricObject`, die geerbte Fassung wird für Energieleisten ersetzt (dafür steht `@Override`). Das BE gibt es, wenn beide Zuordnungen mit Merkmal stimmen.
:::

::: hakt
**Wenn es hakt**

- **`60 60` und `Energie 60 von 60 false`?** Du hast übersehen, dass schon der Konstruktor den Setter aufruft: Die 150 wird beim Erzeugen auf 100 gekappt (gelaufen mit einem Konstruktor, der `energie = e;` schreibt: genau diese Ausgabe).
- **`10 70` und `Energie 10 von 100 true`?** Du hast `maximum` behandelt, als hätte jede Leiste ihr eigenes. Ein `static`-Attribut gibt es nur einmal; nach Zeile 3 gilt 60 für alle Leisten.
- **Und warum zeigt `a` vor Zeile 5 noch 100, obwohl das Maximum 60 ist?** Zeile 3 ändert nur `maximum`. Die Energie einer Leiste ändert sich erst, wenn ihr Setter läuft.
- **Bei b) den Code vorgelesen?** Frag dich: Wozu braucht das Spiel diese Methode? Was bedeutet `true` für die Spielerin?
- Nachlesen und üben: Wiederholliste Abschnitte 1 bis 3, Schmiede-Einheit „K2 Vorbereitung“, Lektionen „Klassen, Objekte und Kapselung“ und „Referenzen, null und static“, dazu „K1 Nacharbeit“, Lektion „F8 Den Zweck einer Methode beschreiben“.
:::

<div style="page-break-before: always;"></div>

## Aufgabe 4: Vom Diagramm zum Code (10 BE)

**a) (8 BE)** Je 1 BE:

1. Klassenkopf `public abstract class Pflanze extends GeometricObject`
2. Attribut `private int alter` und `getAlter()`, das es liefert
3. Konstruktor mit `super(w, 0, new Vertex(x, 300))` als erster Anweisung
4. `public abstract double zuwachs();` ohne Rumpf
5. `wachse()`: `height` wird um `zuwachs()` größer
6. `wachse()`: `pos.y` wird um denselben Betrag kleiner, danach `alter` um 1 größer
7. Klassenkopf `public class Tomate extends Pflanze implements Erntbar` mit Konstruktor `super(30, x)`
8. `zuwachs()` liefert 10, `istReif()` liefert `getAlter() >= 4`

::: zusammen
```java
public abstract class Pflanze extends GeometricObject {

    private int alter;

    public Pflanze(double w, double x) {
        super(w, 0, new Vertex(x, 300));
        alter = 0;
    }

    public int getAlter() {
        return alter;
    }

    public abstract double zuwachs();

    public void wachse() {
        double z = zuwachs();
        height = height + z;
        pos.y = pos.y - z;
        alter = alter + 1;
    }

    @Override
    public String toString() {
        return "Pflanze bei " + pos + ", Alter " + alter;
    }
}
```
:::

::: zusammen
```java
public class Tomate extends Pflanze implements Erntbar {

    public Tomate(double x) {
        super(30, x);
    }

    @Override
    public double zuwachs() {
        return 10;
    }

    @Override
    public boolean istReif() {
        return getAlter() >= 4;
    }
}
```

Kontrolle (gelaufen): Eine neue Tomate bei x = 0 steht nach viermaligem `wachse()` bei `(0.0,260.0)`, ist 40 hoch und reif. Ihre Unterkante liegt immer bei y = 300.
:::

Gleichwertig (alle gelaufen, gleiche Ausgaben in Aufgabe 5 und 6): `alter = 0;` weglassen (ein `int`-Attribut startet mit 0); `height += zuwachs(); pos.y -= zuwachs(); alter++;`; `pos = new Vertex(pos.x, pos.y - zuwachs());`. `toString()` war nicht verlangt, `@Override` ist keine Bedingung.

::: hakt
**Wenn es hakt**

- **„Pflanze ist nicht abstrakt und setzt die abstrakte Methode zuwachs() in Pflanze nicht außer Kraft“:** Hat eine Methode `abstract`, muss es auch im Klassenkopf stehen.
- **`return alter >= 4;` in `Tomate`:** Compilerfehler „alter hat private-Zugriff in Pflanze“. Auch eine Unterklasse kommt an private Attribute nur über den Getter. Dafür steht `getAlter()` im Diagramm.
- **`super(w, 0, x, 300)`:** `GeometricObject` hat keinen Konstruktor mit vier Zahlen, die Ecke ist ein `Vertex` (Meldung „Konstruktor für GeometricObject(double,int,double,int) nicht geeignet“).
- **`super(...)` in `Pflanze` vergessen?** Dann ruft Java still den parameterlosen Konstruktor `GeometricObject()` auf, den unser `GeometricObject` aus dem Unterricht hat (Seite 2 zeigt ihn nicht; ohne ihn wäre es ein Compilerfehler): Die Pflanze wird 10 mal 10 groß und steht bei (0, 0) statt auf dem Boden (gelaufen: Aufgabe 5 gibt dann `Pflanze bei (0.0,-10.0)` aus).
- **`super(30, x)` in `Tomate` vergessen?** Compilerfehler „Konstruktor Pflanze in Klasse Pflanze kann nicht auf die angegebenen Typen angewendet werden“, weil `Pflanze` keinen Konstruktor ohne Parameter hat.
- **`pos.y = pos.y + z`?** Dann sinkt die Pflanze in den Boden, weil y nach unten wächst (gelaufen: `(40.0,310.0)` in Aufgabe 5).
- **`implements Erntbar` vergessen?** Mit `@Override` über `istReif()` meldet der Compiler „Methode überschreibt oder implementiert keine Methode aus einem Supertyp“. Ohne `@Override` übersetzt `Tomate` zwar, aber `Erntbar e = t;` aus Aufgabe 5 nicht mehr: „Inkompatible Typen: Tomate kann nicht in Erntbar konvertiert werden“.
:::

**b) (2 BE)** 1 BE für den Klassenkasten: Name `Kuerbis` ohne «abstract», `- duenger : int`, Konstruktor mit `x` und `duenger`, `zuwachs()` und `istReif()` ohne `{abstract}`. 1 BE für beide Verbindungen: durchgezogene Linie mit hohlem Dreieck an `Pflanze` (erbt), gestrichelte Linie mit hohlem Dreieck an `Erntbar` (implementiert). Die Reihenfolge der Konstruktorparameter ist frei, Java-Schreibweise (`- int duenger`) zählt auch. Breite 50, `5 + duenger` und „reif ab 6“ gehören nicht in den Kasten; als Notiz daneben schaden sie nicht.

::: zusammen
<svg class="uml" width="520" height="252" viewBox="0 0 520 252" xmlns="http://www.w3.org/2000/svg">
<g fill="#fff" stroke="#111" stroke-width="1.3">
<rect x="20" y="10" width="200" height="44"/>
<rect x="280" y="10" width="200" height="44"/>
<rect x="60" y="120" width="350" height="122"/>
</g>
<g stroke="#111" stroke-width="1.3" fill="none">
<line x1="60" y1="146" x2="410" y2="146"/>
<line x1="60" y1="170" x2="410" y2="170"/>
<line x1="120" y1="72" x2="120" y2="120"/>
<line x1="380" y1="72" x2="380" y2="120" stroke-dasharray="7,5"/>
</g>
<g fill="#fff" stroke="#111" stroke-width="1.3">
<polygon points="120,55 111,72 129,72"/>
<polygon points="380,55 371,72 389,72"/>
</g>
<g fill="#000">
<text x="120" y="27" text-anchor="middle">«abstract»</text>
<text x="120" y="45" text-anchor="middle" font-weight="bold">Pflanze</text>
<text x="380" y="27" text-anchor="middle">«interface»</text>
<text x="380" y="45" text-anchor="middle" font-weight="bold">Erntbar</text>
<text x="235" y="138" text-anchor="middle" font-weight="bold">Kuerbis</text>
<text x="68" y="163">- duenger : int</text>
<text x="68" y="188">+ Kuerbis(x : double, duenger : int)</text>
<text x="68" y="206">+ zuwachs() : double</text>
<text x="68" y="224">+ istReif() : boolean</text>
</g>
</svg>

Zur Kontrolle der Code dazu (übersetzt; `new Kuerbis(100, 3)` ist nach sechsmal `wachse()` 48 hoch und reif):

```java
public class Kuerbis extends Pflanze implements Erntbar {

    private int duenger;

    public Kuerbis(double x, int duenger) {
        super(50, x);
        this.duenger = duenger;
    }

    @Override
    public double zuwachs() {
        return 5 + duenger;
    }

    @Override
    public boolean istReif() {
        return getAlter() >= 6;
    }
}
```
:::

::: hakt
**Wenn es hakt**

- **Beide Linien gleich gezeichnet?** Erben (`extends`) ist durchgezogen, Implementieren (`implements`) gestrichelt, beide mit hohlem Dreieck an der Oberklasse bzw. Schnittstelle.
- **`{abstract}` hinter `zuwachs()` bei `Kuerbis`?** Der Kürbis setzt die Methode um; abstrakt ist sie nur in `Pflanze`.
- **`alter` noch einmal in den Kasten geschrieben?** In den Kasten der Unterklasse kommt nur, was neu ist oder überschrieben wird.
- Nachlesen und üben: Wiederholliste Abschnitte 3 und 5, Schmiede-Einheit „K2 Vorbereitung“, Lektionen „Vererbung, Überschreiben und UML“ und „Abstrakte Klassen und Schnittstellen“.
:::

<div style="page-break-before: always;"></div>

## Aufgabe 5: Zwei Tomaten (7 BE)

**a) (3 BE)** Ausgabe:

```
false true false
true Pflanze bei (40.0,290.0), Alter 1
```

1 BE für Zeile 5: Nach Zeile 4 ist nur die Tomate von `t` gewachsen (10 hoch, Ecke bei (40, 290)), die von `p` ist noch 0 hoch bei (40, 300), also `false`; `e` zeigt auf dasselbe Objekt wie `t`, also `true`; die Tomate ist erst 1 alt, also nicht reif. 1 BE für das `true` in Zeile 7. 1 BE für `Pflanze bei (40.0,290.0), Alter 1`. `.0` ist keine Bedingung.

**b) (2 BE)** *So könnte deine Antwort lauten:* „Es läuft das `equals` aus `GeometricObject`, denn weder `Pflanze` noch `Tomate` überschreiben es. Es vergleicht Breite, Höhe und Position. In Zeile 5 ist die Tomate von `t` schon 10 hoch, die von `p` noch 0 hoch: `false`. In Zeile 6 lässt `giessen` die Tomate von `p` einmal wachsen. Danach sind beide 30 breit, 10 hoch und haben die Ecke (40, 290): `true`, obwohl es zwei verschiedene Objekte sind.“ 1 BE: Klasse `GeometricObject` mit dem, was verglichen wird. 1 BE: beide Werte mit der Höhe (oder Position) begründet.

**c) (2 BE)** *So könnte deine Antwort lauten:* „`alter` ist in der Klasse `Pflanze` deklariert und gehört zum Objekt: Jede Tomate hat ihr eigenes `alter`, und der Wert bleibt zwischen den Aufrufen erhalten. In Zeile 6 erhöht `q.wachse()` das `alter` der Tomate von `p` auf 1, und Zeile 7 zeigt diese 1 auch nach dem Aufruf noch an. `q` ist in `giessen` deklariert und existiert nur, solange `giessen` läuft. Beim Aufruf bekommt `q` eine Kopie des Verweises aus `p`, zeigt also zuerst auf dieselbe Tomate. `q = new Tomate(0);` ändert nur `q`, `p` zeigt weiter auf seine Tomate. Das zweite `wachse()` trifft die neue Tomate, die nach dem Aufruf verloren ist. Deshalb ist die Tomate von `p` in Zeile 7 nur einmal gewachsen.“ Je 1 BE für das Attribut und für die lokale Variable, jeweils mit Bezug auf Zeile 6 oder 7.

::: hakt
**Wenn es hakt**

- **`false Pflanze bei (0.0,290.0), Alter 1`?** Du hast angenommen, `q = new Tomate(0);` ändere auch `p`. Eine Zuweisung an einen Parameter ändert nur die Kopie des Verweises in der Methode (gelaufen: Diese Ausgabe entsteht, wenn man Zeile 6 durch `p.wachse(); p = new Tomate(0); p.wachse();` ersetzt, also die neue Tomate in `main` selbst zuweist).
- **`false Pflanze bei (40.0,280.0), Alter 2`?** Dann hätten beide `wachse()` die Tomate von `p` getroffen. Das zweite gilt aber schon der neuen Tomate.
- **`false` in Zeile 7, weil es zwei Objekte sind?** Das wäre `t == p`. `equals` vergleicht hier Inhalte, und zwar die, die `GeometricObject` festlegt.
- **`e == t` sei ein Compilerfehler, weil die Typen verschieden sind?** Er übersetzt: `Tomate` implementiert `Erntbar`, beide Variablen dürfen auf dasselbe Objekt zeigen.
- Nachlesen und üben: Wiederholliste Abschnitt 2 und „Attribut oder lokale Variable“, Schmiede-Einheit „K2 Vorbereitung“, Lektion „Referenzen, null und static“, und „K1 Nacharbeit“, Lektion „F7 Attribut oder lokale Variable“.
:::

<div style="page-break-before: always;"></div>

## Aufgabe 6: Ein Beet voller Tomaten (4 BE)

Je 1 BE:

1. `runde` lässt mit einer Schleife jede Pflanze der Liste einmal wachsen
2. Liste mit `List<Pflanze>` und `new ArrayList<Pflanze>()`, Tomaten mit `new` in der richtigen Reihenfolge angehängt
3. drei Runden, dann die zweite Tomate, dann zwei Runden (Schleife oder einzelne Aufrufe)
4. jede Pflanze und `beet.size()` mit `System.out.println` ausgegeben, dazu die passende Ausgabe angegeben

::: zusammen
```java
public static void runde(List<Pflanze> beet) {
    for (Pflanze p : beet) {
        p.wachse();
    }
}

public static void main(String[] args) {
    List<Pflanze> beet = new ArrayList<Pflanze>();
    beet.add(new Tomate(0));
    for (int i = 0; i < 3; i++) {
        runde(beet);
    }
    beet.add(new Tomate(50));
    runde(beet);
    runde(beet);
    for (Pflanze p : beet) {
        System.out.println(p);
    }
    System.out.println(beet.size());
}
```

Ausgabe (gelaufen):

```
Pflanze bei (0.0,250.0), Alter 5
Pflanze bei (50.0,280.0), Alter 2
2
```

Die erste Tomate wächst fünfmal um 10 (Ecke von y = 300 auf 250), die zweite kommt erst nach drei Runden dazu und wächst nur zweimal.
:::

Auch richtig: `runde` mit einer Zählschleife über `beet.size()` und `beet.get(i)`; `System.out.println(beet);` gibt beide Pflanzen in eckigen Klammern in einer Zeile aus. Die angegebene Ausgabe muss zu deinem Code passen.

::: hakt
**Wenn es hakt**

- **Beide Tomaten mit Alter 5?** Die zweite Tomate kommt erst nach drei Runden in die Liste. Was nicht in der Liste steht, wächst in `runde` nicht mit (gelaufen: Mit beiden Tomaten von Anfang an stünden beide bei y = 250).
- **`new List<Pflanze>()`?** Compilerfehler „List ist abstrakt, kann nicht instanziiert werden“: `List` ist eine Schnittstelle, beim `new` steht die Klasse `ArrayList`.
- **`new Pflanze(…)`?** Compilerfehler „Pflanze ist abstrakt, kann nicht instanziiert werden“. Ins Beet kommen Tomaten, die Liste vom Typ `List<Pflanze>` nimmt sie auf.
- **`beet.size()` aufgerufen, aber nicht ausgegeben?** Einen Rückgabewert, den du weder ausgibst noch speicherst, sieht niemand.
- Nachlesen und üben: Wiederholliste Abschnitt 6 und „main schreiben“, Schmiede-Einheit „K2 Vorbereitung“, Lektion „Generische Listen“, und „K1 Nacharbeit“, Lektion „F6 main: Objekte erzeugen und Ergebnisse ausgeben“.
:::
