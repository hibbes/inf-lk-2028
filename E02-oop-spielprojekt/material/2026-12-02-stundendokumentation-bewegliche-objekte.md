<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Mittwoch, 02.12.2026, Doppelstunde (1./2. Std., 7:40 bis 8:25 und 8:30 bis 9:15) im Rechnerraum 0.209 | Die Figuren lernen laufen: bewegliche Objekte und Berührung | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 5.1 „Bewegliche Objekte“. **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (8) Methodensignatur (Überladen), (16) Vererbung, (17) Polymorphie. Wir haben mit dem Blatt **„Die Figuren lernen laufen: bewegliche Objekte und Knöpfe“** gearbeitet, Aufgabe 1 und 2. Es liegt als PDF im Gruppenordner KW49.

## Ziel der Stunde

Bisher standen Frosch und Lok still. Jetzt hat jede Figur einen **Bewegungsvektor** `deltaPos`: So weit geht ein Schritt in x- und in y-Richtung. `move()` addiert ihn zur Position, `turn()` kehrt ihn um. Die Schnittstelle `GameObject` **erweitert** zwei Schnittstellen, `Movable` und `Paintable`; wer sie implementiert, liefert alle Methoden aus allen dreien. Für die Frage, ob sich zwei Figuren berühren, hast du einen Trick gelernt: Prüf das Gegenteil. Zwei Rechtecke berühren sich, wenn keines ganz links, rechts, über oder unter dem anderen liegt.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Einstieg | Folie 3: Ein Schritt ist ein Vektor. Wo steht der Frosch nach drei Schritten? |
| Bewegen | Aufgabe 1 a bis e: `Movable`, `GameObject`, `MovableImage` mit `move` und `turn`, Vorhersage und Code Pad, überladen oder überschreiben. |
| Präsentation Teil 1 | „Bewegung und Knöpfe“, Folien 1 bis 5 „Bewegen“: ein Rätsel mit Spielfenster und Objektkarte, `pos` und `deltaPos`, Abstimmung zu `turn()`, `MovableImage` und `MovableOval`, Überladen. |
| Berühren | Aufgabe 2 a bis d: Gegenbeispiel zeichnen, die vier Fälle, `isLeftOf`, `isAbove`, `touches`, drei Proben. |
| Besprechung | Folie 6: die vier Fälle, das Kreuz, der Trick mit dem Gegenteil. |

Aufgabe 3 und 4 (Knöpfe), die Teile 2 und 3 der Präsentation und die Schmiede-Phase holen wir am Di 08.12. nach.

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Es braucht `GeometricImage`, `PaintablesPanel` und die Bilder vom 01.12. Fehlt etwas, nimm die Klassen und Bilder aus dem Gruppenordner KW49, Ordner `bilder-listen-fertig`.
2. Rechne zuerst die Frage vom Einstieg: Der Frosch steht bei (0, 0), sein Bewegungsvektor ist (3, 2). Wo steht er nach drei Schritten?
3. Bearbeite auf dem Blatt **Aufgabe 1 a bis e**. `MovableImage` holst du aus dem Ordner `bewegung-bausteine` (Bearbeiten, „Klasse aus Datei hinzufügen“). In 1c übersetzt du zuerst und notierst die Meldung, dann ergänzt du `move` und `turn`. In 1d sagst du zuerst voraus, dann prüfst du im Code Pad.
4. Schau dir die Präsentation **„Bewegung und Knöpfe“** bis Folie 5 an, am besten mit Kopfhörern: in der Schmiede auf der ersten Karte der Lektion „Bewegung und Knöpfe“ oder unter `learn.schiller-offenburg.de/praesentationen/lk-bewegung-und-knoepfe.html`. Das Rätsel auf Folie 1 bleibt bis Dienstag offen.
5. Bearbeite **Aufgabe 2 a bis d**. Zeichne das Gegenbeispiel in 2a auf Papier, bevor du weiterliest.
6. Lies erst danach den Erwartungshorizont.
:::

## Erwartungshorizont

Alle Ausgaben und Meldungen stammen aus Läufen mit `javac` und `java` 25. BlueJ kann Meldungen anders formulieren.

::: zusammen
### Einstieg

Nach drei Schritten steht der Frosch bei (9, 6): dreimal (3, 2) zu (0, 0) addiert.
:::

::: zusammen
### Aufgabe 1: Bewegliche Objekte

b) Zwei Schnittstellen, `Movable` und `Paintable`. Eine Klasse, die `GameObject` implementiert, liefert `move`, `turn`, `paintTo` und die Methoden aus `GameObject`. Eine Schnittstelle darf mehrere Schnittstellen erweitern, eine Klasse erbt von genau einer Klasse.

c) Meldung: „MovableImage ist nicht abstrakt und setzt die abstrakte Methode turn() in Movable nicht außer Kraft“. Nach dem Ergänzen von `turn` kommt dieselbe Meldung für `move`. Es ist die Meldung vom 26.11. bei `PaintableOval` ohne `paintTo`.

```java
@Override
public void move() {
    pos.addMod(deltaPos);
}

@Override
public void turn() {
    deltaPos.skalarMultMod(-1);
}
```

`getWidth`, `getHeight` und `getPos` erbt `MovableImage` über `GeometricImage` von `GeometricObject`. Eine geerbte öffentliche Methode erfüllt die Schnittstelle genauso wie eine selbst geschriebene.
:::

::: zusammen
d)

| | nach zwei `move` | nach `turn` und `move` |
|--------------|--------------------------|--------------------------|
| Code Pad | `(6.0,4.0)` | `(3.0,2.0)`, `deltaPos` ist jetzt `(-3.0,-2.0)` |

e) `move()` überlädt `move(Vertex v)`: gleicher Name, andere Parameterliste. Überschreiben hieße gleiche Signatur. Beide Methoden stehen nebeneinander, der Aufruf entscheidet. `h.move(new Vertex(10, 10))` setzt die Position auf (10, 10), `deltaPos` bleibt gleich.

Präsentation, Abstimmung auf Folie 3: B. `turn()` kehrt (3, 2) zu (−3, −2) um, die Figur läuft also genau zurück.
:::

::: zusammen
### Aufgabe 2: Berühren sich zwei Figuren?

a) Gegenbeispiel: zwei Rechtecke in Kreuzform, ein breites und ein hohes, die sich in der Mitte überdecken. Keine Ecke liegt im anderen Rechteck, und sie berühren sich doch.

b) 1. `this` liegt ganz links von `that`. 2. `this` liegt ganz rechts von `that`, also `that` links von `this`. 3. `this` liegt ganz über `that`. 4. `this` liegt ganz unter `that`, also `that` über `this`.
:::

::: zusammen
c)

```java
@Override
public boolean isLeftOf(GameObject that) {
    return this.getPos().x + this.getWidth() < that.getPos().x;
}

@Override
public boolean isAbove(GameObject that) {
    return this.getPos().y + this.getHeight() < that.getPos().y;
}

@Override
public boolean touches(GameObject that) {
    if (this.isLeftOf(that)) {
        return false;
    }
    if (that.isLeftOf(this)) {
        return false;
    }
    if (this.isAbove(that)) {
        return false;
    }
    if (that.isAbove(this)) {
        return false;
    }
    return true;
}
```

Für „rechts von“ und „unter“ brauchst du keine eigene Methode: Du tauschst die Rollen (`that.isLeftOf(this)`).
:::

::: zusammen
d)

| Figuren | `touches` |
|------------------------------|-----------------------------------------------|
| Frosch (0, 0), Lok (50, 0) | `false`, denn `isLeftOf` ist `true`: 0 + 40 < 50 |
| Frosch (0, 0), Lok (40, 0) | `true`: 0 + 40 < 40 ist falsch, Rand an Rand zählt als Berührung |
| Lok (0, 20), Baum (20, 0) | `true`: das Kreuz aus a, keiner der vier Fälle trifft zu |
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Ein Frosch steht bei (10, 0) mit `deltaPos` (−2, 1). Wo steht er nach `move()`, `move()`, `turn()`, `move()`? | Bei (8.0, 1.0): zweimal (−2, 1) ergibt (6, 2), dann umgekehrt (2, −1). |
| **2.** Welche Methoden muss eine Klasse liefern, die `GameObject` implementiert? | Alle aus `GameObject`, `Movable` und `Paintable`. Geerbte öffentliche Methoden zählen mit. |
| **3.** Was ist der Unterschied zwischen Überladen und Überschreiben? | Überladen: gleicher Name, andere Parameter, beide Methoden bleiben. Überschreiben: gleiche Signatur in der Unterklasse, ihre Fassung ersetzt die alte. |
| **4.** Warum prüft `touches` vier Fälle, in denen sich die Rechtecke nicht berühren? | Das Gegenteil ist einfacher: Trifft keiner der vier Fälle zu, berühren sie sich. Eine Ecke im anderen Rechteck zu suchen, übersieht das Kreuz. |
:::

::: zusammen
## Anschluss

- **Do 03.12.:** Der LK entfiel. Die Präsentation zu abstrakten Klassen und Schnittstellen klickst du selbst durch.
- **Di 08.12.:** Knöpfe nachholen (Aufgabe 3 und 4 dieses Blatts), dann drückt der Timer den Knopf (Buch 5.2 bis 5.4). Bring das Blatt vom 02.12. mit.
- **Do 10.12.:** Wiederholung für die Klausur 2 am Di 15.12.
:::
