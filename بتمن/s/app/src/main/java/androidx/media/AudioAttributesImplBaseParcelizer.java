package androidx.media;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(androidx.versionedparcelable.a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f2359a = aVar.v(audioAttributesImplBase.f2359a, 1);
        audioAttributesImplBase.f2360b = aVar.v(audioAttributesImplBase.f2360b, 2);
        audioAttributesImplBase.f2361c = aVar.v(audioAttributesImplBase.f2361c, 3);
        audioAttributesImplBase.f2362d = aVar.v(audioAttributesImplBase.f2362d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, androidx.versionedparcelable.a aVar) {
        aVar.K(false, false);
        aVar.Y(audioAttributesImplBase.f2359a, 1);
        aVar.Y(audioAttributesImplBase.f2360b, 2);
        aVar.Y(audioAttributesImplBase.f2361c, 3);
        aVar.Y(audioAttributesImplBase.f2362d, 4);
    }
}
