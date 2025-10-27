package r5;

import a5.a;
import android.content.Context;
import i5.c;
import i5.k;

/* loaded from: classes.dex */
public class b implements a5.a {

    /* renamed from: g, reason: collision with root package name */
    private k f16387g;

    /* renamed from: h, reason: collision with root package name */
    private a f16388h;

    private void a(c cVar, Context context) {
        this.f16387g = new k(cVar, "plugins.flutter.io/shared_preferences_android");
        a aVar = new a(context);
        this.f16388h = aVar;
        this.f16387g.e(aVar);
    }

    private void b() {
        this.f16388h.f();
        this.f16388h = null;
        this.f16387g.e(null);
        this.f16387g = null;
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
