package j4;

import a5.a;
import android.content.Context;
import i5.k;
import io.flutter.embedding.engine.a;

/* loaded from: classes.dex */
public class f implements a5.a {

    /* renamed from: g, reason: collision with root package name */
    private k f13541g;

    /* renamed from: h, reason: collision with root package name */
    private g f13542h;

    class a implements a.b {
        a() {
        }

        @Override // io.flutter.embedding.engine.a.b
        public void a() {
        }

        @Override // io.flutter.embedding.engine.a.b
        public void b() {
            f.this.f13542h.a();
        }
    }

    @Override // a5.a
    public void c(a.b bVar) {
        Context contextA = bVar.a();
        i5.c cVarB = bVar.b();
        this.f13542h = new g(contextA, cVarB);
        k kVar = new k(cVarB, "com.ryanheise.just_audio.methods");
        this.f13541g = kVar;
        kVar.e(this.f13542h);
        bVar.d().d(new a());
    }

    @Override // a5.a
    public void j(a.b bVar) {
        this.f13542h.a();
        this.f13542h = null;
        this.f13541g.e(null);
    }
}
