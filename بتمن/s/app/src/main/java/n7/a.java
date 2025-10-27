package n7;

import java.io.IOException;
import okhttp3.b0;
import okhttp3.t;
import okhttp3.w;
import okhttp3.z;

/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: a, reason: collision with root package name */
    public final w f15052a;

    public a(w wVar) {
        this.f15052a = wVar;
    }

    @Override // okhttp3.t
    public b0 a(t.a aVar) throws IOException {
        o7.g gVar = (o7.g) aVar;
        z zVarA = gVar.a();
        g gVarK = gVar.k();
        return gVar.j(zVarA, gVarK, gVarK.i(this.f15052a, aVar, !zVarA.f().equals("GET")), gVarK.d());
    }
}
