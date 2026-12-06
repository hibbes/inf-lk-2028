<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
td pre { margin: 0; }
</style>

# Stundendokumentation Informatik LK J1

**Dienstag, 01.12.2026, Doppelstunde (1./2. Std., 7:40 bis 8:25 und 8:30 bis 9:15) im Rechnerraum 0.209 | Viele Figuren: Bilder und Listen, mit Listen-Rennen | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 3.4 „Bildelemente“ und Kapitel 4 „Generische Standardlisten“. **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (7) Ursachen und Auswirkungen von Nullpointerfehlern, (14) generische Datentypen, (15) Sammlungen und Durchlaufen aller Elemente (foreach), (17) Polymorphie, (22) Dokumentationen zu Bibliotheken nutzen. Wir haben mit dem Blatt **„Viele Figuren: Bilder und Listen“** gearbeitet. Es liegt als PDF im Gruppenordner KW49.

## Ziel der Stunde

Eure Szene vom Donnerstag hielt ihre Teile in einem Array, und ein Array hat eine feste Länge. Im Spiel kommen Figuren dazu und verschwinden wieder. Deshalb hast du heute zwei Dinge gelernt: Eine Bilddatei wird mit der Klasse `GeometricImage` zu einer Figur, die sich zeichnen kann wie dein Oval. Und beliebig viele Figuren passen in eine **Liste**: `List<Paintable> teile = new ArrayList<Paintable>();`. Die Liste wächst mit `add`, schrumpft mit `remove`, und eine for-each-Schleife zeichnet jedes Teil genau einmal. Im Listen-Rennen hast du vorausgesagt, was `add`, `get`, `size` und `remove` mit einer Liste machen.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Szene fertig | Szenen vom 26.11. fertig gebaut, dazu die Frage unter dem Gerüst und die Merke-Zeile „Zeichenreihenfolge“ auf dem Blatt vom Donnerstag. |
| Sicherung 26.11. | Die vier Lückensätze vom Donnerstag gemeinsam gefüllt. |
| Bilder | Bilder in den Projektordner geholt. Aufgabe 1 a bis d: `Ladezeit` (Höhe -1 gegen 40), `GeometricImage` mit `paintTo`, der Frosch im Fenster, ein falscher Dateiname. |
| Präsentation Teil 1 | „Bilder und Listen“, Folien 1 bis 4: Toolkit und `ImageIcon`, ein Dialog zum Besprechen zu zweit, `GeometricImage`, Abstimmung zum falschen Dateinamen. |
| Listen | Aufgabe 2 a, c und d: `PaintablesPanel` mit for-each, die Szene als Liste mit Frosch und Münze, `List` und `ArrayList`. Aufgabe 2b haben wir ausgelassen. |
| Präsentation Teil 2 | Folien 5 bis 9: Array oder Liste, `List` und `ArrayList`, Abstimmung zu `get(3)`, Aufrücken nach `remove`, for-each über die Szene, Dialog. |
| Listen-Rennen | Sechs Runden mit Listenleiste und Karten, Bildschirme aus, Auflösung mit `ListenRennen` am Beamer. |
| Sicherung | Präsentation Folien 10 und 11: Selbsttest mit vier Abstimmungen, dann die Frage zu Runde 5 und die Merke-Zeile „Entfernen in der Zählschleife“ auf dem Blatt. |
| Schmiede | Einheit „E2 Das Spiel, Teil 3“, Lektion 2 „Bilder und Listen“. |

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Kopiere aus dem Gruppenordner KW49, Ordner `bilder-bausteine`, die vier Bilder `frosch.png`, `lok.png`, `muenze.png` und `baum.png` mit dem Dateimanager in deinen Projektordner, dorthin, wo deine `.java`-Dateien liegen. Hol dir `Ladezeit` mit Bearbeiten, „Klasse aus Datei hinzufügen“. Laufen bei dir `Paintable`, `PaintableOval` oder `PaintablePanel` noch nicht, nimm die Klassen aus dem Ordner `paintable-fertig`.
2. Bearbeite auf dem Blatt **Aufgabe 1 a bis d**.
3. Schau dir die Präsentation **„Bilder und Listen“** an, am besten mit Kopfhörern: in der Schmiede auf der ersten Karte der Lektion „Bilder und Listen“ oder unter `learn.schiller-offenburg.de/praesentationen/lk-bilder-und-listen.html`. Halte nach Folie 4 an.
4. Bearbeite **Aufgabe 2 a, c und d**. 2b kannst du auslassen.
5. Schau die Präsentation weiter bis Folie 9.
6. **Das Rennen allein:** Schreib die Startliste mit Index auf einen Zettel, geh den Code Zeile für Zeile durch und schreib nach jeder Zeile die neue Liste darunter. Notiere die Ausgabe. Die Runden stehen in der Tabelle unten. Vergleiche erst danach mit dem Erwartungshorizont.
7. Schau Folie 10 und 11 der Präsentation, beantworte die Frage unter Aufgabe 3 und füll die Merke-Zeile „Entfernen in der Zählschleife“ aus.
8. In der Schmiede, Fach Informatik, Einheit „E2 Das Spiel, Teil 3“: Lektion 2 „Bilder und Listen“. Danach, wenn du magst, Lektion 3 „Bilder und Listen: Training“.
9. Lies erst danach den Erwartungshorizont.
:::

::: zusammen
**Die sechs Runden.** `figuren` ist eine `List<String>`.

| Runde | Startliste (Index 0 zuerst) | Code |
|----------|------------------------------|--------------------------------------------------|
| 1 | leer | `figuren.add("Frosch");` `figuren.add("Lok");` `figuren.add("Fliege");` `figuren.add("Lok");` `System.out.println(figuren.get(1));` |
| 2 | Frosch, Lok, Fliege, Lok, Stern | `figuren.remove(1);` `figuren.remove(2);` `System.out.println(figuren.get(2));` |
| 3 | Baum, Haus, Sonne, Wolke | `figuren.add(figuren.get(0));` `figuren.remove(0);` `figuren.add(figuren.get(0));` `figuren.remove(0);` `System.out.println(figuren.get(0));` |
| 4 | Frosch, Lok, Lok, Fliege, Stern | `while (figuren.size() > 2) { figuren.remove(1); }` `System.out.println(figuren.size());` |
| 5 | Lok, Lok, Frosch, Lok, Fliege | `for (int i = 0; i < figuren.size(); i++) { if (figuren.get(i).equals("Lok")) { figuren.remove(i); } }` `System.out.println(figuren.size());` |
| 6 | Sonne, Wolke, Stern, Frosch | `String text = "";` `for (String f : figuren) { text = f + " " + text; }` `System.out.println(text);` |
:::

## Erwartungshorizont

Alle Ausgaben und Meldungen stammen aus Läufen mit `javac` und `java` 25. Die Bilder wurden ohne Bildschirm in eine Datei gezeichnet und Pixel für Pixel geprüft. BlueJ kann Meldungen anders formulieren.

::: zusammen
### Bevor es losging: die Fragen vom Donnerstag

Frage unter dem Gerüst: In `teile[i].paintTo(g)` läuft das `paintTo` der Klasse des Objekts, für ein Rechteck das aus `PaintableRectangle`, für ein Oval das aus `PaintableOval`. Was später gezeichnet wird, liegt oben.

Merke-Zeile „Zeichenreihenfolge“: Die Figuren werden in der Reihenfolge des Arrays gezeichnet; was später kommt, überdeckt, was schon da ist.

Die vier Lückensätze: `paintComponent` ruft **Swing** auf. Eine Schnittstelle legt fest, **welche Methoden ein Objekt hat, ohne Rumpf**. In `teile[i].paintTo(g)` läuft das `paintTo` **der Klasse des Objekts**. Was später gezeichnet wird, **liegt oben**.
:::

::: zusammen
### Aufgabe 1: Ein Bild als Figur

a) Ausgabe (fünf Läufe gleich):

```
Adresse: file:/…/lok.png
Hoehe mit dem Toolkit:   -1
Hoehe mit dem ImageIcon: 40
```

Das Toolkit lädt das Bild im Hintergrund, und das Programm läuft sofort weiter. Beim Fragen ist die Höhe noch unbekannt, dafür steht -1. Ein `ImageIcon` wartet, bis das Bild ganz geladen ist, deshalb stimmt die Höhe.
:::

::: zusammen
b)

```java
@Override
public void paintTo(Graphics g) {
    icon.paintIcon(null, g, (int) pos.x, (int) pos.y);
}
```

Breite und Höhe stehen erst fest, wenn das Bild geladen ist. Deshalb setzt der Konstruktor über `super(new Vertex(x, y))` nur die Ecke und übernimmt danach Breite und Höhe vom Bild. Meldet der Compiler bei `super(new Vertex(x, y))` „Inkompatible Typen: Vertex kann nicht in double konvertiert werden“, fehlt in `GeometricObject` der Konstruktor mit nur einem `Vertex`. Dann nimmst du die Klassen aus `paintable-fertig`.

c) `new GeometricImage("lok.png", 0, 0).width` ergibt `80.0`, `.area()` ergibt `3200.0`. `area` ist von `GeometricObject` geerbt: Das Bild ist eine Figur und rechnet Breite mal Höhe. Beim Frosch: 40 · 40 = 1600.

d) Es kommt eine `NullPointerException` („Cannot invoke "java.net.URL.toExternalForm()" because "location" is null“). `getResource` findet keine Datei mit diesem Namen und liefert `null`. Der Konstruktor von `ImageIcon` will mit dieser Adresse arbeiten und scheitert.
:::

::: zusammen
### Aufgabe 2: Viele Figuren in einer Liste

a) Die for-each-Schleife holt nacheinander jedes Element aus `pas`, legt es in die Variable `pa` und ruft `pa.paintTo(g)` auf. Jedes Element kommt genau einmal dran, in der Reihenfolge der Liste. Welches `paintTo` läuft, entscheidet die Klasse des Objekts: für den Frosch das aus `GeometricImage`.

c) Die Szene als Liste, zum Beispiel:

```java
List<Paintable> teile = new ArrayList<Paintable>();

public Szene() {
    teile.add(new PaintableRectangle(400, 300, 0, 0, new Color(150, 200, 255)));
    teile.add(new PaintableOval(70, 70, 300, 25, Color.ORANGE));
    // … weitere Figuren
    teile.add(new GeometricImage("frosch.png", 170, 240));
}

@Override
public void paintTo(Graphics g) {
    for (Paintable teil : teile) {
        teil.paintTo(g);
    }
}
```

Dazu `import java.util.ArrayList;` und `import java.util.List;`. Mit dem Array hättest du ein neues, längeres Array anlegen und alle Teile umkopieren müssen, denn ein Array behält seine Länge.

d) Wer später eine andere Liste nehmen will, etwa eine `LinkedList`, ändert nur die eine Zeile mit `new`. Der übrige Code kennt nur die Schnittstelle `List`. Das ist dieselbe Idee wie beim `PaintablePanel`, das nur `Paintable` kennt.
:::

::: zusammen
### Präsentation

Abstimmung Folie 4: B, eine `NullPointerException`. Folie 7: C, ein Fehler beim Laufen (`IndexOutOfBoundsException: Index 3 out of bounds for length 3`). Selbsttest Folie 10: 1 B (`null`, ein Unterordner gehört zum Namen: `"bilder/muenze.png"`), 2 A (das `ImageIcon` wartet), 3 B (Fehler beim Übersetzen: „Symbol nicht gefunden, Symbol: Methode area()“), 4 B (Eule).
:::

::: zusammen
### Das Listen-Rennen

| Runde | Zwischenstände | Liste am Ende | Ausgabe |
|----------|-------------------------------------|-----------------------|------------|
| 1 | Frosch; Frosch, Lok; Frosch, Lok, Fliege | Frosch, Lok, Fliege, Lok | Lok |
| 2 | nach `remove(1)`: Frosch, Fliege, Lok, Stern | Frosch, Fliege, Stern | Stern |
| 3 | Baum, Haus, Sonne, Wolke, Baum; Haus, Sonne, Wolke, Baum; Haus, Sonne, Wolke, Baum, Haus | Sonne, Wolke, Baum, Haus | Sonne |
| 4 | Frosch, Lok, Fliege, Stern; Frosch, Fliege, Stern | Frosch, Stern | 2 |
| 5 | i = 0: Lok, Frosch, Lok, Fliege; i = 1: Frosch bleibt; i = 2: Lok, Frosch, Fliege; i = 3: Ende | Lok, Frosch, Fliege | 3 |
| 6 | `text` wächst von vorn: „Sonne“, „Wolke Sonne“, … | unverändert | Frosch Stern Wolke Sonne |

Frage nach dem Rennen: Nach `remove(0)` rückt die zweite Lok auf Index 0. Die Schleife zählt aber weiter auf `i = 1` und schaut sich Index 0 nie wieder an. Die Lok, die nachrückt, wird übersprungen.

Merke-Zeile „Entfernen in der Zählschleife“: Nach `remove(i)` rückt das nächste Element auf den Index `i`. Wer dann `i` erhöht, überspringt es.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Wo sucht `getResource` eine Bilddatei? | Dort, wo die Klassendateien liegen, in BlueJ im Projektordner. Fehlt sie, kommt `null` zurück. |
| **2.** Warum meldet das `ImageIcon` die richtige Höhe? | Es wartet, bis das Bild ganz geladen ist. |
| **3.** Wo steht in `List<Paintable> teile = new ArrayList<Paintable>();` die Klasse, wo die Schnittstelle? | Links die Schnittstelle `List` als Typ der Variablen, rechts nach `new` die Klasse `ArrayList`. |
| **4.** Was passiert mit den Elementen hinter Index 2 nach `remove(2)`? | Sie rücken alle um eins nach vorn. |
:::

::: zusammen
## Anschluss

- **Mi 02.12.:** Die Figuren lernen laufen: bewegliche Objekte, Bewegungsvektor und Berührung (Buch 5.1).
- **Do 03.12.:** Der LK entfiel. Die Präsentation zu abstrakten Klassen und Schnittstellen klickst du selbst durch.
- **Di 08.12.:** Knöpfe und Timer (Buch 5.2 bis 5.4). Die Bilder brauchst du dafür wieder, lass sie im Projektordner.
:::
