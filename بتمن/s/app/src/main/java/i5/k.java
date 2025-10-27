package i5;

import i5.c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final i5.c f12315a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12316b;

    /* renamed from: c, reason: collision with root package name */
    private final l f12317c;

    /* renamed from: d, reason: collision with root package name */
    private final c.InterfaceC0131c f12318d;

    private final class a implements c.a {

        /* renamed from: a, reason: collision with root package name */
        private final c f12319a;

        /* renamed from: i5.k$a$a, reason: collision with other inner class name */
        class C0133a implements d {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ c.b f12321a;

            C0133a(c.b bVar) {
                this.f12321a = bVar;
            }

            @Override // i5.k.d
            public void a(Object obj) {
                this.f12321a.a(k.this.f12317c.c(obj));
            }

            @Override // i5.k.d
            public void b(String str, String str2, Object obj) {
                this.f12321a.a(k.this.f12317c.e(str, str2, obj));
            }

            @Override // i5.k.d
            public void c() {
                this.f12321a.a(null);
            }
        }

        a(c cVar) {
            this.f12319a = cVar;
        }

        private String b(Exception exc) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }

        @Override // i5.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            try {
                this.f12319a.F(k.this.f12317c.b(byteBuffer), new C0133a(bVar));
            } catch (RuntimeException e8) {
                u4.b.c("MethodChannel#" + k.this.f12316b, "Failed to handle method call", e8);
                bVar.a(k.this.f12317c.d("error", e8.getMessage(), null, b(e8)));
            }
        }
    }

    private final class b implements c.b {

        /* renamed from: a, reason: collision with root package name */
        private final d f12323a;

        b(d dVar) {
            this.f12323a = dVar;
        }

        @Override // i5.c.b
        public void a(ByteBuffer byteBuffer) {
            try {
                if (byteBuffer == null) {
                    this.f12323a.c();
                } else {
                    try {
                        this.f12323a.a(k.this.f12317c.f(byteBuffer));
                    } catch (e e8) {
                        this.f12323a.b(e8.f12309g, e8.getMessage(), e8.f12310h);
                    }
                }
            } catch (RuntimeException e9) {
                u4.b.c("MethodChannel#" + k.this.f12316b, "Failed to handle method call result", e9);
            }
        }
    }

    public interface c {
        void F(j jVar, d dVar);
    }

    public interface d {
        void a(Object obj);

        void b(String str, String str2, Object obj);

        void c();
    }

    public k(i5.c cVar, String str) {
        this(cVar, str, s.f12328b);
    }

    public k(i5.c cVar, String str, l lVar) {
        this(cVar, str, lVar, null);
    }

    public k(i5.c cVar, String str, l lVar, c.InterfaceC0131c interfaceC0131c) {
        this.f12315a = cVar;
        this.f12316b = str;
        this.f12317c = lVar;
        this.f12318d = interfaceC0131c;
    }

    public void c(String str, Object obj) {
        d(str, obj, null);
    }

    public void d(String str, Object obj, d dVar) {
        this.f12315a.e(this.f12316b, this.f12317c.a(new j(str, obj)), dVar == null ? null : new b(dVar));
    }

    public void e(c cVar) {
        if (this.f12318d != null) {
            this.f12315a.f(this.f12316b, cVar != null ? new a(cVar) : null, this.f12318d);
        } else {
            this.f12315a.b(this.f12316b, cVar != null ? new a(cVar) : null);
        }
    }
}
