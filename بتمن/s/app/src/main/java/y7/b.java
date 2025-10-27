package y7;

import com.google.gson.v;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.a0;
import okhttp3.u;
import x7.f;

/* loaded from: classes.dex */
final class b<T> implements f<T, a0> {

    /* renamed from: c, reason: collision with root package name */
    private static final u f19168c = u.b("application/json; charset=UTF-8");

    /* renamed from: d, reason: collision with root package name */
    private static final Charset f19169d = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final com.google.gson.f f19170a;

    /* renamed from: b, reason: collision with root package name */
    private final v<T> f19171b;

    b(com.google.gson.f fVar, v<T> vVar) {
        this.f19170a = fVar;
        this.f19171b = vVar;
    }

    @Override // x7.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 a(T t8) throws IOException {
        v7.c cVar = new v7.c();
        j3.c cVarP = this.f19170a.p(new OutputStreamWriter(cVar.N(), f19169d));
        this.f19171b.d(cVarP, t8);
        cVarP.close();
        return a0.c(f19168c, cVar.X());
    }
}
