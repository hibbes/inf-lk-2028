# TrainFrogger

Unser Spiel aus E2 nach „Java will nur spielen“, Abschnitt 5.6 und 6.1: Ein Frosch springt über sechs Gleise zu den Seerosen.
Gebaut am 08.12.2026 aus dem Klassencode von KW49/50 (bis `ActionListener`).

**Im Browser spielen:** https://www.schiller-offenburg.de/spiele/trainfrogger/

| Ordner | Inhalt |
|---|---|
| `bluej/` | BlueJ-Projekt. Öffnen, übersetzen, Rechtsklick auf `TrainFrogger`, `main` starten. Mehr in `README.TXT`. |
| `vscode/` | Gleicher Code für VS Code (Ordner öffnen, F5). Mehr in `vscode/README.md`. |
| `web/` | Die Browserfassung in JavaScript: `template.html` ist der Spielcode, `build.py` bettet die Bilder ein. |
| `werkzeuge/` | `sprites.py` zeichnet die Züge, `icon.py` das Symbol, `harness/` und `soundtest/` testen ohne Bildschirm. |

## Browserfassung neu bauen

```
python3 web/build.py bluej web/template.html trainfrogger.html
```

Das Ergebnis ist eine einzige HTML-Datei ohne Verbindungen nach außen; der Rekord bleibt im Browser.
Auf dem Server liegen daneben `web/server/` (Symbol und Manifest für den Home-Bildschirm).

## Züge neu zeichnen

```
python3 werkzeuge/sprites.py bluej
```

Schreibt die Zugbilder (je nach links und nach rechts, `-r.png`) in den Ordner. Danach in `vscode/src/` kopieren und die Browserfassung neu bauen.

## Java-Fassung prüfen ohne Fenster

```
javac -d build bluej/*.java werkzeuge/harness/Harness.java
java -Djava.awt.headless=true -cp build:bluej Harness 600
```
