package r7;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import okhttp3.x;

/* loaded from: classes.dex */
class b extends g {

    /* renamed from: c, reason: collision with root package name */
    private final Class<?> f16389c;

    /* renamed from: d, reason: collision with root package name */
    private final f<Socket> f16390d;

    /* renamed from: e, reason: collision with root package name */
    private final f<Socket> f16391e;

    /* renamed from: f, reason: collision with root package name */
    private final f<Socket> f16392f;

    /* renamed from: g, reason: collision with root package name */
    private final f<Socket> f16393g;

    /* renamed from: h, reason: collision with root package name */
    private final c f16394h = c.b();

    static final class a extends t7.c {

        /* renamed from: a, reason: collision with root package name */
        private final Object f16395a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f16396b;

        a(Object obj, Method method) {
            this.f16395a = obj;
            this.f16396b = method;
        }

        @Override // t7.c
        public List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f16396b.invoke(this.f16395a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            } catch (InvocationTargetException e9) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e9.getMessage());
                sSLPeerUnverifiedException.initCause(e9);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof a;
        }

        public int hashCode() {
            return 0;
        }
    }

    /* renamed from: r7.b$b, reason: collision with other inner class name */
    static final class C0195b implements t7.e {

        /* renamed from: a, reason: collision with root package name */
        private final X509TrustManager f16397a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f16398b;

        C0195b(X509TrustManager x509TrustManager, Method method) {
            this.f16398b = method;
            this.f16397a = x509TrustManager;
        }

        @Override // t7.e
        public X509Certificate a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f16398b.invoke(this.f16397a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e8) {
                throw l7.c.b("unable to get issues and signature", e8);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0195b)) {
                return false;
            }
            C0195b c0195b = (C0195b) obj;
            return this.f16397a.equals(c0195b.f16397a) && this.f16398b.equals(c0195b.f16398b);
        }

        public int hashCode() {
            return this.f16397a.hashCode() + (this.f16398b.hashCode() * 31);
        }
    }

    static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final Method f16399a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f16400b;

        /* renamed from: c, reason: collision with root package name */
        private final Method f16401c;

        c(Method method, Method method2, Method method3) {
            this.f16399a = method;
            this.f16400b = method2;
            this.f16401c = method3;
        }

        static c b() throws NoSuchMethodException, SecurityException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", new Class[0]);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new c(method3, method2, method);
        }

        Object a(String str) {
            Method method = this.f16399a;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    this.f16400b.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        boolean c(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f16401c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    b(Class<?> cls, f<Socket> fVar, f<Socket> fVar2, f<Socket> fVar3, f<Socket> fVar4) {
        this.f16389c = cls;
        this.f16390d = fVar;
        this.f16391e = fVar2;
        this.f16392f = fVar3;
        this.f16393g = fVar4;
    }

    private boolean u(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.q(str);
        }
    }

    private boolean v(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return u(str, cls, obj);
        }
    }

    public static g w() {
        Class<?> cls;
        f fVar;
        f fVar2;
        if (!g.p()) {
            return null;
        }
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            f fVar3 = new f(null, "setUseSessionTickets", Boolean.TYPE);
            f fVar4 = new f(null, "setHostname", String.class);
            if (y()) {
                f fVar5 = new f(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                fVar2 = new f(null, "setAlpnProtocols", byte[].class);
                fVar = fVar5;
            } else {
                fVar = null;
                fVar2 = null;
            }
            return new b(cls2, fVar3, fVar4, fVar, fVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    static int x() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    private static boolean y() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // r7.g
    public t7.c c(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // r7.g
    public t7.e d(X509TrustManager x509TrustManager) throws SecurityException {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C0195b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // r7.g
    public void g(SSLSocket sSLSocket, String str, List<x> list) throws IOException {
        if (str != null) {
            this.f16390d.e(sSLSocket, Boolean.TRUE);
            this.f16391e.e(sSLSocket, str);
        }
        f<Socket> fVar = this.f16393g;
        if (fVar == null || !fVar.g(sSLSocket)) {
            return;
        }
        this.f16393g.f(sSLSocket, g.e(list));
    }

    @Override // r7.g
    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i8) throws IOException {
        try {
            socket.connect(inetSocketAddress, i8);
        } catch (AssertionError e8) {
            if (!l7.c.z(e8)) {
                throw e8;
            }
            throw new IOException(e8);
        } catch (ClassCastException e9) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e9;
            }
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e9);
            throw iOException;
        } catch (SecurityException e10) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e10);
            throw iOException2;
        }
    }

    @Override // r7.g
    public SSLContext m() {
        boolean z8 = true;
        try {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 16 || i8 >= 22) {
                z8 = false;
            }
        } catch (NoClassDefFoundError unused) {
        }
        if (z8) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e8) {
            throw new IllegalStateException("No TLS provider", e8);
        }
    }

    @Override // r7.g
    public String n(SSLSocket sSLSocket) {
        byte[] bArr;
        f<Socket> fVar = this.f16392f;
        if (fVar == null || !fVar.g(sSLSocket) || (bArr = (byte[]) this.f16392f.f(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, l7.c.f14414j);
    }

    @Override // r7.g
    public Object o(String str) {
        return this.f16394h.a(str);
    }

    @Override // r7.g
    public boolean q(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return super.q(str);
        }
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return v(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.q(str);
        } catch (IllegalAccessException e8) {
            e = e8;
            throw l7.c.b("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e9) {
            e = e9;
            throw l7.c.b("unable to determine cleartext support", e);
        } catch (InvocationTargetException e10) {
            e = e10;
            throw l7.c.b("unable to determine cleartext support", e);
        }
    }

    @Override // r7.g
    public void s(int i8, String str, Throwable th) {
        int iMin;
        int i9 = i8 != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i10 = 0;
        int length = str.length();
        while (i10 < length) {
            int iIndexOf = str.indexOf(10, i10);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i10 + 4000);
                Log.println(i9, "OkHttp", str.substring(i10, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i10 = iMin;
                }
            }
            i10 = iMin + 1;
        }
    }

    @Override // r7.g
    public void t(String str, Object obj) {
        if (this.f16394h.c(obj)) {
            return;
        }
        s(5, str, null);
    }
}
