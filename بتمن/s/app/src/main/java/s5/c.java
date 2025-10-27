package s5;

import a5.a;
import android.util.Log;

/* loaded from: classes.dex */
public final class c implements a5.a, b5.a {

    /* renamed from: g, reason: collision with root package name */
    private a f16478g;

    /* renamed from: h, reason: collision with root package name */
    private b f16479h;

    @Override // b5.a
    public void a() {
        b();
    }

    @Override // b5.a
    public void b() {
        if (this.f16478g == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            this.f16479h.d(null);
        }
    }

    @Override // a5.a
    public void c(a.b bVar) {
        b bVar2 = new b(bVar.a(), null);
        this.f16479h = bVar2;
        a aVar = new a(bVar2);
        this.f16478g = aVar;
        aVar.e(bVar.b());
    }

    @Override // b5.a
    public void d(b5.c cVar) {
        if (this.f16478g == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            this.f16479h.d(cVar.e());
        }
    }

    @Override // b5.a
    public void f(b5.c cVar) {
        d(cVar);
    }

    @Override // a5.a
    public void j(a.b bVar) {
        a aVar = this.f16478g;
        if (aVar == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
            return;
        }
        aVar.f();
        this.f16478g = null;
        this.f16479h = null;
    }
}
