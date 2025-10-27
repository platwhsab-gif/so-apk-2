package n7;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.d0;
import okhttp3.o;
import okhttp3.s;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final okhttp3.a f15074a;

    /* renamed from: b, reason: collision with root package name */
    private final d f15075b;

    /* renamed from: c, reason: collision with root package name */
    private final okhttp3.d f15076c;

    /* renamed from: d, reason: collision with root package name */
    private final o f15077d;

    /* renamed from: f, reason: collision with root package name */
    private int f15079f;

    /* renamed from: e, reason: collision with root package name */
    private List<Proxy> f15078e = Collections.emptyList();

    /* renamed from: g, reason: collision with root package name */
    private List<InetSocketAddress> f15080g = Collections.emptyList();

    /* renamed from: h, reason: collision with root package name */
    private final List<d0> f15081h = new ArrayList();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List<d0> f15082a;

        /* renamed from: b, reason: collision with root package name */
        private int f15083b = 0;

        a(List<d0> list) {
            this.f15082a = list;
        }

        public List<d0> a() {
            return new ArrayList(this.f15082a);
        }

        public boolean b() {
            return this.f15083b < this.f15082a.size();
        }

        public d0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<d0> list = this.f15082a;
            int i8 = this.f15083b;
            this.f15083b = i8 + 1;
            return list.get(i8);
        }
    }

    public f(okhttp3.a aVar, d dVar, okhttp3.d dVar2, o oVar) {
        this.f15074a = aVar;
        this.f15075b = dVar;
        this.f15076c = dVar2;
        this.f15077d = oVar;
        h(aVar.l(), aVar.g());
    }

    static String b(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private boolean d() {
        return this.f15079f < this.f15078e.size();
    }

    private Proxy f() throws IOException {
        if (d()) {
            List<Proxy> list = this.f15078e;
            int i8 = this.f15079f;
            this.f15079f = i8 + 1;
            Proxy proxy = list.get(i8);
            g(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f15074a.l().m() + "; exhausted proxy configurations: " + this.f15078e);
    }

    private void g(Proxy proxy) throws IOException {
        String strM;
        int iY;
        this.f15080g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM = this.f15074a.l().m();
            iY = this.f15074a.l().y();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM = b(inetSocketAddress);
            iY = inetSocketAddress.getPort();
        }
        if (iY < 1 || iY > 65535) {
            throw new SocketException("No route to " + strM + ":" + iY + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f15080g.add(InetSocketAddress.createUnresolved(strM, iY));
            return;
        }
        this.f15077d.j(this.f15076c, strM);
        List<InetAddress> listA = this.f15074a.c().a(strM);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.f15074a.c() + " returned no addresses for " + strM);
        }
        this.f15077d.i(this.f15076c, strM, listA);
        int size = listA.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f15080g.add(new InetSocketAddress(listA.get(i8), iY));
        }
    }

    private void h(s sVar, Proxy proxy) {
        List<Proxy> listT;
        if (proxy != null) {
            listT = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.f15074a.i().select(sVar.E());
            listT = (listSelect == null || listSelect.isEmpty()) ? l7.c.t(Proxy.NO_PROXY) : l7.c.s(listSelect);
        }
        this.f15078e = listT;
        this.f15079f = 0;
    }

    public void a(d0 d0Var, IOException iOException) {
        if (d0Var.b().type() != Proxy.Type.DIRECT && this.f15074a.i() != null) {
            this.f15074a.i().connectFailed(this.f15074a.l().E(), d0Var.b().address(), iOException);
        }
        this.f15075b.b(d0Var);
    }

    public boolean c() {
        return d() || !this.f15081h.isEmpty();
    }

    public a e() throws IOException {
        if (!c()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (d()) {
            Proxy proxyF = f();
            int size = this.f15080g.size();
            for (int i8 = 0; i8 < size; i8++) {
                d0 d0Var = new d0(this.f15074a, proxyF, this.f15080g.get(i8));
                if (this.f15075b.c(d0Var)) {
                    this.f15081h.add(d0Var);
                } else {
                    arrayList.add(d0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f15081h);
            this.f15081h.clear();
        }
        return new a(arrayList);
    }
}
