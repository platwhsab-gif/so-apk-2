package c6;

import android.os.Build;
import java.security.KeyStore;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.b0;
import okhttp3.t;
import okhttp3.w;
import okhttp3.z;
import u7.a;
import x7.s;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static s f3180a;

    /* renamed from: b, reason: collision with root package name */
    private static final a.EnumC0210a f3181b;

    /* renamed from: c, reason: collision with root package name */
    private static final u7.a f3182c;

    private static class b implements t {
        private b() {
        }

        @Override // okhttp3.t
        public b0 a(t.a aVar) {
            z zVarA = aVar.a();
            return aVar.d(zVarA.g().c("User-Agent", y5.b.I().g()).e(zVarA.f(), zVarA.a()).b());
        }
    }

    static {
        a.EnumC0210a enumC0210a = a.EnumC0210a.NONE;
        f3181b = enumC0210a;
        f3182c = new u7.a().e(enumC0210a);
    }

    public static <S> S a(Class<S> cls) {
        return (S) c().b(cls);
    }

    private static SSLSocketFactory b(TrustManager[] trustManagerArr) {
        X509TrustManager x509TrustManager = (X509TrustManager) trustManagerArr[0];
        try {
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            b6.b.w("Failure in initializing SSL Context for OKHttp");
            return null;
        }
    }

    private static s c() {
        if (f3180a == null) {
            e();
        }
        return f3180a;
    }

    private static TrustManager[] d() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
                return trustManagers;
            }
            return null;
        } catch (Exception unused) {
            b6.b.w("Failure in getting trust manager for OKHttp");
            return null;
        }
    }

    private static synchronized void e() {
        SSLSocketFactory sSLSocketFactoryB;
        if (f3180a == null) {
            w.b bVarB = new w.b().a(f3182c).a(new b()).b(new d());
            if (Build.VERSION.SDK_INT < 23) {
                try {
                    if (d() != null && (sSLSocketFactoryB = b(d())) != null) {
                        bVarB.d(sSLSocketFactoryB, (X509TrustManager) d()[0]);
                    }
                } catch (Exception unused) {
                    b6.b.w("Failed setting SSLFactory for prior 23 device");
                }
            }
            f3180a = new s.b().g(bVarB.c()).b("https://api.tapsell.ir/v2/").f(x5.c.a()).a(y7.a.f()).d();
        }
    }
}
