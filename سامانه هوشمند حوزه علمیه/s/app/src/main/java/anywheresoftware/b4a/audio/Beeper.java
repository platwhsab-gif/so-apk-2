package anywheresoftware.b4a.audio;

import android.media.AudioTrack;
import anywheresoftware.b4a.BA;

@BA.ShortName("Beeper")
/* loaded from: classes.dex */
public class Beeper {
    public static final int VOLUME_ALARM = 4;
    public static final int VOLUME_MUSIC = 3;
    public static final int VOLUME_NOTIFICATION = 5;
    public static final int VOLUME_RING = 2;
    public static final int VOLUME_SYSTEM = 1;
    public static final int VOLUME_VOICE_CALL = 0;
    private AudioTrack at;

    public void Initialize(int Duration, int Frequency) {
        Initialize2(Duration, Frequency, 3);
    }

    public void Initialize2(int Duration, int Frequency, int VoiceChannel) {
        double duration = Duration / 1000.0d;
        int numSamples = (int) (8000.0d * duration);
        byte[] generatedSnd = new byte[numSamples * 2];
        int idx = 0;
        for (int i = 0; i < numSamples; i++) {
            double d = Math.sin((6.283185307179586d * i) / (8000.0f / Frequency));
            short val = (short) (32767.0d * d);
            int idx2 = idx + 1;
            generatedSnd[idx] = (byte) (val & 255);
            idx = idx2 + 1;
            generatedSnd[idx2] = (byte) ((65280 & val) >>> 8);
        }
        this.at = new AudioTrack(VoiceChannel, 8000, 2, 2, numSamples * 2, 0);
        this.at.write(generatedSnd, 0, generatedSnd.length);
    }

    public void Beep() {
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.audio.Beeper.1
            @Override // java.lang.Runnable
            public void run() throws IllegalStateException {
                if (Beeper.this.at.getPlayState() != 1) {
                    Beeper.this.at.stop();
                    Beeper.this.at.reloadStaticData();
                }
                Beeper.this.at.play();
            }
        }, this, 1);
    }

    public void Release() {
        if (this.at != null) {
            this.at.release();
        }
    }
}
