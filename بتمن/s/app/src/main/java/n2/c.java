package n2;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p2.m0;
import u1.w0;
import v0.r1;

/* loaded from: classes.dex */
public abstract class c implements t {

    /* renamed from: a, reason: collision with root package name */
    protected final w0 f14909a;

    /* renamed from: b, reason: collision with root package name */
    protected final int f14910b;

    /* renamed from: c, reason: collision with root package name */
    protected final int[] f14911c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14912d;

    /* renamed from: e, reason: collision with root package name */
    private final r1[] f14913e;

    /* renamed from: f, reason: collision with root package name */
    private final long[] f14914f;

    /* renamed from: g, reason: collision with root package name */
    private int f14915g;

    public c(w0 w0Var, int... iArr) {
        this(w0Var, iArr, 0);
    }

    public c(w0 w0Var, int[] iArr, int i8) {
        int i9 = 0;
        p2.a.f(iArr.length > 0);
        this.f14912d = i8;
        this.f14909a = (w0) p2.a.e(w0Var);
        int length = iArr.length;
        this.f14910b = length;
        this.f14913e = new r1[length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            this.f14913e[i10] = w0Var.b(iArr[i10]);
        }
        Arrays.sort(this.f14913e, new Comparator() { // from class: n2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.w((r1) obj, (r1) obj2);
            }
        });
        this.f14911c = new int[this.f14910b];
        while (true) {
            int i11 = this.f14910b;
            if (i9 >= i11) {
                this.f14914f = new long[i11];
                return;
            } else {
                this.f14911c[i9] = w0Var.c(this.f14913e[i9]);
                i9++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int w(r1 r1Var, r1 r1Var2) {
        return r1Var2.f17534n - r1Var.f17534n;
    }

    @Override // n2.w
    public final w0 a() {
        return this.f14909a;
    }

    @Override // n2.w
    public final int b(r1 r1Var) {
        for (int i8 = 0; i8 < this.f14910b; i8++) {
            if (this.f14913e[i8] == r1Var) {
                return i8;
            }
        }
        return -1;
    }

    @Override // n2.w
    public final r1 c(int i8) {
        return this.f14913e[i8];
    }

    @Override // n2.w
    public final int d(int i8) {
        return this.f14911c[i8];
    }

    @Override // n2.w
    public final int e(int i8) {
        for (int i9 = 0; i9 < this.f14910b; i9++) {
            if (this.f14911c[i9] == i8) {
                return i9;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f14909a == cVar.f14909a && Arrays.equals(this.f14911c, cVar.f14911c);
    }

    @Override // n2.t
    public void f() {
    }

    @Override // n2.t
    public /* synthetic */ boolean h(long j8, w1.f fVar, List list) {
        return s.d(this, j8, fVar, list);
    }

    public int hashCode() {
        if (this.f14915g == 0) {
            this.f14915g = (System.identityHashCode(this.f14909a) * 31) + Arrays.hashCode(this.f14911c);
        }
        return this.f14915g;
    }

    @Override // n2.t
    public boolean i(int i8, long j8) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zJ = j(i8, jElapsedRealtime);
        int i9 = 0;
        while (i9 < this.f14910b && !zJ) {
            zJ = (i9 == i8 || j(i9, jElapsedRealtime)) ? false : true;
            i9++;
        }
        if (!zJ) {
            return false;
        }
        long[] jArr = this.f14914f;
        jArr[i8] = Math.max(jArr[i8], m0.b(jElapsedRealtime, j8, Long.MAX_VALUE));
        return true;
    }

    @Override // n2.t
    public boolean j(int i8, long j8) {
        return this.f14914f[i8] > j8;
    }

    @Override // n2.t
    public /* synthetic */ void k(boolean z8) {
        s.b(this, z8);
    }

    @Override // n2.t
    public void l() {
    }

    @Override // n2.w
    public final int length() {
        return this.f14911c.length;
    }

    @Override // n2.t
    public int m(long j8, List<? extends w1.n> list) {
        return list.size();
    }

    @Override // n2.t
    public final int o() {
        return this.f14911c[g()];
    }

    @Override // n2.t
    public final r1 p() {
        return this.f14913e[g()];
    }

    @Override // n2.t
    public void r(float f8) {
    }

    @Override // n2.t
    public /* synthetic */ void t() {
        s.a(this);
    }

    @Override // n2.t
    public /* synthetic */ void u() {
        s.c(this);
    }
}
