package e2;

import d2.h;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class g implements h {

    /* renamed from: g, reason: collision with root package name */
    private final List<d2.b> f11350g;

    public g(List<d2.b> list) {
        this.f11350g = list;
    }

    @Override // d2.h
    public int a(long j8) {
        return j8 < 0 ? 0 : -1;
    }

    @Override // d2.h
    public long c(int i8) {
        p2.a.a(i8 == 0);
        return 0L;
    }

    @Override // d2.h
    public List<d2.b> f(long j8) {
        return j8 >= 0 ? this.f11350g : Collections.emptyList();
    }

    @Override // d2.h
    public int h() {
        return 1;
    }
}
