package androidx.media;

import android.util.Log;
import androidx.media.AudioAttributesImpl;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public int f2359a;

    /* renamed from: b, reason: collision with root package name */
    public int f2360b;

    /* renamed from: c, reason: collision with root package name */
    public int f2361c;

    /* renamed from: d, reason: collision with root package name */
    public int f2362d;

    static class a implements AudioAttributesImpl.a {

        /* renamed from: a, reason: collision with root package name */
        private int f2363a = 0;

        /* renamed from: b, reason: collision with root package name */
        private int f2364b = 0;

        /* renamed from: c, reason: collision with root package name */
        private int f2365c = 0;

        /* renamed from: d, reason: collision with root package name */
        private int f2366d = -1;

        a() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private a h(int i8) {
            int i9 = 1;
            switch (i8) {
                case 0:
                case 10:
                    this.f2364b = i9;
                    break;
                case 1:
                case 2:
                case 4:
                case 5:
                case 8:
                case 9:
                    this.f2364b = 4;
                    break;
                case 3:
                    i9 = 2;
                    this.f2364b = i9;
                    break;
                case 6:
                    this.f2364b = 1;
                    this.f2365c |= 4;
                    break;
                case 7:
                    this.f2365c = 1 | this.f2365c;
                    this.f2364b = 4;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i8 + " for AudioAttributesCompat");
                    break;
            }
            this.f2363a = AudioAttributesImplBase.f(i8);
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        public AudioAttributesImpl a() {
            return new AudioAttributesImplBase(this.f2364b, this.f2365c, this.f2363a, this.f2366d);
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a d(int i8) {
            if (i8 != 0 && i8 != 1 && i8 != 2 && i8 != 3 && i8 != 4) {
                i8 = 0;
            }
            this.f2364b = i8;
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a c(int i8) {
            this.f2365c = (i8 & 1023) | this.f2365c;
            return this;
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public a b(int i8) {
            if (i8 == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f2366d = i8;
            return h(i8);
        }

        @Override // androidx.media.AudioAttributesImpl.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public a e(int i8) {
            switch (i8) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 16:
                    i8 = 12;
                    break;
                default:
                    i8 = 0;
                    break;
            }
            this.f2363a = i8;
            return this;
        }
    }

    public AudioAttributesImplBase() {
        this.f2359a = 0;
        this.f2360b = 0;
        this.f2361c = 0;
        this.f2362d = -1;
    }

    AudioAttributesImplBase(int i8, int i9, int i10, int i11) {
        this.f2359a = 0;
        this.f2360b = 0;
        this.f2361c = 0;
        this.f2362d = -1;
        this.f2360b = i8;
        this.f2361c = i9;
        this.f2359a = i10;
        this.f2362d = i11;
    }

    static int f(int i8) {
        switch (i8) {
        }
        return 2;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int a() {
        int i8 = this.f2362d;
        return i8 != -1 ? i8 : AudioAttributesCompat.c(false, this.f2361c, this.f2359a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object b() {
        return null;
    }

    public int c() {
        return this.f2360b;
    }

    public int d() {
        int i8 = this.f2361c;
        int iA = a();
        if (iA == 6) {
            i8 |= 4;
        } else if (iA == 7) {
            i8 |= 1;
        }
        return i8 & 273;
    }

    public int e() {
        return this.f2359a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f2360b == audioAttributesImplBase.c() && this.f2361c == audioAttributesImplBase.d() && this.f2359a == audioAttributesImplBase.e() && this.f2362d == audioAttributesImplBase.f2362d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2360b), Integer.valueOf(this.f2361c), Integer.valueOf(this.f2359a), Integer.valueOf(this.f2362d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f2362d != -1) {
            sb.append(" stream=");
            sb.append(this.f2362d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.e(this.f2359a));
        sb.append(" content=");
        sb.append(this.f2360b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f2361c).toUpperCase());
        return sb.toString();
    }
}
