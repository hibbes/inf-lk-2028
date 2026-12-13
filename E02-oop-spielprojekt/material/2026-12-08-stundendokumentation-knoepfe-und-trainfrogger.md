<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Dienstag, 08.12.2026, Doppelstunde (1./2. Std., 7:40 bis 8:25 und 8:30 bis 9:15) im Rechnerraum 0.209 | Knöpfe und Listener, das Spiel „TrainFrogger“ | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitte 5.2 und 5.3 (Knöpfe und Ereignisse). **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (16) Vererbung, (22) Dokumentationen zu Bibliotheken nutzen; 3.3.6 (2) Entwicklung mit Bibliotheken. Wir haben mit dem Blatt **„Die Figuren lernen laufen: bewegliche Objekte und Knöpfe“** vom 02.12. gearbeitet (Aufgabe 3 und der Anfang von Aufgabe 4). Es liegt als PDF im Gruppenordner KW49.

## Ziel der Stunde

Ein Knopf allein tut nichts. Was bei einem Klick geschehen soll, steht in einem **Listener**: einem Objekt, das die Schnittstelle `ActionListener` erfüllt und damit die Methode `actionPerformed` hat. Mit `addActionListener` meldest du es beim Knopf an. Aufrufen tust du `actionPerformed` nie selbst: Das macht Swing bei jedem Klick, so wie Swing `paintComponent` aufruft, wenn gezeichnet werden muss. Für einen einzigen Listener lohnt keine eigene Klasse mit Namen; eine **anonyme Klasse** legt die Klasse fest und erzeugt im selben Ausdruck ein Objekt davon. Danach haben wir die Teile aus E2 zum fertigen Spiel „TrainFrogger“ zusammengesetzt. Damit ist das Spielprojekt abgeschlossen.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Knöpfe und Listener | Blatt vom 02.12., Aufgabe 3: `SimpleButton` ohne Listener, die Klasse `CountButtonListener` mit `actionPerformed`, `Counter` meldet den Listener an, die Frage, wer `actionPerformed` aufruft. |
| Anonyme Klasse | Aufgabe 4a: `Counter2` mit einem Listener als anonymer Klasse, die neue Datei `Counter2$1.class`. |
| Spielprojekt | Die Spielteile aus E2 mit KI-Unterstützung zum Spiel „TrainFrogger“ zusammengeführt und fertig gebaut. |

Der Timer (Buch 5.4) lief nicht und entfällt. Damit ist E2 abgeschlossen; am Mi 16.12. beginnt E3 „Daten und Codierung“.

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Fehlen dir `SimpleButton`, `MovableImage` oder die Bilder, nimm sie aus dem Gruppenordner KW50, Ordner `bewegung-fertig`.
2. Bearbeite auf dem Blatt vom 02.12. **Aufgabe 3 a bis d**. In 3d schreibst du die Antwort zuerst selbst auf.
3. Bearbeite **Aufgabe 4a**: Tipp `Counter2` ab, übersetze und schau im Dateimanager nach, welche `.class`-Datei neu dazugekommen ist.
4. Die Präsentation „Wer ruft wen? Fenster, Panels und Figuren“ lief nicht in der Stunde. Sie zeigt die Kette vom Klick bis zum neuen Bild. Du schaust sie dir selbst in der Schmiede an (Startkarte der Lektion „Bewegung und Knöpfe“ in „E2 Das Spiel, Teil 3“) oder direkt unter `learn.schiller-offenburg.de/praesentationen/lk-wer-ruft-wen.html`.
5. Hol dir das fertige Spiel: Die BlueJ-Fassung und die VS-Code-Fassung liegen im Messenger-Raum des Kurses, die Quelltexte im Kurs-Repo unter `E02-oop-spielprojekt/code/trainfrogger/`. Im Browser spielst du es unter `www.schiller-offenburg.de/spiele/trainfrogger/`. Starte es in BlueJ mit Rechtsklick auf `TrainFrogger`, dann `main`.
6. Lies erst danach den Erwartungshorizont.
:::

## Erwartungshorizont

Alle Angaben stammen aus Läufen mit `javac` und `java` 25. BlueJ kann Meldungen anders formulieren.

::: zusammen
### Aufgabe 3: Ein Knopf zählt

a) Nichts. Der Knopf reagiert optisch, aber kein Code hört auf den Klick.

c)

```java
public class Counter extends SimpleButton {

    public Counter() {
        b.addActionListener(new CountButtonListener(l));
    }

    public static void main(String[] args) {
        ShowInFrame.show(new Counter());
    }
}
```

Nach drei Klicks zeigt das Label **3**. Den Knopf `b` und das Label `l` erbt `Counter` von `SimpleButton`.

d) Swing ruft `actionPerformed` auf, bei jedem Klick einmal. `addActionListener` merkt sich nur das Objekt. Genauso arbeitet `paintComponent` vom 26.11.: Ich schreibe die Methode, Swing bestimmt, wann sie läuft.
:::

::: zusammen
### Aufgabe 4a: Anonyme Klasse

Neu im Projektordner ist **`Counter2$1.class`**. Die anonyme Klasse bekommt vom Compiler einen Namen: äußere Klasse, Dollarzeichen, Nummer. Sie ist eine eigene Klasse, nur ohne Namen im Quelltext. Weil sie im Konstruktor von `Counter2` steht, darf sie das Label `l` benutzen, das `Counter2` von `SimpleButton` erbt.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Welche Methode verlangt die Schnittstelle `ActionListener`? | Genau eine: `actionPerformed(ActionEvent e)`. |
| **2.** Was tut `b.addActionListener(x)`? | Der Knopf `b` merkt sich das Objekt `x`. Bei jedem Klick ruft Swing dann `x.actionPerformed(...)` auf. |
| **3.** Du klickst fünfmal auf den Knopf von `Counter`. Wie oft hast du `actionPerformed` selbst aufgerufen? | Keinmal. Swing hat es fünfmal aufgerufen. |
| **4.** Woran erkennst du im Projektordner, dass eine Klasse eine anonyme Klasse enthält? | An einer Datei mit Dollarzeichen und Nummer, etwa `Counter2$1.class`. |
:::

::: zusammen
## Anschluss

- **Do 10.12.:** Wiederholung für die Klausur 2.
- **Di 15.12.:** Klausur 2, E2 bis zu den Listen. Knöpfe und Listener kommen darin nicht vor.
- **Mi 16.12.:** Start von E3 „Daten und Codierung“: Zahlen im Rechner.
:::
