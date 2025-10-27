package x0;

import android.media.AudioAttributes;
import android.os.Bundle;
import p2.m0;
import v0.i;

/* loaded from: classes.dex */
public final class e implements v0.i {

    /* renamed from: m, reason: collision with root package name */
    public static final e f18442m = new C0223e().a();

    /* renamed from: n, reason: collision with root package name */
    public static final i.a<e> f18443n = new i.a() { // from class: x0.d
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return e.d(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f18444g;

    /* renamed from: h, reason: collision with root package name */
    public final int f18445h;

    /* renamed from: i, reason: collision with root package name */
    public final int f18446i;

    /* renamed from: j, reason: collision with root package name */
    public final int f18447j;

    /* renamed from: k, reason: collision with root package name */
    public final int f18448k;

    /* renamed from: l, reason: collision with root package name */
    private d f18449l;

    private static final class b {
        public static void a(AudioAttributes.Builder builder, int i8) {
            builder.setAllowedCapturePolicy(i8);
        }
    }

    private static final class c {
        public static void a(AudioAttributes.Builder builder, int i8) {
            builder.setSpatializationBehavior(i8);
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final AudioAttributes f18450a;

        private d(e eVar) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(eVar.f18444g).setFlags(eVar.f18445h).setUsage(eVar.f18446i);
            int i8 = m0.f15859a;
            if (i8 >= 29) {
                b.a(usage, eVar.f18447j);
            }
            if (i8 >= 32) {
                c.a(usage, eVar.f18448k);
            }
            this.f18450a = usage.build();
        }
    }

    /* renamed from: x0.e$e, reason: collision with other inner class name */
    public static final class C0223e {

        /* renamed from: a, reason: collision with root package name */
        private int f18451a = 0;

        /* renamed from: b, reason: collision with root package name */
        private int f18452b = 0;

        /* renamed from: c, reason: collision with root package name */
        private int f18453c = 1;

        /* renamed from: d, reason: collision with root package name */
        private int f18454d = 1;

        /* renamed from: e, reason: collision with root package name */
        private int f18455e = 0;

        public e a() {
            return new e(this.f18451a, this.f18452b, this.f18453c, this.f18454d, this.f18455e);
        }

        public C0223e b(int i8) {
            this.f18454d = i8;
            return this;
        }

        public C0223e c(int i8) {
            this.f18451a = i8;
            return this;
        }

        public C0223e d(int i8) {
            this.f18452b = i8;
            return this;
        }

        public C0223e e(int i8) {
            this.f18455e = i8;
            return this;
        }

        public C0223e f(int i8) {
            this.f18453c = i8;
            return this;
        }
    }

    private e(int i8, int i9, int i10, int i11, int i12) {
        this.f18444g = i8;
        this.f18445h = i9;
        this.f18446i = i10;
        this.f18447j = i11;
        this.f18448k = i12;
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e d(Bundle bundle) {
        C0223e c0223e = new C0223e();
        if (bundle.containsKey(c(0))) {
            c0223e.c(bundle.getInt(c(0)));
        }
        if (bundle.containsKey(c(1))) {
            c0223e.d(bundle.getInt(c(1)));
        }
        if (bundle.containsKey(c(2))) {
            c0223e.f(bundle.getInt(c(2)));
        }
        if (bundle.containsKey(c(3))) {
            c0223e.b(bundle.getInt(c(3)));
        }
        if (bundle.containsKey(c(4))) {
            c0223e.e(bundle.getInt(c(4)));
        }
        return c0223e.a();
    }

    public d b() {
        if (this.f18449l == null) {
            this.f18449l = new d();
        }
        return this.f18449l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f18444g == eVar.f18444g && this.f18445h == eVar.f18445h && this.f18446i == eVar.f18446i && this.f18447j == eVar.f18447j && this.f18448k == eVar.f18448k;
    }

    public int hashCode() {
        return ((((((((527 + this.f18444g) * 31) + this.f18445h) * 31) + this.f18446i) * 31) + this.f18447j) * 31) + this.f18448k;
    }
}
