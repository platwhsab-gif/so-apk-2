package k2;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p2.m0;

/* loaded from: classes.dex */
final class h implements d2.h {

    /* renamed from: g, reason: collision with root package name */
    private final d f13997g;

    /* renamed from: h, reason: collision with root package name */
    private final long[] f13998h;

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, g> f13999i;

    /* renamed from: j, reason: collision with root package name */
    private final Map<String, e> f14000j;

    /* renamed from: k, reason: collision with root package name */
    private final Map<String, String> f14001k;

    public h(d dVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.f13997g = dVar;
        this.f14000j = map2;
        this.f14001k = map3;
        this.f13999i = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f13998h = dVar.j();
    }

    @Override // d2.h
    public int a(long j8) {
        int iE = m0.e(this.f13998h, j8, false, false);
        if (iE < this.f13998h.length) {
            return iE;
        }
        return -1;
    }

    @Override // d2.h
    public long c(int i8) {
        return this.f13998h[i8];
    }

    @Override // d2.h
    public List<d2.b> f(long j8) {
        return this.f13997g.h(j8, this.f13999i, this.f14000j, this.f14001k);
    }

    @Override // d2.h
    public int h() {
        return this.f13998h.length;
    }
}
