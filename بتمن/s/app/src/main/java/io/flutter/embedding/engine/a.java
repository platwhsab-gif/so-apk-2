package io.flutter.embedding.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import io.flutter.embedding.engine.systemchannels.f;
import io.flutter.embedding.engine.systemchannels.g;
import io.flutter.embedding.engine.systemchannels.h;
import io.flutter.embedding.engine.systemchannels.i;
import io.flutter.embedding.engine.systemchannels.k;
import io.flutter.embedding.engine.systemchannels.l;
import io.flutter.embedding.engine.systemchannels.m;
import io.flutter.embedding.engine.systemchannels.n;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final FlutterJNI f12440a;

    /* renamed from: b, reason: collision with root package name */
    private final h5.a f12441b;

    /* renamed from: c, reason: collision with root package name */
    private final w4.a f12442c;

    /* renamed from: d, reason: collision with root package name */
    private final c f12443d;

    /* renamed from: e, reason: collision with root package name */
    private final j5.a f12444e;

    /* renamed from: f, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.a f12445f;

    /* renamed from: g, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.b f12446g;

    /* renamed from: h, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.d f12447h;

    /* renamed from: i, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.e f12448i;

    /* renamed from: j, reason: collision with root package name */
    private final f f12449j;

    /* renamed from: k, reason: collision with root package name */
    private final g f12450k;

    /* renamed from: l, reason: collision with root package name */
    private final h f12451l;

    /* renamed from: m, reason: collision with root package name */
    private final k f12452m;

    /* renamed from: n, reason: collision with root package name */
    private final i f12453n;

    /* renamed from: o, reason: collision with root package name */
    private final l f12454o;

    /* renamed from: p, reason: collision with root package name */
    private final m f12455p;

    /* renamed from: q, reason: collision with root package name */
    private final n f12456q;

    /* renamed from: r, reason: collision with root package name */
    private final l5.m f12457r;

    /* renamed from: s, reason: collision with root package name */
    private final Set<b> f12458s;

    /* renamed from: t, reason: collision with root package name */
    private final b f12459t;

    /* renamed from: io.flutter.embedding.engine.a$a, reason: collision with other inner class name */
    class C0135a implements b {
        C0135a() {
        }

        @Override // io.flutter.embedding.engine.a.b
        public void a() {
        }

        @Override // io.flutter.embedding.engine.a.b
        public void b() {
            u4.b.e("FlutterEngine", "onPreEngineRestart()");
            Iterator it = a.this.f12458s.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b();
            }
            a.this.f12457r.S();
            a.this.f12452m.g();
        }
    }

    public interface b {
        void a();

        void b();
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, y4.d dVar, FlutterJNI flutterJNI, l5.m mVar, String[] strArr, boolean z8) {
        this(context, dVar, flutterJNI, mVar, strArr, z8, false);
    }

    public a(Context context, y4.d dVar, FlutterJNI flutterJNI, l5.m mVar, String[] strArr, boolean z8, boolean z9) {
        AssetManager assets;
        this.f12458s = new HashSet();
        this.f12459t = new C0135a();
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        u4.a aVarE = u4.a.e();
        flutterJNI = flutterJNI == null ? aVarE.d().a() : flutterJNI;
        this.f12440a = flutterJNI;
        w4.a aVar = new w4.a(flutterJNI, assets);
        this.f12442c = aVar;
        aVar.p();
        x4.a aVarA = u4.a.e().a();
        this.f12445f = new io.flutter.embedding.engine.systemchannels.a(aVar, flutterJNI);
        io.flutter.embedding.engine.systemchannels.b bVar = new io.flutter.embedding.engine.systemchannels.b(aVar);
        this.f12446g = bVar;
        this.f12447h = new io.flutter.embedding.engine.systemchannels.d(aVar);
        this.f12448i = new io.flutter.embedding.engine.systemchannels.e(aVar);
        f fVar = new f(aVar);
        this.f12449j = fVar;
        this.f12450k = new g(aVar);
        this.f12451l = new h(aVar);
        this.f12453n = new i(aVar);
        this.f12452m = new k(aVar, z9);
        this.f12454o = new l(aVar);
        this.f12455p = new m(aVar);
        this.f12456q = new n(aVar);
        if (aVarA != null) {
            aVarA.e(bVar);
        }
        j5.a aVar2 = new j5.a(context, fVar);
        this.f12444e = aVar2;
        dVar = dVar == null ? aVarE.c() : dVar;
        if (!flutterJNI.isAttached()) {
            dVar.m(context.getApplicationContext());
            dVar.e(context, strArr);
        }
        flutterJNI.addEngineLifecycleListener(this.f12459t);
        flutterJNI.setPlatformViewsController(mVar);
        flutterJNI.setLocalizationPlugin(aVar2);
        flutterJNI.setDeferredComponentManager(aVarE.a());
        if (!flutterJNI.isAttached()) {
            e();
        }
        this.f12441b = new h5.a(flutterJNI);
        this.f12457r = mVar;
        mVar.M();
        this.f12443d = new c(context.getApplicationContext(), this, dVar);
        if (z8 && dVar.d()) {
            g5.a.a(this);
        }
    }

    public a(Context context, y4.d dVar, FlutterJNI flutterJNI, String[] strArr, boolean z8) {
        this(context, dVar, flutterJNI, new l5.m(), strArr, z8);
    }

    public a(Context context, String[] strArr) {
        this(context, null, null, strArr, true);
    }

    public a(Context context, String[] strArr, boolean z8, boolean z9) {
        this(context, null, null, new l5.m(), strArr, z8, z9);
    }

    private void e() {
        u4.b.e("FlutterEngine", "Attaching to JNI.");
        this.f12440a.attachToNative();
        if (!w()) {
            throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
        }
    }

    private boolean w() {
        return this.f12440a.isAttached();
    }

    public void d(b bVar) {
        this.f12458s.add(bVar);
    }

    public void f() {
        u4.b.e("FlutterEngine", "Destroying.");
        Iterator<b> it = this.f12458s.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f12443d.c();
        this.f12457r.O();
        this.f12442c.q();
        this.f12440a.removeEngineLifecycleListener(this.f12459t);
        this.f12440a.setDeferredComponentManager(null);
        this.f12440a.detachFromNativeAndReleaseResources();
        if (u4.a.e().a() != null) {
            u4.a.e().a().destroy();
            this.f12446g.c(null);
        }
    }

    public io.flutter.embedding.engine.systemchannels.a g() {
        return this.f12445f;
    }

    public b5.b h() {
        return this.f12443d;
    }

    public w4.a i() {
        return this.f12442c;
    }

    public io.flutter.embedding.engine.systemchannels.d j() {
        return this.f12447h;
    }

    public io.flutter.embedding.engine.systemchannels.e k() {
        return this.f12448i;
    }

    public j5.a l() {
        return this.f12444e;
    }

    public g m() {
        return this.f12450k;
    }

    public h n() {
        return this.f12451l;
    }

    public i o() {
        return this.f12453n;
    }

    public l5.m p() {
        return this.f12457r;
    }

    public a5.b q() {
        return this.f12443d;
    }

    public h5.a r() {
        return this.f12441b;
    }

    public k s() {
        return this.f12452m;
    }

    public l t() {
        return this.f12454o;
    }

    public m u() {
        return this.f12455p;
    }

    public n v() {
        return this.f12456q;
    }
}
