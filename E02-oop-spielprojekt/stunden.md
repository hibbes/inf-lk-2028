# E2 Objektorientierung und Spielprojekt

**Seit 03.11.2026** folgt die Einheit Kapitel für Kapitel dem Buch „Java will nur spielen“ von Sven Eric Panitz bis zum einfachen Spiel in Abschnitt 5.6.

**Zeitraum:** 13.10. bis 10.12.2026. **Geplant:** 32 Stunden. **Bildungsplan:** 3.3.2.1 (5) bis (18), (20); 3.3.6 (2) in Ansätzen.

Planung: siehe `planung/zweijahresplanung-informatik-lk-2026-2028.md`. Übungen: XP-Edu-Schmiede, Unit siehe Planung.

| Datum | Tag | Stunde | Thema (geplant) | Was wir gemacht haben | Hausaufgabe |
|---|---|---|---|---|---|
| 13.10.2026 | Di | 1./2. Stunde | Wiederholungsstunde für Klausur 1: offene Fragen, Aufgaben im Klausurstil | Wie geplant, siehe Stundenliste E1. |  |
| 14.10.2026 | Mi | 1./2. Stunde | entfällt (Wandertag) |  |  |
| 15.10.2026 | Do | 8./9. Stunde | Probeklausur zu Klausur 1 (45 Minuten) mit Selbstkorrektur, findet trotz Fortbildungstag statt | Wie geplant, siehe Stundenliste E1. |  |
| 20.10.2026 | Di | 1./2. Stunde | **Klausur 1** (E1 und der Einstieg in Klassen und Objekte vom 06.10.) | Klausur 1 wie geplant. |  |
| 22.10.2026 | Do | 8./9. Stunde | Kapselung (`private`, Methoden mit Prüfung, Getter und Setter), Referenzen und Speicherbild, `null` und NullPointerException, `static` (Anschluss an den Einstieg vom 06.10.) | Wie geplant. Kapselung am Konto, Referenzen und Speicherbild, `==` bei Objekten, `null` im Array, `static` am Kontozähler. [Stundendokumentation](material/2026-10-22-stundendokumentation-kapselung-referenzen.md) |  |
| 03.11.2026 | Di | 1./2. Stunde | Rückgabe K1; Start des Spiels nach „Java will nur spielen“: Klasse `Vertex` | Wie geplant. Rückgabe der Klausur, Klasse `Vertex` mit Feldern, Konstruktor und `toString`. [Stundendokumentation](material/2026-11-03-stundendokumentation-rueckgabe-k1-vertex.md) |  |
| 04.11.2026 | Mi | 1./2. Stunde | Vertex lernt rechnen und vergleichen: Methoden, `this`, Getter und Setter, `equals`, UML (Buch 3.1.4, 3.1.5) | Wie geplant. `length`, neue gegen veränderte Punkte, `this`, `equals` mit `instanceof`, UML-Diagramm. [Stundendokumentation](material/2026-11-04-stundendokumentation-vertex-methoden.md) |  |
| 05.11.2026 | Do | 8./9. Stunde | Geometrische Figuren: Felder, Assoziation, Konstruktoren überladen, Methoden (Buch 3.2.1 bis 3.2.3) | Entfallen, dafür Aufgaben in der Schmiede. |  |
| 10.11.2026 | Di | 1./2. Stunde | Unterklassen: `extends`, `super`, Überschreiben (Buch 3.2.4) | `GeometricObject`: Felder, UML mit Assoziation, Konstruktor mit Normalisierung, Überladen mit `this(...)`. Methoden und Test blieben wegen einer Netzstörung offen. [Stundendokumentation](material/2026-11-10-stundendokumentation-geometrische-figuren.md) |  |
| 12.11.2026 | Do | 8./9. Stunde | entfällt (päd. Nachmittag) |  |  |
| 17.11.2026 | Di | 1./2. Stunde | Fenster und Zeichnen, Schnittstelle `Paintable` (Buch 3.3) | `GeometricObject`: Methoden und Test; Vererbung mit `extends` und `super`. [Stundendokumentation](material/2026-11-17-stundendokumentation-methoden-und-unterklassen.md) |  |
| 19.11.2026 | Do | 8./9. Stunde | Bilder, generische Listen, foreach (Buch 3.4 und Kapitel 4) | Methoden überschreiben, Test mit `TestGeometricObject`; Gespräch über aktuelle Entwicklungen der KI. [Stundendokumentation](material/2026-11-19-stundendokumentation-ueberschreiben.md) |  |
| 24.11.2026 | Di | 1./2. Stunde | Bewegliche Objekte, Knöpfe, anonyme Klassen (Buch 5.1 bis 5.3) | Polymorphie an `equals`, Klassendiagramm mit Vererbung, Klasse `SimpleRectangle`. [Stundendokumentation](material/2026-11-24-stundendokumentation-polymorphie-klassendiagramm.md) |  |
| 26.11.2026 | Do | 8./9. Stunde | Automatische Bewegung, Objekte entfernen (Buch 5.4) | Fenster mit `JFrame`, Schnittstelle `Paintable`, Farben; Start des Szenen-Wettbewerbs. [Stundendokumentation](material/2026-11-26-stundendokumentation-fenster-und-paintable.md) |  |
| 01.12.2026 | Di | 1./2. Stunde | Maus und Tastatur (Buch 5.5) | Bilder als Spielfiguren (`ImageIcon`), generische Listen (`List`, `ArrayList`, for-each), die Szene auf eine Liste umgebaut. [Stundendokumentation](material/2026-12-01-stundendokumentation-bilder-und-listen.md) |  |
| 02.12.2026 | Mi | 1./2. Stunde | Ein einfaches Spiel (Buch 5.6) | Bewegliche Spielobjekte: Schnittstellen `Movable` und `GameObject`, Bewegungsvektor, Berührung zweier Rechtecke. [Stundendokumentation](material/2026-12-02-stundendokumentation-bewegliche-objekte.md) |  |
| 03.12.2026 | Do | 8./9. Stunde | Abschluss E2, abstrakte Klassen, Wiederholung im Abiturstil für K2 | Entfallen (Konferenzen). Die abstrakten Klassen kamen als vertonte Präsentation. |  |
| 08.12.2026 | Di | 1./2. Stunde | Knöpfe und Ereignisse (Buch 5.2 und 5.3), Abschluss des Spielprojekts | `ActionListener`, `actionPerformed`, anonyme Klasse; die Spielteile mit KI-Unterstützung zum Spiel „TrainFrogger“ zusammengeführt ([Code](code/trainfrogger/README.md)), damit ist das Spielprojekt abgeschlossen. [Stundendokumentation](material/2026-12-08-stundendokumentation-knoepfe-und-trainfrogger.md) |  |
| 10.12.2026 | Do | 8./9. Stunde | Wiederholung E2 für Klausur 2 | Klausurformat und Operatoren, [Wiederholliste](material/2026-12-10-klausur-2-wiederholliste.md), Übungen in der Schmiede (darunter abstrakte Klassen), Fragerunde. Am Ende die [Probeklausur](material/2026-12-10-probeklausur-k2.pdf) mit [Musterlösung](material/2026-12-10-probeklausur-k2-musterloesung.pdf) zum Selbstüben. [Stundendokumentation](material/2026-12-10-stundendokumentation-k2-wiederholung.md) |  |

Zeilen: 19 Doppelstunden, davon vier entfallen (14.10., 05.11., 12.11., 03.12.): 15 Doppelstunden = 30 Einzelstunden.
