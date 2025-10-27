package w1;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import o2.i0;
import o2.p0;
import u1.q;
import v0.r1;

/* loaded from: classes.dex */
public abstract class f implements i0.e {

    /* renamed from: a, reason: collision with root package name */
    public final long f18256a = q.a();

    /* renamed from: b, reason: collision with root package name */
    public final o2.p f18257b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18258c;

    /* renamed from: d, reason: collision with root package name */
    public final r1 f18259d;

    /* renamed from: e, reason: collision with root package name */
    public final int f18260e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f18261f;

    /* renamed from: g, reason: collision with root package name */
    public final long f18262g;

    /* renamed from: h, reason: collision with root package name */
    public final long f18263h;

    /* renamed from: i, reason: collision with root package name */
    protected final p0 f18264i;

    public f(o2.l lVar, o2.p pVar, int i8, r1 r1Var, int i9, Object obj, long j8, long j9) {
        this.f18264i = new p0(lVar);
        this.f18257b = (o2.p) p2.a.e(pVar);
        this.f18258c = i8;
        this.f18259d = r1Var;
        this.f18260e = i9;
        this.f18261f = obj;
        this.f18262g = j8;
        this.f18263h = j9;
    }

    public final long b() {
        return this.f18264i.o();
    }

    public final long d() {
        return this.f18263h - this.f18262g;
    }

    public final Map<String, List<String>> e() {
        return this.f18264i.q();
    }

    public final Uri f() {
        return this.f18264i.p();
    }
}
