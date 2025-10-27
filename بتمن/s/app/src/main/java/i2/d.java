package i2;

import d2.h;
import java.util.Collections;
import java.util.List;
import p2.m0;

/* loaded from: classes.dex */
final class d implements h {

    /* renamed from: g, reason: collision with root package name */
    private final List<List<d2.b>> f12264g;

    /* renamed from: h, reason: collision with root package name */
    private final List<Long> f12265h;

    public d(List<List<d2.b>> list, List<Long> list2) {
        this.f12264g = list;
        this.f12265h = list2;
    }

    @Override // d2.h
    public int a(long j8) {
        int iD = m0.d(this.f12265h, Long.valueOf(j8), false, false);
        if (iD < this.f12265h.size()) {
            return iD;
        }
        return -1;
    }

    @Override // d2.h
    public long c(int i8) {
        p2.a.a(i8 >= 0);
        p2.a.a(i8 < this.f12265h.size());
        return this.f12265h.get(i8).longValue();
    }

    @Override // d2.h
    public List<d2.b> f(long j8) {
        int iF = m0.f(this.f12265h, Long.valueOf(j8), true, false);
        return iF == -1 ? Collections.emptyList() : this.f12264g.get(iF);
    }

    @Override // d2.h
    public int h() {
        return this.f12265h.size();
    }
}
