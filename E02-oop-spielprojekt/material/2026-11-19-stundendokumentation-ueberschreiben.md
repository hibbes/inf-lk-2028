<style>
li { break-inside: avoid; page-break-inside: avoid; }
html { font-size: 10pt; }
table { width: calc(100% - 1px); table-layout: fixed; }
pre { page-break-inside: avoid; }
h2, h3 { page-break-after: avoid; }
.zusammen { break-inside: avoid; page-break-inside: avoid; }
</style>

# Stundendokumentation Informatik LK J1

**Donnerstag, 19.11.2026, Doppelstunde (8./9. Std., 14:00 bis 14:45 und 14:50 bis 15:35) im Rechnerraum 0.209 | Unterklassen: Methoden überschreiben | mit Erwartungshorizont**

**Einheit:** E2 „Objektorientierung und Spielprojekt“, Buch „Java will nur spielen“, Abschnitt 3.2.4. **Bezug Bildungsplan:** 3.3.2.1 (5) eigene Klassen implementieren, (16) Vererbung in Modellierungen und Implementierungen anwenden; 3.3.6 (3) testgestützte Entwicklung. Wir haben mit dem Blatt **„Unterklassen: Aus der Figur wird ein Oval“**, Aufgabe 3, gearbeitet. Es liegt als PDF im Gruppenordner KW47.

## Ziel der Stunde

Ein Oval erbt alles von `GeometricObject`, rechnet seine Fläche aber anders. Ihr habt in `SimpleOval` die Methoden `area` und `toString` **überschrieben**: gleiche Signatur, neuer Rumpf. Mit `@Override` prüft der Compiler, dass wirklich eine geerbte Methode ersetzt wird. Mit `super.toString()` ruft die neue Fassung die Fassung der Oberklasse auf.

## Was wir gemacht haben

| Phase | Was |
|----------------|--------------------------------------------------------|
| Überschreiben | Aufgabe 3 auf dem Blatt „Unterklassen“: `area` mit `@Override`, ein Tippfehler im Methodennamen mit und ohne `@Override`, `toString` mit `super.toString()`. |
| Test | Geprüft habt ihr mit dem Test `TestGeometricObject` aus Aufgabe 5 vom 10.11. |
| Gespräch | Danach haben wir lange über aktuelle Entwicklungen der KI gesprochen. |

Aufgabe 3d (`equals` überschreiben), die Polymorphie-Wette (Aufgabe 4), das Klassendiagramm (Aufgabe 5) und die Schmiede-Phase holen wir am Di 24.11. nach.

::: zusammen
## Wenn du gefehlt hast

1. Öffne dein Projekt `spiel`. Dein `SimpleOval` braucht die Konstruktoren aus Aufgabe 2b und 2c. Fehlen sie, nimm ab Di 24.11. die Klassen aus dem Ordner `oval-fertig` im Gruppenordner KW48 (in BlueJ: Bearbeiten, „Klasse aus Datei hinzufügen“).
2. Bearbeite **Aufgabe 3 a bis d** auf dem Blatt „Unterklassen“. Bei 3b vertippst du dich mit Absicht: Notiere beide Ergebnisse, mit und ohne `@Override`, und stell danach den richtigen Code wieder her.
3. Prüf deine Klassen mit `TestGeometricObject` und im Code Pad mit den Ausdrücken auf dem Blatt.
4. Lies erst danach den Erwartungshorizont. Aufgabe 4 und 5 machen wir am Di 24.11. gemeinsam, die Wette läuft ohne Rechner.
:::

::: zusammen
## Erwartungshorizont

Alle Ausgaben stammen aus Läufen mit `javac` und `java` 25.

### Aufgabe 3a: area überschreiben

```java
@Override
public double area() {
    return Math.PI * width * height / 4;
}
```

`new SimpleOval(20, 10, 5, 5).area()` ergibt `157.07963267948966`, das ist 50 · π. Das Rechteck um das Oval hätte die Fläche 200.
:::

::: zusammen
### Aufgabe 3b: Wozu @Override?

Mit `@Override` über der vertippten Methode `aera` meldet der Compiler: „Methode überschreibt oder implementiert keine Methode aus einem Supertyp“. Ohne `@Override` übersetzt alles, `aera` ist dann eine neue, zusätzliche Methode, und `area()` liefert wieder `200.0` aus `GeometricObject`. **`@Override` lässt den Compiler prüfen, dass wirklich eine geerbte Methode ersetzt wird.** Ein Tippfehler fällt so sofort auf.
:::

::: zusammen
### Aufgabe 3c: toString mit super

```java
@Override
public String toString() {
    return "SimpleOval(" + super.toString() + ")";
}
```

Ergebnis: `SimpleOval(width=20.0,height=10.0,pos=(5.0,5.0))`. Fehlt das `super.`, ruft `toString` sich selbst auf, immer wieder, bis der Aufrufstapel voll ist: `StackOverflowError`.
:::

::: zusammen
### Der Test

`TestGeometricObject` erzeugt nur Objekte der Klasse `GeometricObject`. Läuft er nach dem Überschreiben unverändert, gibt er dasselbe aus wie vorher, zum Beispiel `200.0` für `o1.area()`: Was `SimpleOval` überschreibt, ändert an `GeometricObject` nichts.
:::

::: zusammen
## Zum Selbstprüfen

Erst selbst antworten, dann die erwartete Antwort lesen.

| Frage | Erwartete Antwort |
|------------------------------------------|----------------------------------------------------------|
| **1.** Was heißt Überschreiben? | Eine Unterklasse schreibt eine geerbte Methode mit gleicher Signatur und neuem Rumpf. |
| **2.** Wozu ist `@Override` gut? | Der Compiler prüft, dass die Methode wirklich eine geerbte ersetzt. Tippfehler fallen sofort auf. |
| **3.** Was ruft `super.toString()` auf? | Die Fassung von `toString` aus der Oberklasse `GeometricObject`. |
| **4.** Warum führt `return "SimpleOval(" + toString() + ")";` zu einem `StackOverflowError`? | Die Methode ruft sich selbst auf, ohne Ende, bis der Aufrufstapel voll ist. |
:::

## Material

- `2026-11-17-unterklassen.pdf` (Blatt „Unterklassen“, Aufgabe 1 bis 5 und Zusatz), Gruppenordner KW47

::: zusammen
## Anschluss

- **Di 24.11.:** Die Polymorphie-Wette (Aufgabe 4): Welche Fassung einer Methode läuft, wenn die Variable den Typ der Oberklasse hat? Danach das Klassendiagramm (Aufgabe 5) und die Schmiede-Lektion „Unterklassen: extends und super“.
- **Do 26.11.:** Fenster und Zeichnen (Buch 3.3). Dein Oval wird sichtbar, und es gibt einen Szenen-Wettbewerb.
:::
