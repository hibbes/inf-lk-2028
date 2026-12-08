"""Zeichnet das Symbol für den Home-Bildschirm (Frosch auf Seerose) in 180 und 512 Pixel.
Aufruf: python3 icon.py ZIELORDNER"""
import sys
from PIL import Image, ImageDraw


def icon(n):
    S = 4; N = n * S; u = N / 100
    im = Image.new('RGBA', (N, N), (27, 74, 112, 255))
    d = ImageDraw.Draw(im)
    B = lambda x0, y0, x1, y1: [x0 * u, y0 * u, x1 * u, y1 * u]
    for i in range(6):                                                            # Wellen
        y = 8 + i * 16
        d.arc(B(-8, y, 40, y + 8), 200, 340, fill=(64, 122, 168), width=int(1.4 * u))
        d.arc(B(60, y + 6, 108, y + 14), 200, 340, fill=(64, 122, 168), width=int(1.4 * u))
    d.ellipse(B(8, 16, 92, 96), fill=(52, 140, 60), outline=(36, 100, 42), width=int(1.6 * u))   # Seerose
    d.pieslice(B(8, 16, 92, 96), 282, 306, fill=(27, 74, 112))
    dark, body, line = (40, 120, 46), (96, 196, 88), (30, 84, 34)
    d.ellipse(B(18, 58, 40, 84), fill=dark, outline=line, width=int(1.4 * u))   # Hinterbeine
    d.ellipse(B(60, 58, 82, 84), fill=dark, outline=line, width=int(1.4 * u))
    d.ellipse(B(22, 34, 78, 80), fill=body, outline=line, width=int(1.8 * u))   # Körper
    for x in (30, 58):                                                            # Augen
        d.ellipse(B(x - 2, 22, x + 14, 38), fill=body, outline=line, width=int(1.6 * u))
        d.ellipse(B(x + 1, 25, x + 11, 35), fill=(255, 255, 255), outline=(40, 40, 40), width=int(0.8 * u))
        d.ellipse(B(x + 3.5, 27.5, x + 8.5, 32.5), fill=(20, 20, 20))
        d.ellipse(B(x + 4.2, 28, x + 6.2, 30), fill=(255, 255, 255))
    d.arc(B(37, 50, 63, 66), 20, 160, fill=line, width=int(2 * u))               # Lächeln
    d.ellipse(B(34, 44, 37, 47), fill=dark); d.ellipse(B(63, 44, 66, 47), fill=dark)
    return im.resize((n, n), Image.LANCZOS).convert('RGB')


if __name__ == '__main__':
    out = sys.argv[1] if len(sys.argv) > 1 else '.'
    icon(180).save(f'{out}/icon-180.png', optimize=True)
    icon(512).save(f'{out}/icon-512.png', optimize=True)
