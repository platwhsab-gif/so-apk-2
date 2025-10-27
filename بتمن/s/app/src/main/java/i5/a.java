package i5;

import i5.c;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final i5.c f12289a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12290b;

    /* renamed from: c, reason: collision with root package name */
    private final i<T> f12291c;

    /* renamed from: d, reason: collision with root package name */
    private final c.InterfaceC0131c f12292d;

    private final class b implements c.a {

        /* renamed from: a, reason: collision with root package name */
        private final d<T> f12293a;

        /* renamed from: i5.a$b$a, reason: collision with other inner class name */
        class C0130a implements e<T> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ c.b f12295a;

            C0130a(c.b bVar) {
                this.f12295a = bVar;
            }

            @Override // i5.a.e
            public void a(T t8) {
                this.f12295a.a(a.this.f12291c.a(t8));
            }
        }

        private b(d<T> dVar) {
            this.f12293a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // i5.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            try {
                this.f12293a.a(a.this.f12291c.b(byteBuffer), new C0130a(bVar));
            } catch (RuntimeException e8) {
                u4.b.c("BasicMessageChannel#" + a.this.f12290b, "Failed to handle message", e8);
                bVar.a(null);
            }
        }
    }

    private final class c implements c.b {

        /* renamed from: a, reason: collision with root package name */
        private final e<T> f12297a;

        private c(e<T> eVar) {
            this.f12297a = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // i5.c.b
        public void a(ByteBuffer byteBuffer) {
            try {
                this.f12297a.a(a.this.f12291c.b(byteBuffer));
            } catch (RuntimeException e8) {
                u4.b.c("BasicMessageChannel#" + a.this.f12290b, "Failed to handle message reply", e8);
            }
        }
    }

    public interface d<T> {
        void a(T t8, e<T> eVar);
    }

    public interface e<T> {
        void a(T t8);
    }

    public a(i5.c cVar, String str, i<T> iVar) {
        this(cVar, str, iVar, null);
    }

    public a(i5.c cVar, String str, i<T> iVar, c.InterfaceC0131c interfaceC0131c) {
        this.f12289a = cVar;
        this.f12290b = str;
        this.f12291c = iVar;
        this.f12292d = interfaceC0131c;
    }

    public void c(T t8) {
        d(t8, null);
    }

    public void d(T t8, e<T> eVar) {
        this.f12289a.e(this.f12290b, this.f12291c.a(t8), eVar != null ? new c(eVar) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [i5.c] */
    /* JADX WARN: Type inference failed for: r1v0, types: [i5.a$a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [i5.c$a] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public void e(d<T> dVar) {
        if (this.f12292d != null) {
            this.f12289a.f(this.f12290b, dVar != null ? new b(dVar) : null, this.f12292d);
        } else {
            this.f12289a.b(this.f12290b, dVar != null ? new b(dVar) : 0);
        }
    }
}
