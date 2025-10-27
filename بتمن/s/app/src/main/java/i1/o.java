package i1;

import v0.r1;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f12184a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12185b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12186c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12187d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12188e;

    /* renamed from: f, reason: collision with root package name */
    public final r1 f12189f;

    /* renamed from: g, reason: collision with root package name */
    public final int f12190g;

    /* renamed from: h, reason: collision with root package name */
    public final long[] f12191h;

    /* renamed from: i, reason: collision with root package name */
    public final long[] f12192i;

    /* renamed from: j, reason: collision with root package name */
    public final int f12193j;

    /* renamed from: k, reason: collision with root package name */
    private final p[] f12194k;

    public o(int i8, int i9, long j8, long j9, long j10, r1 r1Var, int i10, p[] pVarArr, int i11, long[] jArr, long[] jArr2) {
        this.f12184a = i8;
        this.f12185b = i9;
        this.f12186c = j8;
        this.f12187d = j9;
        this.f12188e = j10;
        this.f12189f = r1Var;
        this.f12190g = i10;
        this.f12194k = pVarArr;
        this.f12193j = i11;
        this.f12191h = jArr;
        this.f12192i = jArr2;
    }

    public p a(int i8) {
        p[] pVarArr = this.f12194k;
        if (pVarArr == null) {
            return null;
        }
        return pVarArr[i8];
    }
}
