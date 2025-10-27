package o2;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import o2.i0;
import o2.p;

/* loaded from: classes.dex */
public final class k0<T> implements i0.e {

    /* renamed from: a, reason: collision with root package name */
    public final long f15212a;

    /* renamed from: b, reason: collision with root package name */
    public final p f15213b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15214c;

    /* renamed from: d, reason: collision with root package name */
    private final p0 f15215d;

    /* renamed from: e, reason: collision with root package name */
    private final a<? extends T> f15216e;

    /* renamed from: f, reason: collision with root package name */
    private volatile T f15217f;

    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public k0(l lVar, Uri uri, int i8, a<? extends T> aVar) {
        this(lVar, new p.b().i(uri).b(1).a(), i8, aVar);
    }

    public k0(l lVar, p pVar, int i8, a<? extends T> aVar) {
        this.f15215d = new p0(lVar);
        this.f15213b = pVar;
        this.f15214c = i8;
        this.f15216e = aVar;
        this.f15212a = u1.q.a();
    }

    @Override // o2.i0.e
    public final void a() throws IOException {
        this.f15215d.r();
        n nVar = new n(this.f15215d, this.f15213b);
        try {
            nVar.b();
            this.f15217f = this.f15216e.a((Uri) p2.a.e(this.f15215d.U0()), nVar);
        } finally {
            p2.m0.n(nVar);
        }
    }

    public long b() {
        return this.f15215d.o();
    }

    @Override // o2.i0.e
    public final void c() {
    }

    public Map<String, List<String>> d() {
        return this.f15215d.q();
    }

    public final T e() {
        return this.f15217f;
    }

    public Uri f() {
        return this.f15215d.p();
    }
}
