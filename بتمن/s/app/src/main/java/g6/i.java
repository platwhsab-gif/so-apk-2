package g6;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
class i extends ProxySelector {

    /* renamed from: d, reason: collision with root package name */
    private static final List<Proxy> f11858d = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: a, reason: collision with root package name */
    private final ProxySelector f11859a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11860b;

    /* renamed from: c, reason: collision with root package name */
    private final int f11861c;

    i(ProxySelector proxySelector, String str, int i8) {
        this.f11859a = (ProxySelector) l.a(proxySelector);
        this.f11860b = (String) l.a(str);
        this.f11861c = i8;
    }

    static void a(String str, int i8) {
        ProxySelector.setDefault(new i(ProxySelector.getDefault(), str, i8));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f11859a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return this.f11860b.equals(uri.getHost()) && this.f11861c == uri.getPort() ? f11858d : this.f11859a.select(uri);
    }
}
