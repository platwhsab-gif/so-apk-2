package r7;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.w;
import okhttp3.x;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final g f16415a = k();

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f16416b = Logger.getLogger(w.class.getName());

    public static List<String> b(List<x> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            x xVar = list.get(i8);
            if (xVar != x.HTTP_1_0) {
                arrayList.add(xVar.toString());
            }
        }
        return arrayList;
    }

    static byte[] e(List<x> list) {
        v7.c cVar = new v7.c();
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            x xVar = list.get(i8);
            if (xVar != x.HTTP_1_0) {
                cVar.n(xVar.toString().length());
                cVar.v(xVar.toString());
            }
        }
        return cVar.W();
    }

    private static g i() {
        g gVarW = a.w();
        if (gVarW != null) {
            return gVarW;
        }
        g gVarW2 = b.w();
        if (gVarW2 != null) {
            return gVarW2;
        }
        throw new NullPointerException("No platform found on Android");
    }

    private static g j() {
        c cVarU;
        if (r() && (cVarU = c.u()) != null) {
            return cVarU;
        }
        d dVarU = d.u();
        if (dVarU != null) {
            return dVarU;
        }
        g gVarU = e.u();
        return gVarU != null ? gVarU : new g();
    }

    private static g k() {
        return p() ? i() : j();
    }

    public static g l() {
        return f16415a;
    }

    public static boolean p() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean r() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    public void a(SSLSocket sSLSocket) {
    }

    public t7.c c(X509TrustManager x509TrustManager) {
        return new t7.a(d(x509TrustManager));
    }

    public t7.e d(X509TrustManager x509TrustManager) {
        return new t7.b(x509TrustManager.getAcceptedIssuers());
    }

    public void f(SSLSocketFactory sSLSocketFactory) {
    }

    public void g(SSLSocket sSLSocket, String str, List<x> list) throws IOException {
    }

    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i8) throws IOException {
        socket.connect(inetSocketAddress, i8);
    }

    public SSLContext m() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e8) {
            throw new IllegalStateException("No TLS provider", e8);
        }
    }

    public String n(SSLSocket sSLSocket) {
        return null;
    }

    public Object o(String str) {
        if (f16416b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean q(String str) {
        return true;
    }

    public void s(int i8, String str, Throwable th) {
        f16416b.log(i8 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void t(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        s(5, str, (Throwable) obj);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
