package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    final a f15521a;

    /* renamed from: b, reason: collision with root package name */
    final Proxy f15522b;

    /* renamed from: c, reason: collision with root package name */
    final InetSocketAddress f15523c;

    public d0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f15521a = aVar;
        this.f15522b = proxy;
        this.f15523c = inetSocketAddress;
    }

    public a a() {
        return this.f15521a;
    }

    public Proxy b() {
        return this.f15522b;
    }

    public boolean c() {
        return this.f15521a.f15455i != null && this.f15522b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f15523c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (d0Var.f15521a.equals(this.f15521a) && d0Var.f15522b.equals(this.f15522b) && d0Var.f15523c.equals(this.f15523c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f15521a.hashCode()) * 31) + this.f15522b.hashCode()) * 31) + this.f15523c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f15523c + "}";
    }
}
