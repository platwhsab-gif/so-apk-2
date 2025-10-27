package w1;

import v0.r1;

/* loaded from: classes.dex */
public abstract class a extends n {

    /* renamed from: k, reason: collision with root package name */
    public final long f18228k;

    /* renamed from: l, reason: collision with root package name */
    public final long f18229l;

    /* renamed from: m, reason: collision with root package name */
    private c f18230m;

    /* renamed from: n, reason: collision with root package name */
    private int[] f18231n;

    public a(o2.l lVar, o2.p pVar, r1 r1Var, int i8, Object obj, long j8, long j9, long j10, long j11, long j12) {
        super(lVar, pVar, r1Var, i8, obj, j8, j9, j12);
        this.f18228k = j10;
        this.f18229l = j11;
    }

    public final int i(int i8) {
        return ((int[]) p2.a.h(this.f18231n))[i8];
    }

    protected final c j() {
        return (c) p2.a.h(this.f18230m);
    }

    public void k(c cVar) {
        this.f18230m = cVar;
        this.f18231n = cVar.a();
    }
}
