package n7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import okhttp3.j;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final List<j> f15053a;

    /* renamed from: b, reason: collision with root package name */
    private int f15054b = 0;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15055c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f15056d;

    public b(List<j> list) {
        this.f15053a = list;
    }

    private boolean c(SSLSocket sSLSocket) {
        for (int i8 = this.f15054b; i8 < this.f15053a.size(); i8++) {
            if (this.f15053a.get(i8).c(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public j a(SSLSocket sSLSocket) throws IOException {
        j jVar;
        int i8 = this.f15054b;
        int size = this.f15053a.size();
        while (true) {
            if (i8 >= size) {
                jVar = null;
                break;
            }
            jVar = this.f15053a.get(i8);
            i8++;
            if (jVar.c(sSLSocket)) {
                this.f15054b = i8;
                break;
            }
        }
        if (jVar != null) {
            this.f15055c = c(sSLSocket);
            l7.a.f14403a.c(jVar, sSLSocket, this.f15056d);
            return jVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f15056d + ", modes=" + this.f15053a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean b(IOException iOException) {
        this.f15056d = true;
        if (!this.f15055c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z8 = iOException instanceof SSLHandshakeException;
        if ((z8 && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z8 || (iOException instanceof SSLProtocolException) || (iOException instanceof SSLException);
    }
}
