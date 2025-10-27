package androidx.media;

import android.media.AudioAttributes;
import android.os.Build;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi21;
import androidx.media.AudioAttributesImplApi26;
import androidx.media.AudioAttributesImplBase;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements i0.b {

    /* renamed from: b, reason: collision with root package name */
    private static final SparseIntArray f2351b;

    /* renamed from: c, reason: collision with root package name */
    static boolean f2352c;

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f2353d;

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributesImpl f2354a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final AudioAttributesImpl.a f2355a;

        public a() {
            AudioAttributesImpl.a aVar;
            if (AudioAttributesCompat.f2352c) {
                aVar = new AudioAttributesImplBase.a();
            } else {
                int i8 = Build.VERSION.SDK_INT;
                aVar = i8 >= 26 ? new AudioAttributesImplApi26.a() : i8 >= 21 ? new AudioAttributesImplApi21.a() : new AudioAttributesImplBase.a();
            }
            this.f2355a = aVar;
        }

        public AudioAttributesCompat a() {
            return new AudioAttributesCompat(this.f2355a.a());
        }

        public a b(int i8) {
            this.f2355a.d(i8);
            return this;
        }

        public a c(int i8) {
            this.f2355a.c(i8);
            return this;
        }

        public a d(int i8) {
            this.f2355a.b(i8);
            return this;
        }

        public a e(int i8) {
            this.f2355a.e(i8);
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2351b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f2353d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    public AudioAttributesCompat() {
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f2354a = audioAttributesImpl;
    }

    static int c(boolean z8, int i8, int i9) {
        if ((i8 & 1) == 1) {
            return z8 ? 1 : 7;
        }
        if ((i8 & 4) == 4) {
            return z8 ? 0 : 6;
        }
        switch (i9) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z8 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z8) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i9 + " in audio attributes");
        }
    }

    static String e(int i8) {
        switch (i8) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i8;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    public static AudioAttributesCompat f(Object obj) {
        if (f2352c) {
            return null;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
        }
        if (i8 >= 21) {
            return new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes) obj));
        }
        return null;
    }

    public int a() {
        return this.f2354a.a();
    }

    public Object d() {
        return this.f2354a.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesImpl audioAttributesImpl = this.f2354a;
        AudioAttributesImpl audioAttributesImpl2 = ((AudioAttributesCompat) obj).f2354a;
        return audioAttributesImpl == null ? audioAttributesImpl2 == null : audioAttributesImpl.equals(audioAttributesImpl2);
    }

    public int hashCode() {
        return this.f2354a.hashCode();
    }

    public String toString() {
        return this.f2354a.toString();
    }
}
