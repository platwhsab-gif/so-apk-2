package o7;

import java.io.IOException;
import java.util.List;
import okhttp3.a0;
import okhttp3.b0;
import okhttp3.l;
import okhttp3.t;
import okhttp3.u;
import okhttp3.z;

/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    private final l f15416a;

    public a(l lVar) {
        this.f15416a = lVar;
    }

    private String b(List<okhttp3.k> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 > 0) {
                sb.append("; ");
            }
            okhttp3.k kVar = list.get(i8);
            sb.append(kVar.c());
            sb.append('=');
            sb.append(kVar.k());
        }
        return sb.toString();
    }

    @Override // okhttp3.t
    public b0 a(t.a aVar) throws IOException {
        z zVarA = aVar.a();
        z.a aVarG = zVarA.g();
        a0 a0VarA = zVarA.a();
        if (a0VarA != null) {
            u uVarB = a0VarA.b();
            if (uVarB != null) {
                aVarG.c("Content-Type", uVarB.toString());
            }
            long jA = a0VarA.a();
            if (jA != -1) {
                aVarG.c("Content-Length", Long.toString(jA));
                aVarG.f("Transfer-Encoding");
            } else {
                aVarG.c("Transfer-Encoding", "chunked");
                aVarG.f("Content-Length");
            }
        }
        boolean z8 = false;
        if (zVarA.c("Host") == null) {
            aVarG.c("Host", l7.c.r(zVarA.i(), false));
        }
        if (zVarA.c("Connection") == null) {
            aVarG.c("Connection", "Keep-Alive");
        }
        if (zVarA.c("Accept-Encoding") == null && zVarA.c("Range") == null) {
            z8 = true;
            aVarG.c("Accept-Encoding", "gzip");
        }
        List<okhttp3.k> listB = this.f15416a.b(zVarA.i());
        if (!listB.isEmpty()) {
            aVarG.c("Cookie", b(listB));
        }
        if (zVarA.c("User-Agent") == null) {
            aVarG.c("User-Agent", l7.d.a());
        }
        b0 b0VarD = aVar.d(aVarG.b());
        e.e(this.f15416a, zVarA.i(), b0VarD.o());
        b0.a aVarP = b0VarD.u().p(zVarA);
        if (z8 && "gzip".equalsIgnoreCase(b0VarD.h("Content-Encoding")) && e.c(b0VarD)) {
            v7.j jVar = new v7.j(b0VarD.a().r());
            aVarP.j(b0VarD.o().f().f("Content-Encoding").f("Content-Length").e());
            aVarP.b(new h(b0VarD.h("Content-Type"), -1L, v7.l.b(jVar)));
        }
        return aVarP.c();
    }
}
