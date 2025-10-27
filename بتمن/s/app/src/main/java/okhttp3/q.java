package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final e0 f15662a;

    /* renamed from: b, reason: collision with root package name */
    private final g f15663b;

    /* renamed from: c, reason: collision with root package name */
    private final List<Certificate> f15664c;

    /* renamed from: d, reason: collision with root package name */
    private final List<Certificate> f15665d;

    private q(e0 e0Var, g gVar, List<Certificate> list, List<Certificate> list2) {
        this.f15662a = e0Var;
        this.f15663b = gVar;
        this.f15664c = list;
        this.f15665d = list2;
    }

    public static q b(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        g gVarA = g.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        e0 e0VarForJavaName = e0.forJavaName(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listT = peerCertificates != null ? l7.c.t(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new q(e0VarForJavaName, gVarA, listT, localCertificates != null ? l7.c.t(localCertificates) : Collections.emptyList());
    }

    public g a() {
        return this.f15663b;
    }

    public List<Certificate> c() {
        return this.f15664c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f15662a.equals(qVar.f15662a) && this.f15663b.equals(qVar.f15663b) && this.f15664c.equals(qVar.f15664c) && this.f15665d.equals(qVar.f15665d);
    }

    public int hashCode() {
        return ((((((527 + this.f15662a.hashCode()) * 31) + this.f15663b.hashCode()) * 31) + this.f15664c.hashCode()) * 31) + this.f15665d.hashCode();
    }
}
