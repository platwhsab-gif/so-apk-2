package u;

import android.util.Base64;
import java.util.List;
import w.h;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final String f16673a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16674b;

    /* renamed from: c, reason: collision with root package name */
    private final String f16675c;

    /* renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f16676d;

    /* renamed from: e, reason: collision with root package name */
    private final int f16677e = 0;

    /* renamed from: f, reason: collision with root package name */
    private final String f16678f;

    public d(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f16673a = (String) h.d(str);
        this.f16674b = (String) h.d(str2);
        this.f16675c = (String) h.d(str3);
        this.f16676d = (List) h.d(list);
        this.f16678f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List<List<byte[]>> b() {
        return this.f16676d;
    }

    public int c() {
        return this.f16677e;
    }

    String d() {
        return this.f16678f;
    }

    public String e() {
        return this.f16673a;
    }

    public String f() {
        return this.f16674b;
    }

    public String g() {
        return this.f16675c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f16673a + ", mProviderPackage: " + this.f16674b + ", mQuery: " + this.f16675c + ", mCertificates:");
        for (int i8 = 0; i8 < this.f16676d.size(); i8++) {
            sb.append(" [");
            List<byte[]> list = this.f16676d.get(i8);
            for (int i9 = 0; i9 < list.size(); i9++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i9), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f16677e);
        return sb.toString();
    }
}
