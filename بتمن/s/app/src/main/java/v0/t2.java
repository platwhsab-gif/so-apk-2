package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class t2 implements i {

    /* renamed from: j, reason: collision with root package name */
    public static final t2 f17660j = new t2(1.0f);

    /* renamed from: k, reason: collision with root package name */
    public static final i.a<t2> f17661k = new i.a() { // from class: v0.s2
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return t2.d(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final float f17662g;

    /* renamed from: h, reason: collision with root package name */
    public final float f17663h;

    /* renamed from: i, reason: collision with root package name */
    private final int f17664i;

    public t2(float f8) {
        this(f8, 1.0f);
    }

    public t2(float f8, float f9) {
        p2.a.a(f8 > 0.0f);
        p2.a.a(f9 > 0.0f);
        this.f17662g = f8;
        this.f17663h = f9;
        this.f17664i = Math.round(f8 * 1000.0f);
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t2 d(Bundle bundle) {
        return new t2(bundle.getFloat(c(0), 1.0f), bundle.getFloat(c(1), 1.0f));
    }

    public long b(long j8) {
        return j8 * this.f17664i;
    }

    public t2 e(float f8) {
        return new t2(f8, this.f17663h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t2.class != obj.getClass()) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return this.f17662g == t2Var.f17662g && this.f17663h == t2Var.f17663h;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f17662g)) * 31) + Float.floatToRawIntBits(this.f17663h);
    }

    public String toString() {
        return p2.m0.C("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f17662g), Float.valueOf(this.f17663h));
    }
}
