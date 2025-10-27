package a2;

import com.google.android.exoplayer2.offline.StreamKey;
import java.util.List;
import o2.k0;

/* loaded from: classes.dex */
public final class e implements k {

    /* renamed from: a, reason: collision with root package name */
    private final k f243a;

    /* renamed from: b, reason: collision with root package name */
    private final List<StreamKey> f244b;

    public e(k kVar, List<StreamKey> list) {
        this.f243a = kVar;
        this.f244b = list;
    }

    @Override // a2.k
    public k0.a<i> a(h hVar, g gVar) {
        return new t1.b(this.f243a.a(hVar, gVar), this.f244b);
    }

    @Override // a2.k
    public k0.a<i> b() {
        return new t1.b(this.f243a.b(), this.f244b);
    }
}
