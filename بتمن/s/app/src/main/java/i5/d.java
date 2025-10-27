package i5;

import i5.c;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final i5.c f12300a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12301b;

    /* renamed from: c, reason: collision with root package name */
    private final l f12302c;

    /* renamed from: d, reason: collision with root package name */
    private final c.InterfaceC0131c f12303d;

    public interface b {
        void a(Object obj);

        void b(String str, String str2, Object obj);

        void c();
    }

    private final class c implements c.a {

        /* renamed from: a, reason: collision with root package name */
        private final InterfaceC0132d f12304a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicReference<b> f12305b = new AtomicReference<>(null);

        private final class a implements b {

            /* renamed from: a, reason: collision with root package name */
            final AtomicBoolean f12307a;

            private a() {
                this.f12307a = new AtomicBoolean(false);
            }

            @Override // i5.d.b
            public void a(Object obj) {
                if (this.f12307a.get() || c.this.f12305b.get() != this) {
                    return;
                }
                d.this.f12300a.d(d.this.f12301b, d.this.f12302c.c(obj));
            }

            @Override // i5.d.b
            public void b(String str, String str2, Object obj) {
                if (this.f12307a.get() || c.this.f12305b.get() != this) {
                    return;
                }
                d.this.f12300a.d(d.this.f12301b, d.this.f12302c.e(str, str2, obj));
            }

            @Override // i5.d.b
            public void c() {
                if (this.f12307a.getAndSet(true) || c.this.f12305b.get() != this) {
                    return;
                }
                d.this.f12300a.d(d.this.f12301b, null);
            }
        }

        c(InterfaceC0132d interfaceC0132d) {
            this.f12304a = interfaceC0132d;
        }

        private void c(Object obj, c.b bVar) {
            ByteBuffer byteBufferE;
            if (this.f12305b.getAndSet(null) != null) {
                try {
                    this.f12304a.b(obj);
                    bVar.a(d.this.f12302c.c(null));
                    return;
                } catch (RuntimeException e8) {
                    u4.b.c("EventChannel#" + d.this.f12301b, "Failed to close event stream", e8);
                    byteBufferE = d.this.f12302c.e("error", e8.getMessage(), null);
                }
            } else {
                byteBufferE = d.this.f12302c.e("error", "No active stream to cancel", null);
            }
            bVar.a(byteBufferE);
        }

        private void d(Object obj, c.b bVar) {
            a aVar = new a();
            if (this.f12305b.getAndSet(aVar) != null) {
                try {
                    this.f12304a.b(null);
                } catch (RuntimeException e8) {
                    u4.b.c("EventChannel#" + d.this.f12301b, "Failed to close existing event stream", e8);
                }
            }
            try {
                this.f12304a.a(obj, aVar);
                bVar.a(d.this.f12302c.c(null));
            } catch (RuntimeException e9) {
                this.f12305b.set(null);
                u4.b.c("EventChannel#" + d.this.f12301b, "Failed to open event stream", e9);
                bVar.a(d.this.f12302c.e("error", e9.getMessage(), null));
            }
        }

        @Override // i5.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            j jVarB = d.this.f12302c.b(byteBuffer);
            if (jVarB.f12313a.equals("listen")) {
                d(jVarB.f12314b, bVar);
            } else if (jVarB.f12313a.equals("cancel")) {
                c(jVarB.f12314b, bVar);
            } else {
                bVar.a(null);
            }
        }
    }

    /* renamed from: i5.d$d, reason: collision with other inner class name */
    public interface InterfaceC0132d {
        void a(Object obj, b bVar);

        void b(Object obj);
    }

    public d(i5.c cVar, String str) {
        this(cVar, str, s.f12328b);
    }

    public d(i5.c cVar, String str, l lVar) {
        this(cVar, str, lVar, null);
    }

    public d(i5.c cVar, String str, l lVar, c.InterfaceC0131c interfaceC0131c) {
        this.f12300a = cVar;
        this.f12301b = str;
        this.f12302c = lVar;
        this.f12303d = interfaceC0131c;
    }

    public void d(InterfaceC0132d interfaceC0132d) {
        if (this.f12303d != null) {
            this.f12300a.f(this.f12301b, interfaceC0132d != null ? new c(interfaceC0132d) : null, this.f12303d);
        } else {
            this.f12300a.b(this.f12301b, interfaceC0132d != null ? new c(interfaceC0132d) : null);
        }
    }
}
