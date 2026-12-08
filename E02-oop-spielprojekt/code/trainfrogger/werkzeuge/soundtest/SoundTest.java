import javax.sound.sampled.*;
import java.io.*;
public class SoundTest {
    public static void main(String[] a) throws Exception {
        Sound s = new Sound();
        String[] names = {"hop","coin","goal","crash","splash","horn","level","gameOver","start"};
        short[][] all = {s.hop,s.coin,s.goal,s.crash,s.splash,s.horn,s.level,s.gameOver,s.start};
        for (int k = 0; k < names.length; k++) {
            short[] x = all[k]; byte[] d = new byte[x.length*2]; int peak = 0;
            for (int i = 0; i < x.length; i++) { d[2*i]=(byte)x[i]; d[2*i+1]=(byte)(x[i]>>8); peak=Math.max(peak,Math.abs(x[i])); }
            AudioInputStream ais = new AudioInputStream(new ByteArrayInputStream(d), new AudioFormat(22050f,16,1,true,false), x.length);
            AudioSystem.write(ais, AudioFileFormat.Type.WAVE, new File(a[0] + "/" + names[k] + ".wav"));
            System.out.printf("%-9s %5d ms  peak %d%n", names[k], x.length*1000/22050, peak);
        }
    }
}
