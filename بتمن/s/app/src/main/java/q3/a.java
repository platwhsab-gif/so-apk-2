package q3;

import com.pushpole.sdk.Constants;
import g4.j;

/* loaded from: classes.dex */
public final class a implements Comparable<a> {

    /* renamed from: g, reason: collision with root package name */
    public String f16108g;

    /* renamed from: h, reason: collision with root package name */
    public String f16109h;

    /* renamed from: i, reason: collision with root package name */
    public long f16110i;

    /* renamed from: j, reason: collision with root package name */
    public long f16111j;

    /* renamed from: k, reason: collision with root package name */
    public String f16112k;

    /* renamed from: l, reason: collision with root package name */
    public String f16113l;

    /* renamed from: m, reason: collision with root package name */
    private long f16114m;

    /* renamed from: n, reason: collision with root package name */
    boolean f16115n;

    public static a c(j jVar) {
        a aVar = new a();
        aVar.f16108g = jVar.h(Constants.a("\u0083tv~tzxr\u0081t\u0080x"), null);
        aVar.f16109h = jVar.h(Constants.a("t\u0083\u0083r\u0089x\u0085\u0086|\u0082\u0081"), null);
        aVar.f16112k = jVar.h(Constants.a("\u0086\u0085v"), null);
        aVar.f16113l = jVar.h(Constants.a("t\u0083\u0083r\u0081t\u0080x"), null);
        aVar.f16115n = jVar.k(Constants.a("{|wwx\u0081rt\u0083\u0083"), false);
        try {
            aVar.f16110i = Long.parseLong(jVar.h(Constants.a("y|\u0087"), "0"));
        } catch (NumberFormatException unused) {
            aVar.f16110i = 0L;
        }
        try {
            aVar.f16111j = Long.parseLong(jVar.h(Constants.a("\u007f\u0088\u0087"), "0"));
        } catch (NumberFormatException unused2) {
            aVar.f16111j = 0L;
        }
        try {
            aVar.f16114m = Long.parseLong(jVar.h(Constants.a("\u0087|\u0080x"), "0"));
        } catch (Exception unused3) {
            aVar.f16114m = System.currentTimeMillis();
        }
        return aVar;
    }

    public final j a() {
        j jVar = new j();
        jVar.put(Constants.a("\u0083tv~tzxr\u0081t\u0080x"), this.f16108g);
        jVar.put(Constants.a("t\u0083\u0083r\u0089x\u0085\u0086|\u0082\u0081"), this.f16109h);
        if (this.f16112k != null) {
            jVar.put(Constants.a("\u0086\u0085v"), this.f16112k);
        }
        if (this.f16110i != 0) {
            jVar.put(Constants.a("y|\u0087"), String.valueOf(this.f16110i));
        }
        if (this.f16111j != 0) {
            jVar.put(Constants.a("\u007f\u0088\u0087"), String.valueOf(this.f16111j));
        }
        String str = this.f16113l;
        if (str != null && !str.equalsIgnoreCase("null")) {
            jVar.put(Constants.a("t\u0083\u0083r\u0081t\u0080x"), this.f16113l);
        }
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        jVar.put(Constants.a("{|wwx\u0081rt\u0083\u0083"), String.valueOf(this.f16115n));
        return jVar;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
        long j8 = this.f16110i;
        long j9 = aVar.f16110i;
        if (j8 > j9) {
            return 1;
        }
        return j8 < j9 ? -1 : 0;
    }
}
