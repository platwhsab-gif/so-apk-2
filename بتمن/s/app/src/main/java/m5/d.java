package m5;

import a5.a;
import android.content.Context;
import android.net.ConnectivityManager;
import i5.k;

/* loaded from: classes.dex */
public class d implements a5.a {

    /* renamed from: g, reason: collision with root package name */
    private k f14691g;

    /* renamed from: h, reason: collision with root package name */
    private i5.d f14692h;

    private void a(i5.c cVar, Context context) {
        this.f14691g = new k(cVar, "plugins.flutter.io/connectivity");
        this.f14692h = new i5.d(cVar, "plugins.flutter.io/connectivity_status");
        a aVar = new a((ConnectivityManager) context.getSystemService("connectivity"));
        c cVar2 = new c(aVar);
        b bVar = new b(context, aVar);
        this.f14691g.e(cVar2);
        this.f14692h.d(bVar);
    }

    private void b() {
        this.f14691g.e(null);
        this.f14692h.d(null);
        this.f14691g = null;
        this.f14692h = null;
    }

    @Override // a5.a
    public void c(a.b bVar) {
        a(bVar.b(), bVar.a());
    }

    @Override // a5.a
    public void j(a.b bVar) {
        b();
    }
}
