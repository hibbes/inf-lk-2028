TRAINFROGGER
Informatik-LK J1, Spiel nach "Java will nur spielen", Abschnitt 5.6 und 6.1

STARTEN
In BlueJ: Projekt öffnen, Übersetzen, dann Rechtsklick auf TrainFrogger
und "void main(String[] args)" wählen.

STEUERUNG
Pfeiltasten oder W A S D   springen
Enter                      Spiel starten
P oder Esc                 Pause
M                          Ton an/aus
H                          Hitboxen zeigen (die Rechtecke, die touches() vergleicht)
N                          neues Spiel
Menü "Schwierigkeit"       leicht, normal, schwer

ZIEL
Den Frosch über sechs Gleise auf eine freie Seerose im Teich bringen.
Daneben ins Wasser: Platsch, ein Leben weg. Sind alle fünf Seerosen besetzt,
kommt das nächste Level, die Züge werden schneller und länger.
Punkte: 10 je neue Reihe, 50 plus Zeitbonus je Seerose, 25 je Münze,
100 mal Level als Bonus. Der Rekord bleibt auf dem Rechner gespeichert.

WAS AUS DEM UNTERRICHT KOMMT
Vertex, GeometricObject, GeometricImage, Paintable, Movable, GameObject,
MovableImage, SizedPanel, MovablePanel, AnimationPanel: unser Stand aus KW49/50.
Neu darin sind nur zwei überladene Konstruktoren mit ImageIcon
(GeometricImage, MovableImage) und reactWhenTouching (Aufgabe 6b).

WAS DAZUKOMMT
SimpleAnimation      Timer mit ActionListener: ein Spielschritt alle 16 ms (Buch 5.4)
ControlledWindow     Fenster, das bei Fokusverlust den Timer anhält (Buch 5.5)
MenuFrogger          Menüleiste, jeder Eintrag mit eigenem ActionListener (Buch 6.1)
TrainFrogger         das Spiel: Konstruktor, addTracks, addTrains, resetFrog,
                     reset und doChecks wie im Buch, dazu Punkte, Leben, Zeit,
                     Level, Signale und Effekte
Frog                 Frosch, der in 8 Schritten von Feld zu Feld springt
                     (überschreibt move und paintTo)
Wagon                Lok oder Wagen; ein Zug besteht aus mehreren Wagons
Coin                 Münze, die sich dreht (überschreibt move und paintTo)
Particle             Rauch, Funken, Konfetti, Texte wie "+50"
Sound                Geräusche, die das Programm selbst ausrechnet
