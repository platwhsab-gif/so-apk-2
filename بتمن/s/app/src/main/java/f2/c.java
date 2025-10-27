package f2;

import d2.h;
import java.util.List;

/* loaded from: classes.dex */
final class c implements h {

    /* renamed from: g, reason: collision with root package name */
    private final List<d2.b> f11552g;

    public c(List<d2.b> list) {
        this.f11552g = list;
    }

    @Override // d2.h
    public int a(long j8) {
        return -1;
    }

    @Override // d2.h
    public long c(int i8) {
        return 0L;
    }

    @Override // d2.h
    public List<d2.b> f(long j8) {
        return this.f11552g;
    }

    @Override // d2.h
    public int h() {
        return 1;
    }
}
