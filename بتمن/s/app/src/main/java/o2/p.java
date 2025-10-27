package o2;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import v0.o1;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f15246a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15247b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15248c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f15249d;

    /* renamed from: e, reason: collision with root package name */
    public final Map<String, String> f15250e;

    /* renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f15251f;

    /* renamed from: g, reason: collision with root package name */
    public final long f15252g;

    /* renamed from: h, reason: collision with root package name */
    public final long f15253h;

    /* renamed from: i, reason: collision with root package name */
    public final String f15254i;

    /* renamed from: j, reason: collision with root package name */
    public final int f15255j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f15256k;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private Uri f15257a;

        /* renamed from: b, reason: collision with root package name */
        private long f15258b;

        /* renamed from: c, reason: collision with root package name */
        private int f15259c;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f15260d;

        /* renamed from: e, reason: collision with root package name */
        private Map<String, String> f15261e;

        /* renamed from: f, reason: collision with root package name */
        private long f15262f;

        /* renamed from: g, reason: collision with root package name */
        private long f15263g;

        /* renamed from: h, reason: collision with root package name */
        private String f15264h;

        /* renamed from: i, reason: collision with root package name */
        private int f15265i;

        /* renamed from: j, reason: collision with root package name */
        private Object f15266j;

        public b() {
            this.f15259c = 1;
            this.f15261e = Collections.emptyMap();
            this.f15263g = -1L;
        }

        private b(p pVar) {
            this.f15257a = pVar.f15246a;
            this.f15258b = pVar.f15247b;
            this.f15259c = pVar.f15248c;
            this.f15260d = pVar.f15249d;
            this.f15261e = pVar.f15250e;
            this.f15262f = pVar.f15252g;
            this.f15263g = pVar.f15253h;
            this.f15264h = pVar.f15254i;
            this.f15265i = pVar.f15255j;
            this.f15266j = pVar.f15256k;
        }

        public p a() {
            p2.a.i(this.f15257a, "The uri must be set.");
            return new p(this.f15257a, this.f15258b, this.f15259c, this.f15260d, this.f15261e, this.f15262f, this.f15263g, this.f15264h, this.f15265i, this.f15266j);
        }

        public b b(int i8) {
            this.f15265i = i8;
            return this;
        }

        public b c(byte[] bArr) {
            this.f15260d = bArr;
            return this;
        }

        public b d(int i8) {
            this.f15259c = i8;
            return this;
        }

        public b e(Map<String, String> map) {
            this.f15261e = map;
            return this;
        }

        public b f(String str) {
            this.f15264h = str;
            return this;
        }

        public b g(long j8) {
            this.f15263g = j8;
            return this;
        }

        public b h(long j8) {
            this.f15262f = j8;
            return this;
        }

        public b i(Uri uri) {
            this.f15257a = uri;
            return this;
        }

        public b j(String str) {
            this.f15257a = Uri.parse(str);
            return this;
        }
    }

    static {
        o1.a("goog.exo.datasource");
    }

    public p(Uri uri) {
        this(uri, 0L, -1L);
    }

    private p(Uri uri, long j8, int i8, byte[] bArr, Map<String, String> map, long j9, long j10, String str, int i9, Object obj) {
        byte[] bArr2 = bArr;
        long j11 = j8 + j9;
        boolean z8 = true;
        p2.a.a(j11 >= 0);
        p2.a.a(j9 >= 0);
        if (j10 <= 0 && j10 != -1) {
            z8 = false;
        }
        p2.a.a(z8);
        this.f15246a = uri;
        this.f15247b = j8;
        this.f15248c = i8;
        this.f15249d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f15250e = Collections.unmodifiableMap(new HashMap(map));
        this.f15252g = j9;
        this.f15251f = j11;
        this.f15253h = j10;
        this.f15254i = str;
        this.f15255j = i9;
        this.f15256k = obj;
    }

    public p(Uri uri, long j8, long j9) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j8, j9, null, 0, null);
    }

    public static String c(int i8) {
        if (i8 == 1) {
            return "GET";
        }
        if (i8 == 2) {
            return "POST";
        }
        if (i8 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f15248c);
    }

    public boolean d(int i8) {
        return (this.f15255j & i8) == i8;
    }

    public p e(long j8) {
        long j9 = this.f15253h;
        return f(j8, j9 != -1 ? j9 - j8 : -1L);
    }

    public p f(long j8, long j9) {
        return (j8 == 0 && this.f15253h == j9) ? this : new p(this.f15246a, this.f15247b, this.f15248c, this.f15249d, this.f15250e, this.f15252g + j8, j9, this.f15254i, this.f15255j, this.f15256k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f15246a + ", " + this.f15252g + ", " + this.f15253h + ", " + this.f15254i + ", " + this.f15255j + "]";
    }
}
