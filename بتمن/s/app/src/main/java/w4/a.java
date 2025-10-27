package w4;

import android.content.res.AssetManager;
import i5.c;
import i5.t;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
public class a implements i5.c {

    /* renamed from: a, reason: collision with root package name */
    private final FlutterJNI f18321a;

    /* renamed from: b, reason: collision with root package name */
    private final AssetManager f18322b;

    /* renamed from: c, reason: collision with root package name */
    private final w4.c f18323c;

    /* renamed from: d, reason: collision with root package name */
    private final i5.c f18324d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f18325e;

    /* renamed from: f, reason: collision with root package name */
    private String f18326f;

    /* renamed from: g, reason: collision with root package name */
    private d f18327g;

    /* renamed from: h, reason: collision with root package name */
    private final c.a f18328h;

    /* renamed from: w4.a$a, reason: collision with other inner class name */
    class C0218a implements c.a {
        C0218a() {
        }

        @Override // i5.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            a.this.f18326f = t.f12331b.b(byteBuffer);
            if (a.this.f18327g != null) {
                a.this.f18327g.a(a.this.f18326f);
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f18330a;

        /* renamed from: b, reason: collision with root package name */
        public final String f18331b;

        /* renamed from: c, reason: collision with root package name */
        public final String f18332c;

        public b(String str, String str2) {
            this.f18330a = str;
            this.f18331b = null;
            this.f18332c = str2;
        }

        public b(String str, String str2, String str3) {
            this.f18330a = str;
            this.f18331b = str2;
            this.f18332c = str3;
        }

        public static b a() {
            y4.d dVarC = u4.a.e().c();
            if (dVarC.k()) {
                return new b(dVarC.f(), "main");
            }
            throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f18330a.equals(bVar.f18330a)) {
                return this.f18332c.equals(bVar.f18332c);
            }
            return false;
        }

        public int hashCode() {
            return (this.f18330a.hashCode() * 31) + this.f18332c.hashCode();
        }

        public String toString() {
            return "DartEntrypoint( bundle path: " + this.f18330a + ", function: " + this.f18332c + " )";
        }
    }

    private static class c implements i5.c {

        /* renamed from: a, reason: collision with root package name */
        private final w4.c f18333a;

        private c(w4.c cVar) {
            this.f18333a = cVar;
        }

        /* synthetic */ c(w4.c cVar, C0218a c0218a) {
            this(cVar);
        }

        @Override // i5.c
        public c.InterfaceC0131c a(c.d dVar) {
            return this.f18333a.a(dVar);
        }

        @Override // i5.c
        public void b(String str, c.a aVar) {
            this.f18333a.b(str, aVar);
        }

        @Override // i5.c
        public /* synthetic */ c.InterfaceC0131c c() {
            return i5.b.a(this);
        }

        @Override // i5.c
        public void d(String str, ByteBuffer byteBuffer) {
            this.f18333a.e(str, byteBuffer, null);
        }

        @Override // i5.c
        public void e(String str, ByteBuffer byteBuffer, c.b bVar) {
            this.f18333a.e(str, byteBuffer, bVar);
        }

        @Override // i5.c
        public void f(String str, c.a aVar, c.InterfaceC0131c interfaceC0131c) {
            this.f18333a.f(str, aVar, interfaceC0131c);
        }
    }

    public interface d {
        void a(String str);
    }

    public a(FlutterJNI flutterJNI, AssetManager assetManager) {
        this.f18325e = false;
        C0218a c0218a = new C0218a();
        this.f18328h = c0218a;
        this.f18321a = flutterJNI;
        this.f18322b = assetManager;
        w4.c cVar = new w4.c(flutterJNI);
        this.f18323c = cVar;
        cVar.b("flutter/isolate", c0218a);
        this.f18324d = new c(cVar, null);
        if (flutterJNI.isAttached()) {
            this.f18325e = true;
        }
    }

    @Override // i5.c
    @Deprecated
    public c.InterfaceC0131c a(c.d dVar) {
        return this.f18324d.a(dVar);
    }

    @Override // i5.c
    @Deprecated
    public void b(String str, c.a aVar) {
        this.f18324d.b(str, aVar);
    }

    @Override // i5.c
    public /* synthetic */ c.InterfaceC0131c c() {
        return i5.b.a(this);
    }

    @Override // i5.c
    @Deprecated
    public void d(String str, ByteBuffer byteBuffer) {
        this.f18324d.d(str, byteBuffer);
    }

    @Override // i5.c
    @Deprecated
    public void e(String str, ByteBuffer byteBuffer, c.b bVar) {
        this.f18324d.e(str, byteBuffer, bVar);
    }

    @Override // i5.c
    @Deprecated
    public void f(String str, c.a aVar, c.InterfaceC0131c interfaceC0131c) {
        this.f18324d.f(str, aVar, interfaceC0131c);
    }

    public void j(b bVar) throws RuntimeException {
        k(bVar, null);
    }

    public void k(b bVar, List<String> list) throws RuntimeException {
        if (this.f18325e) {
            u4.b.f("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        u5.d.a("DartExecutor#executeDartEntrypoint");
        try {
            u4.b.e("DartExecutor", "Executing Dart entrypoint: " + bVar);
            this.f18321a.runBundleAndSnapshotFromLibrary(bVar.f18330a, bVar.f18332c, bVar.f18331b, this.f18322b, list);
            this.f18325e = true;
        } finally {
            u5.d.b();
        }
    }

    public i5.c l() {
        return this.f18324d;
    }

    public String m() {
        return this.f18326f;
    }

    public boolean n() {
        return this.f18325e;
    }

    public void o() {
        if (this.f18321a.isAttached()) {
            this.f18321a.notifyLowMemoryWarning();
        }
    }

    public void p() {
        u4.b.e("DartExecutor", "Attached to JNI. Registering the platform message handler for this Dart execution context.");
        this.f18321a.setPlatformMessageHandler(this.f18323c);
    }

    public void q() {
        u4.b.e("DartExecutor", "Detached from JNI. De-registering the platform message handler for this Dart execution context.");
        this.f18321a.setPlatformMessageHandler(null);
    }
}
