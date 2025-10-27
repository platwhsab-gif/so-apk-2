package j2;

import d2.h;
import java.util.Collections;
import java.util.List;
import p2.m0;

/* loaded from: classes.dex */
final class b implements h {

    /* renamed from: g, reason: collision with root package name */
    private final d2.b[] f13485g;

    /* renamed from: h, reason: collision with root package name */
    private final long[] f13486h;

    public b(d2.b[] bVarArr, long[] jArr) {
        this.f13485g = bVarArr;
        this.f13486h = jArr;
    }

    @Override // d2.h
    public int a(long j8) {
        int iE = m0.e(this.f13486h, j8, false, false);
        if (iE < this.f13486h.length) {
            return iE;
        }
        return -1;
    }

    @Override // d2.h
    public long c(int i8) {
        p2.a.a(i8 >= 0);
        p2.a.a(i8 < this.f13486h.length);
        return this.f13486h[i8];
    }

    @Override // d2.h
    public List<d2.b> f(long j8) {
        int i8 = m0.i(this.f13486h, j8, true, false);
        if (i8 != -1) {
            d2.b[] bVarArr = this.f13485g;
            if (bVarArr[i8] != d2.b.f11128x) {
                return Collections.singletonList(bVarArr[i8]);
            }
        }
        return Collections.emptyList();
    }

    @Override // d2.h
    public int h() {
        return this.f13486h.length;
    }
}
