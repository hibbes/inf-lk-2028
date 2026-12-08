"""Erzeugt die Zug-Grafiken fuer TrainFrogger im Stil der Klassenbilder (flach, dunkle Kontur).
Gezeichnet wird 4-fach vergroessert und dann verkleinert (weiche Kanten).
Jede Grafik schaut nach links (Fahrtrichtung links); fuer rechts wird gespiegelt (-r.png)."""
import sys
from PIL import Image, ImageDraw, ImageOps

S = 4
OUT = sys.argv[1]


def c(hexs, f=1.0):
    hexs = hexs.lstrip('#')
    r, g, b = (int(hexs[i:i + 2], 16) for i in (0, 2, 4))
    return (max(0, min(255, int(r * f))), max(0, min(255, int(g * f))), max(0, min(255, int(b * f))), 255)


class Pic:
    def __init__(self, w, h):
        self.w, self.h = w, h
        self.im = Image.new('RGBA', (w * S, h * S), (0, 0, 0, 0))
        self.d = ImageDraw.Draw(self.im)

    def box(self, x0, y0, x1, y1):
        return [x0 * S, y0 * S, x1 * S - 1, y1 * S - 1]

    def rect(self, x0, y0, x1, y1, fill, outline=None, r=0, ow=1.0):
        ol = outline if outline else darker(fill)
        if r:
            self.d.rounded_rectangle(self.box(x0, y0, x1, y1), radius=r * S, fill=fill, outline=ol, width=int(ow * S))
        else:
            self.d.rectangle(self.box(x0, y0, x1, y1), fill=fill, outline=ol, width=int(ow * S))

    def body(self, x0, y0, x1, y1, base, r=2, hi=True):
        """Kasten mit Lichtkante oben und Schatten unten."""
        self.rect(x0, y0, x1, y1, base, r=r)
        ih = (y1 - y0)
        if hi:
            self.d.rectangle(self.box(x0 + 1.2, y0 + 1.2, x1 - 1.2, y0 + 1.2 + ih * 0.18), fill=lighter(base))
        self.d.rectangle(self.box(x0 + 1.2, y1 - 1.2 - ih * 0.16, x1 - 1.2, y1 - 1.2), fill=darker(base, 0.82))

    def poly(self, pts, fill, outline=None, ow=1.0):
        p = [(x * S, y * S) for x, y in pts]
        self.d.polygon(p, fill=fill, outline=outline if outline else darker(fill), width=int(ow * S))

    def ell(self, x0, y0, x1, y1, fill, outline=None, ow=1.0):
        self.d.ellipse(self.box(x0, y0, x1, y1), fill=fill, outline=outline if outline else darker(fill), width=int(ow * S))

    def line(self, pts, fill, w=1.0):
        self.d.line([(x * S, y * S) for x, y in pts], fill=fill, width=max(1, int(w * S)))

    def wheel(self, cx, cy, r, rim='#2b2b2b', hub='#9a9a9a', spokes=True):
        self.ell(cx - r, cy - r, cx + r, cy + r, c(rim), outline=c('1a1a1a'), ow=1)
        self.ell(cx - r * 0.62, cy - r * 0.62, cx + r * 0.62, cy + r * 0.62, c(hub), outline=c(hub, 0.6), ow=0.6)
        if spokes and r > 5:
            import math
            for k in range(6):
                a = k * math.pi / 3
                self.line([(cx, cy), (cx + math.cos(a) * r * 0.6, cy + math.sin(a) * r * 0.6)], c(hub, 0.55), 0.7)
        self.ell(cx - r * 0.22, cy - r * 0.22, cx + r * 0.22, cy + r * 0.22, c('3a3a3a'), outline=c('1a1a1a'), ow=0.5)

    def window(self, x0, y0, x1, y1):
        self.rect(x0, y0, x1, y1, c('bfe3f5'), outline=c('2c3e50'), r=1.2, ow=0.9)
        self.poly([(x0 + 1.5, y1 - 1.5), (x0 + 1.5, y0 + 1.5), (x0 + (x1 - x0) * 0.45, y0 + 1.5)], c('eaf7ff'), outline=c('eaf7ff'), ow=0.1)

    def bogie(self, cx, y, n=2, r=4.2, gap=10):
        self.rect(cx - gap * (n - 1) / 2 - r - 1, y - r - 2, cx + gap * (n - 1) / 2 + r + 1, y - r + 1.5, c('3d3d3d'), r=0.8)
        for k in range(n):
            self.wheel(cx - gap * (n - 1) / 2 + k * gap, y, r)

    def coupler(self, x, y):
        self.rect(x, y - 1.3, x + 3, y + 1.3, c('444444'), outline=c('222222'), ow=0.6)

    def save(self, name, both=True):
        small = self.im.resize((self.w, self.h), Image.LANCZOS)
        bb = small.getchannel('A').point(lambda a: 255 if a > 40 else 0).getbbox()
        small = small.crop(bb)
        print(name, 'bbox', bb, 'size', small.size)
        small.save(f'{OUT}/{name}.png')
        if both:
            ImageOps.mirror(small).save(f'{OUT}/{name}-r.png')


def darker(col, f=0.62):
    r, g, b, a = col
    return (int(r * f), int(g * f), int(b * f), a)


def lighter(col, f=0.35):
    r, g, b, a = col
    return (int(r + (255 - r) * f), int(g + (255 - g) * f), int(b + (255 - b) * f), a)


# ---------------- Dampflok, 120 x 54, Schornstein vorne links ----------------
p = Pic(120, 54)
red = c('c0392b')
p.rect(3, 40, 116, 44, c('2b2b2b'), r=1)                          # Rahmen
p.poly([(1, 44), (9, 36), (12, 36), (12, 46), (1, 46)], c('5a5a5a'))  # Schienenraeumer
p.body(10, 18, 84, 40, c('2d2f33'), r=8)                          # Kessel
for x in (26, 44, 62):                                            # Kesselbaender
    p.rect(x, 18.5, x + 2.2, 39.5, c('c9a227'), outline=c('8a6d12'), ow=0.5)
p.rect(14, 6, 22, 19, c('2d2f33'), r=1.2)                         # Schornstein
p.rect(12, 4, 24, 8, c('3b3e44'), r=1.5)
p.ell(36, 12, 48, 20, c('c9a227'))                                # Dampfdom
p.ell(56, 13, 65, 20, c('2d2f33'))                                # Sanddom
p.ell(5, 23, 13, 31, c('f6e27a'), outline=c('9a7d12'))            # Laterne
p.body(82, 10, 117, 40, red, r=2)                                 # Fuehrerhaus
p.rect(79, 7, 119, 11, c('7b1d14'), r=1.5)                        # Dach
p.window(89, 15, 104, 26)
p.rect(107, 15, 112, 34, c('a5301f'), r=1)
p.rect(10, 38, 84, 41, red, ow=0.6)                               # Umlaufblech
p.line([(30, 46), (73, 46)], c('b0b0b0'), 1.3)                    # Treibstange
p.wheel(18, 46, 6.5)
for x in (34, 52, 70):
    p.wheel(x, 44.5, 8.5, rim='#7b1d14', hub='#c0392b')
p.line([(34, 45), (70, 45)], c('d0d0d0'), 1.2)
p.wheel(100, 47, 5.5)
p.save('dampflok')

# ---------------- E-Lok (rot, Stromabnehmer), 112 x 56 ----------------
p = Pic(112, 56)
red = c('d4271c')
# Stromabnehmer
p.line([(40, 12), (52, 3), (64, 12)], c('555555'), 1.2)
p.line([(46, 3), (60, 3)], c('333333'), 1.6)
p.rect(38, 11, 66, 14, c('666666'), r=0.8)
p.body(4, 14, 108, 44, red, r=4)
p.poly([(4, 30), (1, 40), (4, 44)], red)                          # Bug unten
p.rect(4, 31, 108, 34, c('f2f2f2'), outline=c('bdbdbd'), ow=0.4)  # weisser Streifen
p.window(7, 18, 19, 28)
p.window(93, 18, 105, 28)
for x in (28, 42, 62, 76):
    p.rect(x, 19, x + 8, 26, c('9c1a12'), outline=c('6f120c'), r=0.8, ow=0.6)  # Lueftergitter
p.ell(5, 37, 9, 41, c('fff4b0'), outline=c('a08b2a'), ow=0.5)     # Spitzenlicht
p.rect(4, 44, 108, 46, c('2e2e2e'))
p.bogie(25, 50, n=2, r=4.6, gap=13)
p.bogie(87, 50, n=2, r=4.6, gap=13)
p.save('e-lok')

# ---------------- Diesellok (gelb), 98 x 52 ----------------
p = Pic(98, 52)
yel = c('f1b51c')
p.rect(3, 38, 95, 42, c('2e2e2e'), r=1)                           # Rahmen
p.body(6, 20, 70, 38, yel, r=3)                                   # Vorbau
p.body(66, 8, 94, 38, yel, r=3)                                   # Fuehrerhaus
p.rect(64, 5, 96, 9, c('7a5a0a'), r=1.5)
p.window(71, 12, 89, 22)
p.rect(20, 14, 26, 21, c('3a3a3a'), r=1)                          # Auspuff
for k in range(7):                                                # Warnstreifen
    x = 6 + k * 9
    p.poly([(x, 38), (x + 4, 38), (x + 8, 33), (x + 4, 33)], c('222222'), outline=c('222222'), ow=0.2)
for x in (16, 30, 44):
    p.rect(x, 24, x + 9, 30, c('c48f0f'), outline=c('8a650a'), r=0.8, ow=0.6)
p.ell(2, 28, 7, 33, c('fff4b0'), outline=c('a08b2a'), ow=0.5)
p.bogie(22, 46, n=2, r=4.6, gap=12)
p.bogie(76, 46, n=2, r=4.6, gap=12)
p.save('diesel')

# ---------------- ICE-Triebkopf (weiss, rote Linie), 132 x 50 ----------------
p = Pic(132, 50)
wh = c('f4f5f7')
p.poly([(30, 12), (128, 12), (128, 42), (2, 42), (4, 34), (14, 20)], wh, outline=c('9aa3ad'))
p.d.rectangle(p.box(30, 13, 127, 16), fill=c('ffffff'))
p.poly([(12, 22), (30, 14), (44, 14), (44, 24), (12, 24)], c('2a3442'), outline=c('1a222c'), ow=0.6)  # Frontscheibe
p.rect(50, 18, 126, 25, c('2a3442'), outline=c('1a222c'), r=1.5, ow=0.6)  # Fensterband
for x in range(58, 126, 10):
    p.line([(x, 18.5), (x, 24.5)], c('46566b'), 0.6)
p.poly([(4, 34), (128, 34), (128, 37), (3, 37)], c('e30613'), outline=c('b00510'), ow=0.3)  # rote Linie
p.rect(2, 41, 128, 43, c('8f98a3'))
p.ell(6, 30, 11, 33, c('ffffff'), outline=c('9aa3ad'), ow=0.5)
p.bogie(30, 45, n=2, r=4, gap=12)
p.bogie(104, 45, n=2, r=4, gap=12)
p.save('ice')

# ---------------- ICE-Mittelwagen, 120 x 48 ----------------
p = Pic(120, 48)
p.body(2, 10, 118, 40, wh, r=4)
p.rect(6, 16, 114, 24, c('2a3442'), outline=c('1a222c'), r=1.5, ow=0.6)
for x in range(16, 114, 12):
    p.line([(x, 16.5), (x, 23.5)], c('46566b'), 0.6)
p.d.rectangle(p.box(2.6, 31, 117.4, 34), fill=c('e30613'))
p.rect(2, 39, 118, 41, c('8f98a3'))
p.bogie(22, 43, n=2, r=4, gap=11)
p.bogie(98, 43, n=2, r=4, gap=11)
p.save('ice-wagen')

# ---------------- Personenwagen (gruen), 112 x 48 ----------------
p = Pic(112, 48)
gr = c('2e7d4f')
p.rect(4, 6, 108, 11, c('59636b'), r=2)                           # Dach
p.body(3, 10, 109, 40, gr, r=2)
p.d.rectangle(p.box(3.8, 30, 108.2, 33), fill=c('e9e3c9'))
for x in range(9, 104, 14):
    p.window(x, 15, x + 10, 25)
p.coupler(0, 36)
p.coupler(109, 36)
p.bogie(22, 43, n=2, r=4, gap=11)
p.bogie(90, 43, n=2, r=4, gap=11)
p.save('wagen-personen')

# ---------------- Containerwagen, 112 x 46 ----------------
p = Pic(112, 46)
p.rect(2, 33, 110, 37, c('3b3b3b'), r=1)
p.body(5, 9, 54, 33, c('1f6fb2'), r=1)
p.body(58, 13, 107, 33, c('e67e22'), r=1)
for x in range(9, 52, 5):
    p.line([(x, 11), (x, 31)], c('185a91'), 0.6)
for x in range(62, 105, 5):
    p.line([(x, 15), (x, 31)], c('b9611a'), 0.6)
p.coupler(-1, 35)
p.coupler(110, 35)
p.bogie(22, 41, n=2, r=4, gap=11)
p.bogie(90, 41, n=2, r=4, gap=11)
p.save('wagen-container')

# ---------------- Kesselwagen, 104 x 46 ----------------
p = Pic(104, 46)
p.rect(2, 33, 102, 37, c('3b3b3b'), r=1)
p.body(6, 11, 98, 34, c('b8c1c9'), r=11)
p.ell(46, 6, 58, 13, c('9aa4ad'))
p.d.rectangle(p.box(8, 20, 96, 23), fill=c('f39c12'))
p.line([(24, 12), (24, 33)], c('7f8a94'), 0.8)
p.line([(80, 12), (80, 33)], c('7f8a94'), 0.8)
p.coupler(-1, 35)
p.coupler(101, 35)
p.bogie(20, 41, n=2, r=4, gap=11)
p.bogie(84, 41, n=2, r=4, gap=11)
p.save('wagen-kessel')

# ---------------- Holzwagen (Rungenwagen mit Stämmen), 106 x 46 ----------------
p = Pic(106, 46)
p.rect(2, 33, 104, 37, c('3b3b3b'), r=1)
for row, y in enumerate((25, 17, 9)):
    n = 4 - row
    for k in range(n):
        x0 = 8 + row * 6
        p.rect(x0, y + k * 0 + 0, 98 - row * 6, y + 8, c('8b5a2b'), r=4)
        p.ell(x0 - 1, y, x0 + 7, y + 8, c('d9a066'), outline=c('7a4a1f'), ow=0.7)
        break
for x in (6, 52, 98):
    p.rect(x - 1.2, 8, x + 1.2, 34, c('444444'), ow=0.5)           # Rungen
p.coupler(-1, 35)
p.coupler(103, 35)
p.bogie(20, 41, n=2, r=4, gap=11)
p.bogie(86, 41, n=2, r=4, gap=11)
p.save('wagen-holz')

print('ok')
