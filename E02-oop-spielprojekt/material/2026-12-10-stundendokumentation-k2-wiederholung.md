<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Donnerstag, 10.12.2026, Doppelstunde (8./9. Std., 14:00 bis 14:45 und 14:50 bis 15:35) im Rechnerraum 0.209 | Wiederholung für die Klausur 2 | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Wiederholung bis zu den Listen für die Klausur 2 am Di 15.12. **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (15) Durchlaufen aller Elemente einer Sammlung, (16) Vererbung, (17) Polymorphie, (18) abstrakte Klassen, (20) UML-Klassendiagramme. Prozessbezogen: Begründen und Bewerten (Fehler mit Testfall belegen). Wir haben mit der **Wiederholliste zur Klausur 2** und der Schmiede-Einheit **„K2 Vorbereitung“** gearbeitet.

## Ziel der Stunde

Du kennst Ablauf, Operatoren und Antwortfelder der Klausur 2. Mit der Wiederholliste hast du eingeschätzt, was du sicher kannst, und an deinen zwei schwächsten Themen gearbeitet; ein Thema in der Arbeitszeit waren die abstrakten Klassen. In der Fragerunde haben wir vier Fertigkeiten geübt, die in jeder Aufgabe zählen: `main` schreiben, einen Fehler mit einem Testfall belegen, den Zweck einer Methode beschreiben, Attribut und lokale Variable unterscheiden.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Das Format | 90 Minuten von Hand, Antworten aufs Aufgabenblatt, Zusatzblätter. Die Operatoren mit Beispielen aus E2. Vorgehen in der Klausur. |
| Wo stehst du? | Wiederholliste abgehakt, zwei Themen eingekreist, Handzeichen je Thema. |
| Arbeitszeit 1 | Schmiede, Einheit „K2 Vorbereitung“: Lektion zum ersten eingekreisten Thema, Probieraufgaben der Liste auf Papier. |
| Fragerunde | Vier Fertigkeiten aus Klausur 1, je eine Aufgabe zu zweit auf Papier, dann gemeinsam. |
| Arbeitszeit 2 | Zweites Thema, sonst die Lektion „Gemischte Klausuraufgaben“. |
| Offene Fragen | Fragen aus der Arbeitszeit. |
| Probeklausur | Am Ende habe ich die Probeklausur mit Musterlösung zum Selbstüben ausgeteilt. |

::: zusammen
## Wenn du gefehlt hast

1. Hol dir die **Wiederholliste zur Klausur 2**: im Gruppenordner KW50 oder im Kurs-Repo unter `E02-oop-spielprojekt/material/2026-12-10-klausur-2-wiederholliste.md`. Hake ab, was du sicher kannst, und kreise zwei Themen ein.
2. Arbeite in der Schmiede, Fach Informatik, Einheit „K2 Vorbereitung“, die Lektionen zu deinen zwei Themen durch. Jede Lektion beginnt mit einer Präsentation, am besten mit Kopfhörern.
3. Bearbeite die vier Aufgaben der Fragerunde unten auf Papier, bevor du den Erwartungshorizont liest.
4. Schreib die **Probeklausur** unter Zeitdruck: im Kurs-Repo `E02-oop-spielprojekt/material/2026-12-10-probeklausur-k2.pdf`. Vergleiche danach mit der Musterlösung `2026-12-10-probeklausur-k2-musterloesung.pdf` im selben Ordner.
:::

::: zusammen
**Die vier Aufgaben der Fragerunde**

**F1 `main` schreiben.** `main` soll zeigen, dass `length()` für den Punkt (3, 4) den Wert 5.0 liefert. Finde zwei Fehler.

```java
public static void main(String[] args) {
    Vertex v = Vertex(3, 4);
    v.length();
}
```

**F2 Fehler mit Testfall belegen.** In `Vertex` liefert `skalarMult(s)` einen neuen Vertex, `skalarMultMod(s)` ändert den Vertex selbst. Belege den Fehler mit einem Testfall (Eingabe, erwartet, tatsächlich), dann nenne die Ursache.

```java
@Override
public void turn() {
    deltaPos.skalarMult(-1);
}
```
:::

::: zusammen
**F3 Den Zweck beschreiben.** Was leistet die Methode, unter welcher Bedingung, was liefert sie?

```java
public static boolean imFenster(GameObject g) {
    return g.getPos().x >= 0
        && g.getPos().x + g.getWidth() <= 400;
}
```

**F4 Attribut oder lokale Variable.** `f = new MovableImage("frosch.png", 0, 0, 3, 2);`, dann zweimal `f.move();`. Bestimme `f.getPos()` und erläutere.

```java
public class MovableImage extends GeometricImage implements GameObject {
    Vertex deltaPos = new Vertex(0, 0);

    public MovableImage(String name, double x, double y, double dX, double dY) {
        super(name, x, y);
        Vertex deltaPos = new Vertex(dX, dY);
    }
    ...
```
:::

## Erwartungshorizont

Alle Beispiele sind mit `javac` und `java` 25 und den Klassen aus dem Kursprojekt geprüft.

::: zusammen
**F1 `main` schreiben.** Fehler 1: `new` fehlt; der Compiler meldet „Symbol nicht gefunden, Symbol: Methode Vertex(int,int)“. Fehler 2: Der Rückgabewert von `length()` wird weder ausgegeben noch gespeichert, niemand sieht die 5.0. Richtig:

```java
Vertex v = new Vertex(3, 4);
System.out.println(v.length());
```

Ausgabe: `5.0`.
:::

::: zusammen
**F2 Fehler mit Testfall belegen.**

| Eingabe (Aufrufe) | erwartet | tatsächlich |
|------------------------------------------|----------------|----------------|
| `MovableImage f = new MovableImage("frosch.png", 0, 0, 3, 2);` `f.turn();` `System.out.println(f.getDeltaPos());` | `(-3.0,-2.0)` | `(3.0,2.0)` |

Ursache: `skalarMult` liefert einen neuen Vertex, und das Ergebnis geht verloren; `deltaPos` bleibt gleich. Korrektur: `deltaPos.skalarMultMod(-1);`. Auch gut als Testfall: `turn()`, dann `move()`, dann `f.getPos()`; erwartet `(-3.0,-2.0)`, tatsächlich `(3.0,2.0)`.
:::

::: zusammen
**F3 Den Zweck beschreiben.** `imFenster` liefert `true`, wenn die Figur waagrecht ganz im 400 Pixel breiten Bereich liegt: Der linke Rand liegt bei 0 oder weiter rechts, der rechte Rand (`x + width`) bei 400 oder weiter links. Sonst liefert sie `false`. Die Höhe prüft sie nicht. Geprüft mit dem Frosch (40 breit): bei x = 0 und x = 360 `true`, bei x = 361 und x = −1 `false`. Eine Antwort, die den Code Wort für Wort vorliest („gibt zurück, ob getPos().x größer gleich 0 ist und …“), beschreibt den Zweck noch nicht.

**F4 Attribut oder lokale Variable.** `f.getPos()` ist nach zweimal `move()` **(0.0,0.0)**. Im Konstruktor legt `Vertex deltaPos = …` eine neue lokale Variable an, die das Attribut verdeckt. Sie verschwindet am Ende des Konstruktors, das Attribut bleibt (0, 0), und `move` addiert zweimal (0, 0). Korrektur: `deltaPos = new Vertex(dX, dY);` ohne Typ davor.
:::

::: zusammen
## Anschluss

- **Di 15.12., 1./2. Stunde:** Klausur 2, E2 bis zu den Listen, von Hand. Rückgabe am Di 12.01.
- **Mi 16.12.:** Start von E3 „Daten und Codierung“: Zahlen im Rechner.
:::
