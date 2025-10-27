package o7;

import java.io.IOException;
import java.util.List;
import okhttp3.b0;
import okhttp3.o;
import okhttp3.t;
import okhttp3.z;

/* loaded from: classes.dex */
public final class g implements t.a {

    /* renamed from: a, reason: collision with root package name */
    private final List<t> f15424a;

    /* renamed from: b, reason: collision with root package name */
    private final n7.g f15425b;

    /* renamed from: c, reason: collision with root package name */
    private final c f15426c;

    /* renamed from: d, reason: collision with root package name */
    private final n7.c f15427d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15428e;

    /* renamed from: f, reason: collision with root package name */
    private final z f15429f;

    /* renamed from: g, reason: collision with root package name */
    private final okhttp3.d f15430g;

    /* renamed from: h, reason: collision with root package name */
    private final o f15431h;

    /* renamed from: i, reason: collision with root package name */
    private final int f15432i;

    /* renamed from: j, reason: collision with root package name */
    private final int f15433j;

    /* renamed from: k, reason: collision with root package name */
    private final int f15434k;

    /* renamed from: l, reason: collision with root package name */
    private int f15435l;

    public g(List<t> list, n7.g gVar, c cVar, n7.c cVar2, int i8, z zVar, okhttp3.d dVar, o oVar, int i9, int i10, int i11) {
        this.f15424a = list;
        this.f15427d = cVar2;
        this.f15425b = gVar;
        this.f15426c = cVar;
        this.f15428e = i8;
        this.f15429f = zVar;
        this.f15430g = dVar;
        this.f15431h = oVar;
        this.f15432i = i9;
        this.f15433j = i10;
        this.f15434k = i11;
    }

    @Override // okhttp3.t.a
    public z a() {
        return this.f15429f;
    }

    @Override // okhttp3.t.a
    public int b() {
        return this.f15433j;
    }

    @Override // okhttp3.t.a
    public int c() {
        return this.f15434k;
    }

    @Override // okhttp3.t.a
    public b0 d(z zVar) throws IOException {
        return j(zVar, this.f15425b, this.f15426c, this.f15427d);
    }

    @Override // okhttp3.t.a
    public okhttp3.h e() {
        return this.f15427d;
    }

    @Override // okhttp3.t.a
    public int f() {
        return this.f15432i;
    }

    public okhttp3.d g() {
        return this.f15430g;
    }

    public o h() {
        return this.f15431h;
    }

    public c i() {
        return this.f15426c;
    }

    public b0 j(z zVar, n7.g gVar, c cVar, n7.c cVar2) throws IOException {
        if (this.f15428e >= this.f15424a.size()) {
            throw new AssertionError();
        }
        this.f15435l++;
        if (this.f15426c != null && !this.f15427d.t(zVar.i())) {
            throw new IllegalStateException("network interceptor " + this.f15424a.get(this.f15428e - 1) + " must retain the same host and port");
        }
        if (this.f15426c != null && this.f15435l > 1) {
            throw new IllegalStateException("network interceptor " + this.f15424a.get(this.f15428e - 1) + " must call proceed() exactly once");
        }
        g gVar2 = new g(this.f15424a, gVar, cVar, cVar2, this.f15428e + 1, zVar, this.f15430g, this.f15431h, this.f15432i, this.f15433j, this.f15434k);
        t tVar = this.f15424a.get(this.f15428e);
        b0 b0VarA = tVar.a(gVar2);
        if (cVar != null && this.f15428e + 1 < this.f15424a.size() && gVar2.f15435l != 1) {
            throw new IllegalStateException("network interceptor " + tVar + " must call proceed() exactly once");
        }
        if (b0VarA == null) {
            throw new NullPointerException("interceptor " + tVar + " returned null");
        }
        if (b0VarA.a() != null) {
            return b0VarA;
        }
        throw new IllegalStateException("interceptor " + tVar + " returned a response with no body");
    }

    public n7.g k() {
        return this.f15425b;
    }
}
