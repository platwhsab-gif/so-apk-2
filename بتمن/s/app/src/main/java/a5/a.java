package a5;

import android.content.Context;
import i5.c;
import io.flutter.view.d;
import l5.f;

/* loaded from: classes.dex */
public interface a {

    /* renamed from: a5.a$a, reason: collision with other inner class name */
    public interface InterfaceC0007a {
        String a(String str);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Context f345a;

        /* renamed from: b, reason: collision with root package name */
        private final io.flutter.embedding.engine.a f346b;

        /* renamed from: c, reason: collision with root package name */
        private final c f347c;

        /* renamed from: d, reason: collision with root package name */
        private final d f348d;

        /* renamed from: e, reason: collision with root package name */
        private final f f349e;

        /* renamed from: f, reason: collision with root package name */
        private final InterfaceC0007a f350f;

        public b(Context context, io.flutter.embedding.engine.a aVar, c cVar, d dVar, f fVar, InterfaceC0007a interfaceC0007a) {
            this.f345a = context;
            this.f346b = aVar;
            this.f347c = cVar;
            this.f348d = dVar;
            this.f349e = fVar;
            this.f350f = interfaceC0007a;
        }

        public Context a() {
            return this.f345a;
        }

        public c b() {
            return this.f347c;
        }

        public InterfaceC0007a c() {
            return this.f350f;
        }

        @Deprecated
        public io.flutter.embedding.engine.a d() {
            return this.f346b;
        }

        public f e() {
            return this.f349e;
        }

        public d f() {
            return this.f348d;
        }
    }

    void c(b bVar);

    void j(b bVar);
}
