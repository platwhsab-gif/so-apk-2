package v0;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import v0.i;
import v0.w3;

/* loaded from: classes.dex */
public final class w3 implements i {

    /* renamed from: h, reason: collision with root package name */
    public static final w3 f17701h = new w3(com.google.common.collect.q.r());

    /* renamed from: i, reason: collision with root package name */
    public static final i.a<w3> f17702i = new i.a() { // from class: v0.u3
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return w3.e(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private final com.google.common.collect.q<a> f17703g;

    public static final class a implements i {

        /* renamed from: l, reason: collision with root package name */
        public static final i.a<a> f17704l = new i.a() { // from class: v0.v3
            @Override // v0.i.a
            public final i a(Bundle bundle) {
                return w3.a.g(bundle);
            }
        };

        /* renamed from: g, reason: collision with root package name */
        public final int f17705g;

        /* renamed from: h, reason: collision with root package name */
        private final u1.w0 f17706h;

        /* renamed from: i, reason: collision with root package name */
        private final boolean f17707i;

        /* renamed from: j, reason: collision with root package name */
        private final int[] f17708j;

        /* renamed from: k, reason: collision with root package name */
        private final boolean[] f17709k;

        public a(u1.w0 w0Var, boolean z8, int[] iArr, boolean[] zArr) {
            int i8 = w0Var.f17020g;
            this.f17705g = i8;
            boolean z9 = false;
            p2.a.a(i8 == iArr.length && i8 == zArr.length);
            this.f17706h = w0Var;
            if (z8 && i8 > 1) {
                z9 = true;
            }
            this.f17707i = z9;
            this.f17708j = (int[]) iArr.clone();
            this.f17709k = (boolean[]) zArr.clone();
        }

        private static String f(int i8) {
            return Integer.toString(i8, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ a g(Bundle bundle) {
            u1.w0 w0Var = (u1.w0) u1.w0.f17019l.a((Bundle) p2.a.e(bundle.getBundle(f(0))));
            return new a(w0Var, bundle.getBoolean(f(4), false), (int[]) s2.g.a(bundle.getIntArray(f(1)), new int[w0Var.f17020g]), (boolean[]) s2.g.a(bundle.getBooleanArray(f(3)), new boolean[w0Var.f17020g]));
        }

        public r1 b(int i8) {
            return this.f17706h.b(i8);
        }

        public int c() {
            return this.f17706h.f17022i;
        }

        public boolean d() {
            return u2.a.b(this.f17709k, true);
        }

        public boolean e(int i8) {
            return this.f17709k[i8];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f17707i == aVar.f17707i && this.f17706h.equals(aVar.f17706h) && Arrays.equals(this.f17708j, aVar.f17708j) && Arrays.equals(this.f17709k, aVar.f17709k);
        }

        public int hashCode() {
            return (((((this.f17706h.hashCode() * 31) + (this.f17707i ? 1 : 0)) * 31) + Arrays.hashCode(this.f17708j)) * 31) + Arrays.hashCode(this.f17709k);
        }
    }

    public w3(List<a> list) {
        this.f17703g = com.google.common.collect.q.n(list);
    }

    private static String d(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ w3 e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d(0));
        return new w3(parcelableArrayList == null ? com.google.common.collect.q.r() : p2.c.b(a.f17704l, parcelableArrayList));
    }

    public com.google.common.collect.q<a> b() {
        return this.f17703g;
    }

    public boolean c(int i8) {
        for (int i9 = 0; i9 < this.f17703g.size(); i9++) {
            a aVar = this.f17703g.get(i9);
            if (aVar.d() && aVar.c() == i8) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w3.class != obj.getClass()) {
            return false;
        }
        return this.f17703g.equals(((w3) obj).f17703g);
    }

    public int hashCode() {
        return this.f17703g.hashCode();
    }
}
