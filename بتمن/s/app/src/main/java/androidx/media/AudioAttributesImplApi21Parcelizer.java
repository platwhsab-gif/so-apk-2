package androidx.media;

import android.media.AudioAttributes;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(androidx.versionedparcelable.a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f2356a = (AudioAttributes) aVar.A(audioAttributesImplApi21.f2356a, 1);
        audioAttributesImplApi21.f2357b = aVar.v(audioAttributesImplApi21.f2357b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.d0(audioAttributesImplApi21.f2356a, 1);
        aVar.Y(audioAttributesImplApi21.f2357b, 2);
    }
}
