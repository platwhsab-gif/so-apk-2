package w1;

import v0.r1;

/* loaded from: classes.dex */
public abstract class n extends f {

    /* renamed from: j, reason: collision with root package name */
    public final long f18304j;

    public n(o2.l lVar, o2.p pVar, r1 r1Var, int i8, Object obj, long j8, long j9, long j10) {
        super(lVar, pVar, 1, r1Var, i8, obj, j8, j9);
        p2.a.e(r1Var);
        this.f18304j = j10;
    }

    public long g() {
        long j8 = this.f18304j;
        if (j8 != -1) {
            return 1 + j8;
        }
        return -1L;
    }

    public abstract boolean h();
}
