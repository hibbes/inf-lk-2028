import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;

/**
 * Geräusche, die das Programm selbst ausrechnet: Ein Ton ist eine Reihe von Zahlen
 * (Abtastwerte, 16 Bit), 22050 pro Sekunde. Es gibt keine Sounddateien.
 * Fehlt ein Audiogerät, bleibt das Spiel einfach stumm.
 */
public class Sound {

    final static float RATE = 22050f;
    final static int SQUARE = 0, SINE = 1, TRIANGLE = 2, NOISE = 3, SAW = 4;

    boolean on = true;
    boolean broken = false;

    short[] hop = tone(330, 660, 70, SQUARE, 0.18);
    short[] coin = concat(tone(988, 988, 70, SQUARE, 0.2), tone(1319, 1319, 220, SQUARE, 0.2));
    short[] goal = concat(tone(523, 523, 80, TRIANGLE, 0.45), tone(659, 659, 80, TRIANGLE, 0.45),
                         tone(784, 784, 80, TRIANGLE, 0.45), tone(1047, 1047, 260, TRIANGLE, 0.45));
    short[] crash = mix(tone(160, 40, 380, SQUARE, 0.3), tone(0, 0, 380, NOISE, 0.4));
    short[] splash = mix(tone(900, 200, 320, SINE, 0.25), tone(0, 0, 320, NOISE, 0.25));
    short[] horn = concat(mix(tone(311, 311, 260, SAW, 0.16), tone(392, 392, 260, SAW, 0.16)),
                         mix(tone(277, 277, 420, SAW, 0.16), tone(349, 349, 420, SAW, 0.16)));
    short[] level = concat(tone(523, 523, 110, SQUARE, 0.2), tone(523, 523, 110, SQUARE, 0.2),
                          tone(523, 523, 110, SQUARE, 0.2), tone(698, 698, 420, SQUARE, 0.22),
                          tone(880, 880, 140, SQUARE, 0.2), tone(1047, 1047, 520, SQUARE, 0.22));
    short[] gameOver = concat(tone(392, 392, 220, TRIANGLE, 0.45), tone(330, 330, 220, TRIANGLE, 0.45),
                             tone(262, 262, 220, TRIANGLE, 0.45), tone(196, 150, 700, TRIANGLE, 0.45));
    short[] start = concat(tone(392, 392, 90, SQUARE, 0.18), tone(523, 523, 90, SQUARE, 0.18),
                          tone(659, 659, 90, SQUARE, 0.18), tone(784, 784, 200, SQUARE, 0.18));

    /** Spielt ein Geräusch in einem eigenen Thread, damit das Spiel nicht wartet. */
    public void play(short[] samples) {
        if (!on || broken) {
            return;
        }
        final byte[] data = new byte[samples.length * 2];   // 16 Bit, Little Endian
        for (int i = 0; i < samples.length; i++) {
            data[2 * i] = (byte) samples[i];
            data[2 * i + 1] = (byte) (samples[i] >> 8);
        }
        Thread th = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final Clip clip = AudioSystem.getClip();
                    clip.open(new AudioFormat(RATE, 16, 1, true, false), data, 0, data.length);
                    clip.addLineListener(new LineListener() {
                        @Override
                        public void update(LineEvent e) {
                            if (e.getType() == LineEvent.Type.STOP) {
                                clip.close();
                            }
                        }
                    });
                    clip.start();
                } catch (LineUnavailableException e) {
                    // gerade belegt: dieses Geräusch fällt aus
                } catch (Exception | LinkageError e) {
                    broken = true;                  // kein Audiogerät: ab jetzt stumm
                }
            }
        });
        th.setDaemon(true);
        th.start();
    }

    /** Ein Ton, der in ms Millisekunden von f0 nach f1 Hertz gleitet, mit weichem Ein- und Ausklang. */
    static short[] tone(double f0, double f1, int ms, int wave, double volume) {
        int n = (int) (RATE * ms / 1000);
        short[] b = new short[n];
        double phase = 0;
        for (int i = 0; i < n; i++) {
            double t = i / (double) n;
            double f = f0 + (f1 - f0) * t;
            phase = phase + f / RATE;
            double p = phase - Math.floor(phase);
            double v;
            if (wave == SQUARE) {
                v = p < 0.5 ? 1 : -1;
            } else if (wave == SINE) {
                v = Math.sin(2 * Math.PI * p);
            } else if (wave == TRIANGLE) {
                v = 4 * Math.abs(p - 0.5) - 1;
            } else if (wave == SAW) {
                v = 2 * p - 1;
            } else {
                v = Math.random() * 2 - 1;
            }
            double env = Math.min(1, i / (RATE * 0.005)) * (wave == NOISE ? (1 - t) * (1 - t) : Math.min(1, (n - i) / (RATE * 0.04)));
            b[i] = (short) (v * env * volume * 32767);
        }
        return b;
    }

    static short[] concat(short[]... parts) {
        int n = 0;
        for (short[] p : parts) {
            n = n + p.length;
        }
        short[] b = new short[n];
        int k = 0;
        for (short[] p : parts) {
            System.arraycopy(p, 0, b, k, p.length);
            k = k + p.length;
        }
        return b;
    }

    static short[] mix(short[] a, short[] c) {
        short[] b = new short[Math.max(a.length, c.length)];
        for (int i = 0; i < b.length; i++) {
            int v = (i < a.length ? a[i] : 0) + (i < c.length ? c[i] : 0);
            b[i] = (short) Math.max(-32767, Math.min(32767, v));
        }
        return b;
    }
}
