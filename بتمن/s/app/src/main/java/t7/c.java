package t7;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import r7.g;

/* loaded from: classes.dex */
public abstract class c {
    public static c b(X509TrustManager x509TrustManager) {
        return g.l().c(x509TrustManager);
    }

    public abstract List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException;
}
