package t4;

import a5.a;
import kotlin.jvm.internal.i;
import t4.a;

/* loaded from: classes.dex */
public final class g implements a5.a, a.c, b5.a {

    /* renamed from: g, reason: collision with root package name */
    private f f16600g;

    @Override // b5.a
    public void a() {
        b();
    }

    @Override // b5.a
    public void b() {
        f fVar = this.f16600g;
        if (fVar == null) {
            return;
        }
        fVar.c(null);
    }

    @Override // a5.a
    public void c(a.b flutterPluginBinding) {
        i.e(flutterPluginBinding, "flutterPluginBinding");
        d.f(flutterPluginBinding.b(), this);
        this.f16600g = new f();
    }

    @Override // b5.a
    public void d(b5.c binding) {
        i.e(binding, "binding");
        f fVar = this.f16600g;
        if (fVar == null) {
            return;
        }
        fVar.c(binding.e());
    }

    @Override // t4.a.c
    public void e(a.b bVar) throws e {
        f fVar = this.f16600g;
        i.c(fVar);
        i.c(bVar);
        fVar.d(bVar);
    }

    @Override // b5.a
    public void f(b5.c binding) {
        i.e(binding, "binding");
        d(binding);
    }

    @Override // t4.a.c
    public a.C0201a isEnabled() {
        f fVar = this.f16600g;
        i.c(fVar);
        return fVar.b();
    }

    @Override // a5.a
    public void j(a.b binding) {
        i.e(binding, "binding");
        d.f(binding.b(), null);
        this.f16600g = null;
    }
}
