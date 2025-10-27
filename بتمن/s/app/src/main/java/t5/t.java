package t5;

import a5.a;
import android.content.Context;
import android.os.Build;
import android.util.LongSparseArray;
import io.flutter.view.d;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HttpsURLConnection;
import t5.b;

/* loaded from: classes.dex */
public class t implements a5.a, b.InterfaceC0202b {

    /* renamed from: h, reason: collision with root package name */
    private a f16654h;

    /* renamed from: g, reason: collision with root package name */
    private final LongSparseArray<p> f16653g = new LongSparseArray<>();

    /* renamed from: i, reason: collision with root package name */
    private q f16655i = new q();

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Context f16656a;

        /* renamed from: b, reason: collision with root package name */
        private final i5.c f16657b;

        /* renamed from: c, reason: collision with root package name */
        private final c f16658c;

        /* renamed from: d, reason: collision with root package name */
        private final b f16659d;

        /* renamed from: e, reason: collision with root package name */
        private final io.flutter.view.d f16660e;

        a(Context context, i5.c cVar, c cVar2, b bVar, io.flutter.view.d dVar) {
            this.f16656a = context;
            this.f16657b = cVar;
            this.f16658c = cVar2;
            this.f16659d = bVar;
            this.f16660e = dVar;
        }

        void f(t tVar, i5.c cVar) {
            n.x(cVar, tVar);
        }

        void g(i5.c cVar) {
            n.x(cVar, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        String a(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface c {
        String a(String str);
    }

    private void n() {
        for (int i8 = 0; i8 < this.f16653g.size(); i8++) {
            this.f16653g.valueAt(i8).b();
        }
        this.f16653g.clear();
    }

    @Override // t5.b.InterfaceC0202b
    public void a() {
        n();
    }

    @Override // t5.b.InterfaceC0202b
    public void b(b.h hVar) {
        this.f16653g.get(hVar.c().longValue()).g(hVar.b().intValue());
    }

    @Override // a5.a
    public void c(a.b bVar) {
        if (Build.VERSION.SDK_INT < 21) {
            try {
                HttpsURLConnection.setDefaultSSLSocketFactory(new t5.a());
            } catch (KeyManagementException | NoSuchAlgorithmException e8) {
                u4.b.g("VideoPlayerPlugin", "Failed to enable TLSv1.1 and TLSv1.2 Protocols for API level 19 and below.\nFor more information about Socket Security, please consult the following link:\nhttps://developer.android.com/reference/javax/net/ssl/SSLSocket", e8);
            }
        }
        u4.a aVarE = u4.a.e();
        Context contextA = bVar.a();
        i5.c cVarB = bVar.b();
        final y4.d dVarC = aVarE.c();
        dVarC.getClass();
        c cVar = new c() { // from class: t5.s
            @Override // t5.t.c
            public final String a(String str) {
                return dVarC.h(str);
            }
        };
        final y4.d dVarC2 = aVarE.c();
        dVarC2.getClass();
        a aVar = new a(contextA, cVarB, cVar, new b() { // from class: t5.r
            @Override // t5.t.b
            public final String a(String str, String str2) {
                return dVarC2.i(str, str2);
            }
        }, bVar.f());
        this.f16654h = aVar;
        aVar.f(this, bVar.b());
    }

    @Override // t5.b.InterfaceC0202b
    public b.h d(b.i iVar) {
        p pVar = this.f16653g.get(iVar.b().longValue());
        b.h hVarA = new b.h.a().b(Long.valueOf(pVar.c())).c(iVar.b()).a();
        pVar.h();
        return hVarA;
    }

    @Override // t5.b.InterfaceC0202b
    public void e(b.j jVar) {
        this.f16653g.get(jVar.b().longValue()).n(jVar.c().doubleValue());
    }

    @Override // t5.b.InterfaceC0202b
    public b.i f(b.d dVar) {
        p pVar;
        d.c cVarA = this.f16654h.f16660e.a();
        i5.d dVar2 = new i5.d(this.f16654h.f16657b, "flutter.io/videoPlayer/videoEvents" + cVarA.d());
        if (dVar.b() != null) {
            String strA = dVar.e() != null ? this.f16654h.f16659d.a(dVar.b(), dVar.e()) : this.f16654h.f16658c.a(dVar.b());
            pVar = new p(this.f16654h.f16656a, dVar2, cVarA, "asset:///" + strA, null, null, this.f16655i);
        } else {
            pVar = new p(this.f16654h.f16656a, dVar2, cVarA, dVar.f(), dVar.c(), dVar.d(), this.f16655i);
        }
        this.f16653g.put(cVarA.d(), pVar);
        return new b.i.a().b(Long.valueOf(cVarA.d())).a();
    }

    @Override // t5.b.InterfaceC0202b
    public void g(b.i iVar) {
        this.f16653g.get(iVar.b().longValue()).b();
        this.f16653g.remove(iVar.b().longValue());
    }

    @Override // t5.b.InterfaceC0202b
    public void h(b.e eVar) {
        this.f16653g.get(eVar.c().longValue()).k(eVar.b().booleanValue());
    }

    @Override // t5.b.InterfaceC0202b
    public void i(b.f fVar) {
        this.f16655i.f16650a = fVar.b().booleanValue();
    }

    @Override // a5.a
    public void j(a.b bVar) {
        if (this.f16654h == null) {
            u4.b.h("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        this.f16654h.g(bVar.b());
        this.f16654h = null;
        a();
    }

    @Override // t5.b.InterfaceC0202b
    public void k(b.g gVar) {
        this.f16653g.get(gVar.c().longValue()).l(gVar.b().doubleValue());
    }

    @Override // t5.b.InterfaceC0202b
    public void l(b.i iVar) {
        this.f16653g.get(iVar.b().longValue()).f();
    }

    @Override // t5.b.InterfaceC0202b
    public void m(b.i iVar) {
        this.f16653g.get(iVar.b().longValue()).e();
    }
}
