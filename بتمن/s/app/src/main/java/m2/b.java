package m2;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class b implements d2.h {

    /* renamed from: g, reason: collision with root package name */
    private final List<d2.b> f14619g;

    public b(List<d2.b> list) {
        this.f14619g = Collections.unmodifiableList(list);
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
        return j8 >= 0 ? this.f14619g : Collections.emptyList();
    }

    @Override // d2.h
    public int h() {
        return 1;
    }
}
