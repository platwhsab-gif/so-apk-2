package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f15524c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final Set<b> f15525a;

    /* renamed from: b, reason: collision with root package name */
    private final t7.c f15526b;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List<b> f15527a = new ArrayList();

        public f a() {
            return new f(new LinkedHashSet(this.f15527a), null);
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final String f15528a;

        /* renamed from: b, reason: collision with root package name */
        final String f15529b;

        /* renamed from: c, reason: collision with root package name */
        final String f15530c;

        /* renamed from: d, reason: collision with root package name */
        final v7.f f15531d;

        boolean a(String str) {
            if (!this.f15528a.startsWith("*.")) {
                return str.equals(this.f15529b);
            }
            int iIndexOf = str.indexOf(46);
            if ((str.length() - iIndexOf) - 1 == this.f15529b.length()) {
                String str2 = this.f15529b;
                if (str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f15528a.equals(bVar.f15528a) && this.f15530c.equals(bVar.f15530c) && this.f15531d.equals(bVar.f15531d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f15528a.hashCode()) * 31) + this.f15530c.hashCode()) * 31) + this.f15531d.hashCode();
        }

        public String toString() {
            return this.f15530c + this.f15531d.a();
        }
    }

    f(Set<b> set, t7.c cVar) {
        this.f15525a = set;
        this.f15526b = cVar;
    }

    public static String c(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + e((X509Certificate) certificate).a();
    }

    static v7.f d(X509Certificate x509Certificate) {
        return v7.f.p(x509Certificate.getPublicKey().getEncoded()).s();
    }

    static v7.f e(X509Certificate x509Certificate) {
        return v7.f.p(x509Certificate.getPublicKey().getEncoded()).t();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> listB = b(str);
        if (listB.isEmpty()) {
            return;
        }
        t7.c cVar = this.f15526b;
        if (cVar != null) {
            list = cVar.a(list, str);
        }
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i8);
            int size2 = listB.size();
            v7.f fVarE = null;
            v7.f fVarD = null;
            for (int i9 = 0; i9 < size2; i9++) {
                b bVar = listB.get(i9);
                if (bVar.f15530c.equals("sha256/")) {
                    if (fVarE == null) {
                        fVarE = e(x509Certificate);
                    }
                    if (bVar.f15531d.equals(fVarE)) {
                        return;
                    }
                } else {
                    if (!bVar.f15530c.equals("sha1/")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f15530c);
                    }
                    if (fVarD == null) {
                        fVarD = d(x509Certificate);
                    }
                    if (bVar.f15531d.equals(fVarD)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i10 = 0; i10 < size3; i10++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i10);
            sb.append("\n    ");
            sb.append(c(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size4 = listB.size();
        for (int i11 = 0; i11 < size4; i11++) {
            b bVar2 = listB.get(i11);
            sb.append("\n    ");
            sb.append(bVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    List<b> b(String str) {
        List<b> listEmptyList = Collections.emptyList();
        for (b bVar : this.f15525a) {
            if (bVar.a(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                listEmptyList.add(bVar);
            }
        }
        return listEmptyList;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (l7.c.p(this.f15526b, fVar.f15526b) && this.f15525a.equals(fVar.f15525a)) {
                return true;
            }
        }
        return false;
    }

    f f(t7.c cVar) {
        return l7.c.p(this.f15526b, cVar) ? this : new f(this.f15525a, cVar);
    }

    public int hashCode() {
        t7.c cVar = this.f15526b;
        return ((cVar != null ? cVar.hashCode() : 0) * 31) + this.f15525a.hashCode();
    }
}
