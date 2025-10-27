package l2;

import d2.h;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class b implements h {

    /* renamed from: h, reason: collision with root package name */
    public static final b f14265h = new b();

    /* renamed from: g, reason: collision with root package name */
    private final List<d2.b> f14266g;

    private b() {
        this.f14266g = Collections.emptyList();
    }

    public b(d2.b bVar) {
        this.f14266g = Collections.singletonList(bVar);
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
        return j8 >= 0 ? this.f14266g : Collections.emptyList();
    }

    @Override // d2.h
    public int h() {
        return 1;
    }
}
