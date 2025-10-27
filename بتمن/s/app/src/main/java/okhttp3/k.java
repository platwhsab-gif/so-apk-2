package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: j, reason: collision with root package name */
    private static final Pattern f15632j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f15633k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    private static final Pattern f15634l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    private static final Pattern f15635m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    private final String f15636a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15637b;

    /* renamed from: c, reason: collision with root package name */
    private final long f15638c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15639d;

    /* renamed from: e, reason: collision with root package name */
    private final String f15640e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f15641f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f15642g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f15643h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f15644i;

    private k(String str, String str2, long j8, String str3, String str4, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f15636a = str;
        this.f15637b = str2;
        this.f15638c = j8;
        this.f15639d = str3;
        this.f15640e = str4;
        this.f15641f = z8;
        this.f15642g = z9;
        this.f15644i = z10;
        this.f15643h = z11;
    }

    private static int a(String str, int i8, int i9, boolean z8) {
        while (i8 < i9) {
            char cCharAt = str.charAt(i8);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z8)) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    private static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !l7.c.I(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[PHI: r0
  0x00c0: PHI (r0v15 long) = (r0v2 long), (r0v5 long) binds: [B:42:0x00be, B:53:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static okhttp3.k d(long r23, okhttp3.s r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.k.d(long, okhttp3.s, java.lang.String):okhttp3.k");
    }

    public static k e(s sVar, String str) {
        return d(System.currentTimeMillis(), sVar, str);
    }

    public static List<k> f(s sVar, r rVar) {
        List<String> listJ = rVar.j("Set-Cookie");
        int size = listJ.size();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            k kVarE = e(sVar, listJ.get(i8));
            if (kVarE != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVarE);
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    private static String g(String str) {
        if (str.endsWith(".")) {
            throw new IllegalArgumentException();
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        String strD = l7.c.d(str);
        if (strD != null) {
            return strD;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long h(java.lang.String r12, int r13, int r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.k.h(java.lang.String, int, int):long");
    }

    private static long i(String str) {
        try {
            long j8 = Long.parseLong(str);
            if (j8 <= 0) {
                return Long.MIN_VALUE;
            }
            return j8;
        } catch (NumberFormatException e8) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e8;
        }
    }

    public String c() {
        return this.f15636a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f15636a.equals(this.f15636a) && kVar.f15637b.equals(this.f15637b) && kVar.f15639d.equals(this.f15639d) && kVar.f15640e.equals(this.f15640e) && kVar.f15638c == this.f15638c && kVar.f15641f == this.f15641f && kVar.f15642g == this.f15642g && kVar.f15643h == this.f15643h && kVar.f15644i == this.f15644i;
    }

    public int hashCode() {
        int iHashCode = (((((((527 + this.f15636a.hashCode()) * 31) + this.f15637b.hashCode()) * 31) + this.f15639d.hashCode()) * 31) + this.f15640e.hashCode()) * 31;
        long j8 = this.f15638c;
        return ((((((((iHashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (!this.f15641f ? 1 : 0)) * 31) + (!this.f15642g ? 1 : 0)) * 31) + (!this.f15643h ? 1 : 0)) * 31) + (!this.f15644i ? 1 : 0);
    }

    String j(boolean z8) {
        String strA;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15636a);
        sb.append('=');
        sb.append(this.f15637b);
        if (this.f15643h) {
            if (this.f15638c == Long.MIN_VALUE) {
                strA = "; max-age=0";
            } else {
                sb.append("; expires=");
                strA = o7.d.a(new Date(this.f15638c));
            }
            sb.append(strA);
        }
        if (!this.f15644i) {
            sb.append("; domain=");
            if (z8) {
                sb.append(".");
            }
            sb.append(this.f15639d);
        }
        sb.append("; path=");
        sb.append(this.f15640e);
        if (this.f15641f) {
            sb.append("; secure");
        }
        if (this.f15642g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public String k() {
        return this.f15637b;
    }

    public String toString() {
        return j(false);
    }
}
