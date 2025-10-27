package u1;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class c implements f0 {

    /* renamed from: a, reason: collision with root package name */
    private final a1.r f16731a;

    /* renamed from: b, reason: collision with root package name */
    private a1.l f16732b;

    /* renamed from: c, reason: collision with root package name */
    private a1.m f16733c;

    public c(a1.r rVar) {
        this.f16731a = rVar;
    }

    @Override // u1.f0
    public void a() {
        a1.l lVar = this.f16732b;
        if (lVar != null) {
            lVar.a();
            this.f16732b = null;
        }
        this.f16733c = null;
    }

    @Override // u1.f0
    public int b(a1.a0 a0Var) throws IOException {
        return ((a1.l) p2.a.e(this.f16732b)).f((a1.m) p2.a.e(this.f16733c), a0Var);
    }

    @Override // u1.f0
    public void c(long j8, long j9) {
        ((a1.l) p2.a.e(this.f16732b)).c(j8, j9);
    }

    @Override // u1.f0
    public void d(o2.i iVar, Uri uri, Map<String, List<String>> map, long j8, long j9, a1.n nVar) throws IOException {
        a1.f fVar = new a1.f(iVar, j8, j9);
        this.f16733c = fVar;
        if (this.f16732b != null) {
            return;
        }
        a1.l[] lVarArrB = this.f16731a.b(uri, map);
        if (lVarArrB.length == 1) {
            this.f16732b = lVarArrB[0];
        } else {
            int length = lVarArrB.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                a1.l lVar = lVarArrB[i8];
                try {
                } catch (EOFException unused) {
                    if (this.f16732b != null || fVar.getPosition() == j8) {
                    }
                } catch (Throwable th) {
                    p2.a.f(this.f16732b != null || fVar.getPosition() == j8);
                    fVar.k();
                    throw th;
                }
                if (lVar.h(fVar)) {
                    this.f16732b = lVar;
                    p2.a.f(true);
                    fVar.k();
                    break;
                } else {
                    boolean z8 = this.f16732b != null || fVar.getPosition() == j8;
                    p2.a.f(z8);
                    fVar.k();
                    i8++;
                }
            }
            if (this.f16732b == null) {
                throw new z0("None of the available extractors (" + p2.m0.M(lVarArrB) + ") could read the stream.", (Uri) p2.a.e(uri));
            }
        }
        this.f16732b.d(nVar);
    }

    @Override // u1.f0
    public long e() {
        a1.m mVar = this.f16733c;
        if (mVar != null) {
            return mVar.getPosition();
        }
        return -1L;
    }

    @Override // u1.f0
    public void f() {
        a1.l lVar = this.f16732b;
        if (lVar instanceof h1.f) {
            ((h1.f) lVar).k();
        }
    }
}
