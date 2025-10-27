package r7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.x;

/* loaded from: classes.dex */
final class d extends g {

    /* renamed from: c, reason: collision with root package name */
    final Method f16402c;

    /* renamed from: d, reason: collision with root package name */
    final Method f16403d;

    d(Method method, Method method2) {
        this.f16402c = method;
        this.f16403d = method2;
    }

    public static d u() {
        try {
            return new d(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // r7.g
    public void g(SSLSocket sSLSocket, String str, List<x> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listB = g.b(list);
            this.f16402c.invoke(sSLParameters, listB.toArray(new String[listB.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e8) {
            throw l7.c.b("unable to set ssl parameters", e8);
        }
    }

    @Override // r7.g
    public String n(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f16403d.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException e8) {
            throw l7.c.b("failed to get ALPN selected protocol", e8);
        } catch (InvocationTargetException e9) {
            if (e9.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw l7.c.b("failed to get ALPN selected protocol", e9);
        }
    }
}
