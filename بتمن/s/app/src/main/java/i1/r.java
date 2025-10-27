package i1;

import p2.m0;

/* loaded from: classes.dex */
final class r {

    /* renamed from: a, reason: collision with root package name */
    public final o f12218a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12219b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f12220c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f12221d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12222e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f12223f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f12224g;

    /* renamed from: h, reason: collision with root package name */
    public final long f12225h;

    public r(o oVar, long[] jArr, int[] iArr, int i8, long[] jArr2, int[] iArr2, long j8) {
        p2.a.a(iArr.length == jArr2.length);
        p2.a.a(jArr.length == jArr2.length);
        p2.a.a(iArr2.length == jArr2.length);
        this.f12218a = oVar;
        this.f12220c = jArr;
        this.f12221d = iArr;
        this.f12222e = i8;
        this.f12223f = jArr2;
        this.f12224g = iArr2;
        this.f12225h = j8;
        this.f12219b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j8) {
        for (int i8 = m0.i(this.f12223f, j8, true, false); i8 >= 0; i8--) {
            if ((this.f12224g[i8] & 1) != 0) {
                return i8;
            }
        }
        return -1;
    }

    public int b(long j8) {
        for (int iE = m0.e(this.f12223f, j8, true, false); iE < this.f12223f.length; iE++) {
            if ((this.f12224g[iE] & 1) != 0) {
                return iE;
            }
        }
        return -1;
    }
}
