package io.flutter.plugins.webviewflutter;

import a5.a;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import io.flutter.plugins.webviewflutter.e;
import io.flutter.plugins.webviewflutter.h;
import io.flutter.plugins.webviewflutter.i2;
import io.flutter.plugins.webviewflutter.o2;
import io.flutter.plugins.webviewflutter.q3;
import io.flutter.plugins.webviewflutter.s2;
import io.flutter.plugins.webviewflutter.v2;
import io.flutter.plugins.webviewflutter.w2;
import io.flutter.plugins.webviewflutter.y2;

/* loaded from: classes.dex */
public class o3 implements a5.a, b5.a {

    /* renamed from: g, reason: collision with root package name */
    private i2 f12853g;

    /* renamed from: h, reason: collision with root package name */
    private a.b f12854h;

    /* renamed from: i, reason: collision with root package name */
    private q3 f12855i;

    /* renamed from: j, reason: collision with root package name */
    private o2 f12856j;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(long j8) {
    }

    private void h(i5.c cVar, l5.f fVar, Context context, View view, h hVar) {
        i2 i2VarI = i2.i(new i2.a() { // from class: io.flutter.plugins.webviewflutter.n3
            @Override // io.flutter.plugins.webviewflutter.i2.a
            public final void a(long j8) {
                o3.g(j8);
            }
        });
        this.f12853g = i2VarI;
        fVar.a("plugins.flutter.io/webview", new j(i2VarI));
        this.f12855i = new q3(this.f12853g, new q3.d(), context, view);
        this.f12856j = new o2(this.f12853g, new o2.a(), new n2(cVar, this.f12853g), new Handler(context.getMainLooper()));
        f2.b0(cVar, this.f12855i);
        z.d(cVar, this.f12856j);
        e1.d(cVar, new y2(this.f12853g, new y2.c(), new x2(cVar, this.f12853g)));
        d0.d(cVar, new s2(this.f12853g, new s2.a(), new r2(cVar, this.f12853g)));
        s.d(cVar, new e(this.f12853g, new e.a(), new d(cVar, this.f12853g)));
        s0.D(cVar, new v2(this.f12853g, new v2.a()));
        v.f(cVar, new i(hVar));
        n.f(cVar, new b());
        v0.f(cVar, new w2(this.f12853g, new w2.a()));
    }

    private void i(Context context) {
        this.f12855i.A(context);
        this.f12856j.b(new Handler(context.getMainLooper()));
    }

    @Override // b5.a
    public void a() {
        i(this.f12854h.a());
    }

    @Override // b5.a
    public void b() {
        i(this.f12854h.a());
    }

    @Override // a5.a
    public void c(a.b bVar) {
        this.f12854h = bVar;
        h(bVar.b(), bVar.e(), bVar.a(), null, new h.a(bVar.a().getAssets(), bVar.c()));
    }

    @Override // b5.a
    public void d(b5.c cVar) {
        i(cVar.e());
    }

    @Override // b5.a
    public void f(b5.c cVar) {
        i(cVar.e());
    }

    @Override // a5.a
    public void j(a.b bVar) {
        this.f12853g.e();
    }
}
