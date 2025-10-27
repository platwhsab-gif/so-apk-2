package a2;

import android.net.Uri;
import java.io.IOException;
import o2.h0;
import u1.e0;

/* loaded from: classes.dex */
public interface l {

    public interface a {
        l a(z1.g gVar, h0 h0Var, k kVar);
    }

    public interface b {
        void d();

        boolean m(Uri uri, h0.c cVar, boolean z8);
    }

    public static final class c extends IOException {

        /* renamed from: g, reason: collision with root package name */
        public final Uri f342g;

        public c(Uri uri) {
            this.f342g = uri;
        }
    }

    public static final class d extends IOException {

        /* renamed from: g, reason: collision with root package name */
        public final Uri f343g;

        public d(Uri uri) {
            this.f343g = uri;
        }
    }

    public interface e {
        void q(g gVar);
    }

    void a(Uri uri, e0.a aVar, e eVar);

    boolean b(Uri uri);

    void c(Uri uri) throws IOException;

    void d(b bVar);

    long e();

    void f(b bVar);

    boolean g();

    h h();

    boolean i(Uri uri, long j8);

    void j() throws IOException;

    void k(Uri uri);

    g l(Uri uri, boolean z8);

    void stop();
}
