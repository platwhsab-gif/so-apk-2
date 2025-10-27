package androidx.media;

import android.media.AudioAttributes;
import androidx.media.AudioAttributesImpl;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public AudioAttributes f2356a;

    /* renamed from: b, reason: collision with root package name */
    public int f2357b;

    static class a implements AudioAttributesImpl.a {

        /* renamed from: a, reason: collision with root package name */
        final AudioAttributes.Builder f2358a = new AudioAttributes.Builder();

        a() {
        }

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl a() {
            return new AudioAttributesImplApi21(this.f2358a.build());
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a d(int i8) {
            this.f2358a.setContentType(i8);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(int i8) {
            this.f2358a.setFlags(i8);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public a b(int i8) {
            this.f2358a.setLegacyStreamType(i8);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public a e(int i8) {
            if (i8 == 16) {
                i8 = 12;
            }
            this.f2358a.setUsage(i8);
            return this;
        }
    }

    public AudioAttributesImplApi21() {
        this.f2357b = -1;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i8) {
        this.f2357b = -1;
        this.f2356a = audioAttributes;
        this.f2357b = i8;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int a() {
        int i8 = this.f2357b;
        return i8 != -1 ? i8 : AudioAttributesCompat.c(false, c(), d());
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object b() {
        return this.f2356a;
    }

    public int c() {
        return this.f2356a.getFlags();
    }

    public int d() {
        return this.f2356a.getUsage();
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f2356a.equals(((AudioAttributesImplApi21) obj).f2356a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2356a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f2356a;
    }
}
