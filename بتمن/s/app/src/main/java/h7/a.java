package h7;

import android.app.Activity;
import android.content.Intent;
import i5.j;
import i5.k;
import me.appeditor.libs.tapsell.TapsellComponent;
import me.appeditor.libs.webview.d;

/* loaded from: classes.dex */
public class a implements k.c {

    /* renamed from: k, reason: collision with root package name */
    public final Activity f12033k;

    /* renamed from: p, reason: collision with root package name */
    public io.flutter.embedding.engine.a f12038p;

    /* renamed from: r, reason: collision with root package name */
    public k f12040r;

    /* renamed from: q, reason: collision with root package name */
    public final String f12039q = "me.appeditor.libs/api";

    /* renamed from: g, reason: collision with root package name */
    private final j7.b f12029g = new j7.b(this);

    /* renamed from: h, reason: collision with root package name */
    private final j7.a f12030h = new j7.a(this);

    /* renamed from: i, reason: collision with root package name */
    private final i7.a f12031i = new i7.a(this);

    /* renamed from: j, reason: collision with root package name */
    private final b f12032j = new b(this);

    /* renamed from: l, reason: collision with root package name */
    private final d f12034l = new d(this);

    /* renamed from: m, reason: collision with root package name */
    private final k7.a f12035m = new k7.a(this);

    /* renamed from: n, reason: collision with root package name */
    private final TapsellComponent f12036n = new TapsellComponent(this);

    /* renamed from: o, reason: collision with root package name */
    private final me.appeditor.libs.tapsell.a f12037o = new me.appeditor.libs.tapsell.a(this);

    public a(Activity activity, io.flutter.embedding.engine.a aVar) {
        this.f12033k = activity;
        this.f12038p = aVar;
        a();
    }

    private void a() {
        k kVar = new k(this.f12038p.i().l(), "me.appeditor.libs/api");
        this.f12040r = kVar;
        kVar.e(this);
        this.f12038p.q().a(this.f12034l);
        this.f12038p.q().a(this.f12035m);
        this.f12038p.q().a(this.f12037o);
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        String str = jVar.f12313a;
        str.hashCode();
        switch (str) {
            case "tapsell":
                this.f12036n.d(jVar, dVar);
                break;
            case "common":
                this.f12032j.i(jVar, dVar);
                break;
            case "payment":
                this.f12029g.c(jVar, dVar);
                break;
            case "hamrahpay":
                this.f12030h.e(jVar, dVar);
                break;
            case "media":
                this.f12031i.d(jVar, dVar);
                break;
            default:
                dVar.c();
                break;
        }
    }

    public void b(int i8, int i9, Intent intent) {
        this.f12029g.a(i8, i9, intent);
        this.f12034l.b(i8, i9, intent);
        this.f12032j.e(i8, i9, intent);
    }

    public void c() {
        this.f12029g.b();
        this.f12031i.a();
        this.f12034l.a();
        this.f12035m.a();
    }

    public void d(Intent intent) {
        this.f12030h.b(intent);
    }

    public void e() {
        this.f12031i.b();
    }

    public void f(int i8, String[] strArr, int[] iArr) {
        this.f12032j.f(i8, strArr, iArr);
        this.f12030h.c(i8, strArr, iArr);
    }

    public void g() {
        this.f12031i.c();
    }
}
