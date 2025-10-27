package c1;

import a1.b0;
import a1.c0;
import a1.e0;
import a1.m;
import java.io.IOException;
import java.util.Arrays;
import p2.m0;

/* loaded from: classes.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    protected final e0 f3095a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3096b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3097c;

    /* renamed from: d, reason: collision with root package name */
    private final long f3098d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3099e;

    /* renamed from: f, reason: collision with root package name */
    private int f3100f;

    /* renamed from: g, reason: collision with root package name */
    private int f3101g;

    /* renamed from: h, reason: collision with root package name */
    private int f3102h;

    /* renamed from: i, reason: collision with root package name */
    private int f3103i;

    /* renamed from: j, reason: collision with root package name */
    private int f3104j;

    /* renamed from: k, reason: collision with root package name */
    private long[] f3105k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f3106l;

    public e(int i8, int i9, long j8, int i10, e0 e0Var) {
        boolean z8 = true;
        if (i9 != 1 && i9 != 2) {
            z8 = false;
        }
        p2.a.a(z8);
        this.f3098d = j8;
        this.f3099e = i10;
        this.f3095a = e0Var;
        this.f3096b = d(i8, i9 == 2 ? 1667497984 : 1651965952);
        this.f3097c = i9 == 2 ? d(i8, 1650720768) : -1;
        this.f3105k = new long[512];
        this.f3106l = new int[512];
    }

    private static int d(int i8, int i9) {
        return (((i8 % 10) + 48) << 8) | ((i8 / 10) + 48) | i9;
    }

    private long e(int i8) {
        return (this.f3098d * i8) / this.f3099e;
    }

    private c0 h(int i8) {
        return new c0(this.f3106l[i8] * g(), this.f3105k[i8]);
    }

    public void a() {
        this.f3102h++;
    }

    public void b(long j8) {
        if (this.f3104j == this.f3106l.length) {
            long[] jArr = this.f3105k;
            this.f3105k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f3106l;
            this.f3106l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f3105k;
        int i8 = this.f3104j;
        jArr2[i8] = j8;
        this.f3106l[i8] = this.f3103i;
        this.f3104j = i8 + 1;
    }

    public void c() {
        this.f3105k = Arrays.copyOf(this.f3105k, this.f3104j);
        this.f3106l = Arrays.copyOf(this.f3106l, this.f3104j);
    }

    public long f() {
        return e(this.f3102h);
    }

    public long g() {
        return e(1);
    }

    public b0.a i(long j8) {
        int iG = (int) (j8 / g());
        int iH = m0.h(this.f3106l, iG, true, true);
        if (this.f3106l[iH] == iG) {
            return new b0.a(h(iH));
        }
        c0 c0VarH = h(iH);
        int i8 = iH + 1;
        return i8 < this.f3105k.length ? new b0.a(c0VarH, h(i8)) : new b0.a(c0VarH);
    }

    public boolean j(int i8) {
        return this.f3096b == i8 || this.f3097c == i8;
    }

    public void k() {
        this.f3103i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f3106l, this.f3102h) >= 0;
    }

    public boolean m(m mVar) throws IOException {
        int i8 = this.f3101g;
        int iC = i8 - this.f3095a.c(mVar, i8, false);
        this.f3101g = iC;
        boolean z8 = iC == 0;
        if (z8) {
            if (this.f3100f > 0) {
                this.f3095a.f(f(), l() ? 1 : 0, this.f3100f, 0, null);
            }
            a();
        }
        return z8;
    }

    public void n(int i8) {
        this.f3100f = i8;
        this.f3101g = i8;
    }

    public void o(long j8) {
        int i8;
        if (this.f3104j == 0) {
            i8 = 0;
        } else {
            i8 = this.f3106l[m0.i(this.f3105k, j8, true, true)];
        }
        this.f3102h = i8;
    }
}
