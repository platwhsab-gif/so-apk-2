package r7;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.x;

/* loaded from: classes.dex */
class e extends g {

    /* renamed from: c, reason: collision with root package name */
    private final Method f16404c;

    /* renamed from: d, reason: collision with root package name */
    private final Method f16405d;

    /* renamed from: e, reason: collision with root package name */
    private final Method f16406e;

    /* renamed from: f, reason: collision with root package name */
    private final Class<?> f16407f;

    /* renamed from: g, reason: collision with root package name */
    private final Class<?> f16408g;

    private static class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private final List<String> f16409a;

        /* renamed from: b, reason: collision with root package name */
        boolean f16410b;

        /* renamed from: c, reason: collision with root package name */
        String f16411c;

        a(List<String> list) {
            this.f16409a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = l7.c.f14406b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f16410b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f16409a;
            }
            if ((!name.equals("selectProtocol") && !name.equals("select")) || String.class != returnType || objArr.length != 1 || !(objArr[0] instanceof List)) {
                if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                }
                this.f16411c = (String) objArr[0];
                return null;
            }
            List list = (List) objArr[0];
            int size = list.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    obj2 = this.f16409a.get(0);
                    break;
                }
                if (this.f16409a.contains(list.get(i8))) {
                    obj2 = list.get(i8);
                    break;
                }
                i8++;
            }
            String str = (String) obj2;
            this.f16411c = str;
            return str;
        }
    }

    e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f16404c = method;
        this.f16405d = method2;
        this.f16406e = method3;
        this.f16407f = cls;
        this.f16408g = cls2;
    }

    public static g u() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new e(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // r7.g
    public void a(SSLSocket sSLSocket) {
        try {
            this.f16406e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e8) {
            throw l7.c.b("unable to remove alpn", e8);
        }
    }

    @Override // r7.g
    public void g(SSLSocket sSLSocket, String str, List<x> list) {
        try {
            this.f16404c.invoke(null, sSLSocket, Proxy.newProxyInstance(g.class.getClassLoader(), new Class[]{this.f16407f, this.f16408g}, new a(g.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e8) {
            throw l7.c.b("unable to set alpn", e8);
        }
    }

    @Override // r7.g
    public String n(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f16405d.invoke(null, sSLSocket));
            boolean z8 = aVar.f16410b;
            if (!z8 && aVar.f16411c == null) {
                g.l().s(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z8) {
                return null;
            }
            return aVar.f16411c;
        } catch (IllegalAccessException | InvocationTargetException e8) {
            throw l7.c.b("unable to get selected protocol", e8);
        }
    }
}
