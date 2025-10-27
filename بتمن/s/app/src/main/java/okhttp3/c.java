package okhttp3;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: n, reason: collision with root package name */
    public static final c f15490n = new a().c().a();

    /* renamed from: o, reason: collision with root package name */
    public static final c f15491o = new a().d().b(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15492a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f15493b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15494c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15495d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f15496e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f15497f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f15498g;

    /* renamed from: h, reason: collision with root package name */
    private final int f15499h;

    /* renamed from: i, reason: collision with root package name */
    private final int f15500i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f15501j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f15502k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f15503l;

    /* renamed from: m, reason: collision with root package name */
    String f15504m;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f15505a;

        /* renamed from: b, reason: collision with root package name */
        boolean f15506b;

        /* renamed from: c, reason: collision with root package name */
        int f15507c = -1;

        /* renamed from: d, reason: collision with root package name */
        int f15508d = -1;

        /* renamed from: e, reason: collision with root package name */
        int f15509e = -1;

        /* renamed from: f, reason: collision with root package name */
        boolean f15510f;

        /* renamed from: g, reason: collision with root package name */
        boolean f15511g;

        /* renamed from: h, reason: collision with root package name */
        boolean f15512h;

        public c a() {
            return new c(this);
        }

        public a b(int i8, TimeUnit timeUnit) {
            if (i8 >= 0) {
                long seconds = timeUnit.toSeconds(i8);
                this.f15508d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i8);
        }

        public a c() {
            this.f15505a = true;
            return this;
        }

        public a d() {
            this.f15510f = true;
            return this;
        }
    }

    c(a aVar) {
        this.f15492a = aVar.f15505a;
        this.f15493b = aVar.f15506b;
        this.f15494c = aVar.f15507c;
        this.f15495d = -1;
        this.f15496e = false;
        this.f15497f = false;
        this.f15498g = false;
        this.f15499h = aVar.f15508d;
        this.f15500i = aVar.f15509e;
        this.f15501j = aVar.f15510f;
        this.f15502k = aVar.f15511g;
        this.f15503l = aVar.f15512h;
    }

    private c(boolean z8, boolean z9, int i8, int i9, boolean z10, boolean z11, boolean z12, int i10, int i11, boolean z13, boolean z14, boolean z15, String str) {
        this.f15492a = z8;
        this.f15493b = z9;
        this.f15494c = i8;
        this.f15495d = i9;
        this.f15496e = z10;
        this.f15497f = z11;
        this.f15498g = z12;
        this.f15499h = i10;
        this.f15500i = i11;
        this.f15501j = z13;
        this.f15502k = z14;
        this.f15503l = z15;
        this.f15504m = str;
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        if (this.f15492a) {
            sb.append("no-cache, ");
        }
        if (this.f15493b) {
            sb.append("no-store, ");
        }
        if (this.f15494c != -1) {
            sb.append("max-age=");
            sb.append(this.f15494c);
            sb.append(", ");
        }
        if (this.f15495d != -1) {
            sb.append("s-maxage=");
            sb.append(this.f15495d);
            sb.append(", ");
        }
        if (this.f15496e) {
            sb.append("private, ");
        }
        if (this.f15497f) {
            sb.append("public, ");
        }
        if (this.f15498g) {
            sb.append("must-revalidate, ");
        }
        if (this.f15499h != -1) {
            sb.append("max-stale=");
            sb.append(this.f15499h);
            sb.append(", ");
        }
        if (this.f15500i != -1) {
            sb.append("min-fresh=");
            sb.append(this.f15500i);
            sb.append(", ");
        }
        if (this.f15501j) {
            sb.append("only-if-cached, ");
        }
        if (this.f15502k) {
            sb.append("no-transform, ");
        }
        if (this.f15503l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okhttp3.c k(okhttp3.r r22) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.c.k(okhttp3.r):okhttp3.c");
    }

    public boolean b() {
        return this.f15496e;
    }

    public boolean c() {
        return this.f15497f;
    }

    public int d() {
        return this.f15494c;
    }

    public int e() {
        return this.f15499h;
    }

    public int f() {
        return this.f15500i;
    }

    public boolean g() {
        return this.f15498g;
    }

    public boolean h() {
        return this.f15492a;
    }

    public boolean i() {
        return this.f15493b;
    }

    public boolean j() {
        return this.f15501j;
    }

    public String toString() {
        String str = this.f15504m;
        if (str != null) {
            return str;
        }
        String strA = a();
        this.f15504m = strA;
        return strA;
    }
}
