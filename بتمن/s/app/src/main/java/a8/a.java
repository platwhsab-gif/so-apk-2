package a8;

import a5.a;
import android.app.Activity;
import androidx.appcompat.app.d;
import b5.c;
import i5.j;
import i5.k;
import vn.hunghd.flutter.plugins.imagecropper.b;

/* loaded from: classes.dex */
public class a implements k.c, a5.a, b5.a {

    /* renamed from: g, reason: collision with root package name */
    private b f374g;

    /* renamed from: h, reason: collision with root package name */
    private c f375h;

    static {
        d.A(true);
    }

    private void g(i5.c cVar) {
        new k(cVar, "plugins.hunghd.vn/image_cropper").e(this);
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        if (jVar.f12313a.equals("cropImage")) {
            this.f374g.g(jVar, dVar);
        }
    }

    @Override // b5.a
    public void a() {
        b();
    }

    @Override // b5.a
    public void b() {
        this.f375h.i(this.f374g);
        this.f375h = null;
        this.f374g = null;
    }

    @Override // a5.a
    public void c(a.b bVar) {
        g(bVar.b());
    }

    @Override // b5.a
    public void d(c cVar) {
        e(cVar.e());
        this.f375h = cVar;
        cVar.a(this.f374g);
    }

    public b e(Activity activity) {
        b bVar = new b(activity);
        this.f374g = bVar;
        return bVar;
    }

    @Override // b5.a
    public void f(c cVar) {
        d(cVar);
    }

    @Override // a5.a
    public void j(a.b bVar) {
    }
}
