package j1;

import a1.e0;
import a1.l;
import a1.m;
import a1.n;
import a1.q;
import a1.r;
import android.net.Uri;
import java.io.IOException;
import java.util.Map;
import p2.a0;
import v0.m2;

/* loaded from: classes.dex */
public class d implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final r f13433d = new r() { // from class: j1.c
        @Override // a1.r
        public final l[] a() {
            return d.e();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private n f13434a;

    /* renamed from: b, reason: collision with root package name */
    private i f13435b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13436c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l[] e() {
        return new l[]{new d()};
    }

    private static a0 g(a0 a0Var) {
        a0Var.O(0);
        return a0Var;
    }

    private boolean i(m mVar) throws IOException {
        i hVar;
        f fVar = new f();
        if (fVar.a(mVar, true) && (fVar.f13443b & 2) == 2) {
            int iMin = Math.min(fVar.f13450i, 8);
            a0 a0Var = new a0(iMin);
            mVar.n(a0Var.d(), 0, iMin);
            if (b.p(g(a0Var))) {
                hVar = new b();
            } else if (j.r(g(a0Var))) {
                hVar = new j();
            } else if (h.p(g(a0Var))) {
                hVar = new h();
            }
            this.f13435b = hVar;
            return true;
        }
        return false;
    }

    @Override // a1.l
    public void a() {
    }

    @Override // a1.l
    public void c(long j8, long j9) {
        i iVar = this.f13435b;
        if (iVar != null) {
            iVar.m(j8, j9);
        }
    }

    @Override // a1.l
    public void d(n nVar) {
        this.f13434a = nVar;
    }

    @Override // a1.l
    public int f(m mVar, a1.a0 a0Var) throws IOException {
        p2.a.h(this.f13434a);
        if (this.f13435b == null) {
            if (!i(mVar)) {
                throw m2.a("Failed to determine bitstream type", null);
            }
            mVar.k();
        }
        if (!this.f13436c) {
            e0 e0VarD = this.f13434a.d(0, 1);
            this.f13434a.o();
            this.f13435b.d(this.f13434a, e0VarD);
            this.f13436c = true;
        }
        return this.f13435b.g(mVar, a0Var);
    }

    @Override // a1.l
    public boolean h(m mVar) throws IOException {
        try {
            return i(mVar);
        } catch (m2 unused) {
            return false;
        }
    }
}
