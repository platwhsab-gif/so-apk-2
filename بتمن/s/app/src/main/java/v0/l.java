package v0;

import ir.tapsell.sdk.models.requestModels.userExtraInfo.AppInfo;

/* loaded from: classes.dex */
public class l implements x1 {

    /* renamed from: a, reason: collision with root package name */
    private final o2.q f17362a;

    /* renamed from: b, reason: collision with root package name */
    private final long f17363b;

    /* renamed from: c, reason: collision with root package name */
    private final long f17364c;

    /* renamed from: d, reason: collision with root package name */
    private final long f17365d;

    /* renamed from: e, reason: collision with root package name */
    private final long f17366e;

    /* renamed from: f, reason: collision with root package name */
    private final int f17367f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f17368g;

    /* renamed from: h, reason: collision with root package name */
    private final long f17369h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f17370i;

    /* renamed from: j, reason: collision with root package name */
    private int f17371j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17372k;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private o2.q f17373a;

        /* renamed from: b, reason: collision with root package name */
        private int f17374b = 50000;

        /* renamed from: c, reason: collision with root package name */
        private int f17375c = 50000;

        /* renamed from: d, reason: collision with root package name */
        private int f17376d = 2500;

        /* renamed from: e, reason: collision with root package name */
        private int f17377e = 5000;

        /* renamed from: f, reason: collision with root package name */
        private int f17378f = -1;

        /* renamed from: g, reason: collision with root package name */
        private boolean f17379g = false;

        /* renamed from: h, reason: collision with root package name */
        private int f17380h = 0;

        /* renamed from: i, reason: collision with root package name */
        private boolean f17381i = false;

        /* renamed from: j, reason: collision with root package name */
        private boolean f17382j;

        public l a() {
            p2.a.f(!this.f17382j);
            this.f17382j = true;
            if (this.f17373a == null) {
                this.f17373a = new o2.q(true, 65536);
            }
            return new l(this.f17373a, this.f17374b, this.f17375c, this.f17376d, this.f17377e, this.f17378f, this.f17379g, this.f17380h, this.f17381i);
        }

        public a b(int i8, boolean z8) {
            p2.a.f(!this.f17382j);
            l.k(i8, 0, "backBufferDurationMs", "0");
            this.f17380h = i8;
            this.f17381i = z8;
            return this;
        }

        public a c(int i8, int i9, int i10, int i11) {
            p2.a.f(!this.f17382j);
            l.k(i10, 0, "bufferForPlaybackMs", "0");
            l.k(i11, 0, "bufferForPlaybackAfterRebufferMs", "0");
            l.k(i8, i10, "minBufferMs", "bufferForPlaybackMs");
            l.k(i8, i11, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            l.k(i9, i8, "maxBufferMs", "minBufferMs");
            this.f17374b = i8;
            this.f17375c = i9;
            this.f17376d = i10;
            this.f17377e = i11;
            return this;
        }

        public a d(boolean z8) {
            p2.a.f(!this.f17382j);
            this.f17379g = z8;
            return this;
        }

        public a e(int i8) {
            p2.a.f(!this.f17382j);
            this.f17378f = i8;
            return this;
        }
    }

    public l() {
        this(new o2.q(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected l(o2.q qVar, int i8, int i9, int i10, int i11, int i12, boolean z8, int i13, boolean z9) {
        k(i10, 0, "bufferForPlaybackMs", "0");
        k(i11, 0, "bufferForPlaybackAfterRebufferMs", "0");
        k(i8, i10, "minBufferMs", "bufferForPlaybackMs");
        k(i8, i11, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        k(i9, i8, "maxBufferMs", "minBufferMs");
        k(i13, 0, "backBufferDurationMs", "0");
        this.f17362a = qVar;
        this.f17363b = p2.m0.B0(i8);
        this.f17364c = p2.m0.B0(i9);
        this.f17365d = p2.m0.B0(i10);
        this.f17366e = p2.m0.B0(i11);
        this.f17367f = i12;
        this.f17371j = i12 == -1 ? 13107200 : i12;
        this.f17368g = z8;
        this.f17369h = p2.m0.B0(i13);
        this.f17370i = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(int i8, int i9, String str, String str2) {
        p2.a.b(i8 >= i9, str + " cannot be less than " + str2);
    }

    private static int m(int i8) {
        switch (i8) {
            case -2:
                return 0;
            case AppInfo.STATUS_NOT_FOUND /* -1 */:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    private void n(boolean z8) {
        int i8 = this.f17367f;
        if (i8 == -1) {
            i8 = 13107200;
        }
        this.f17371j = i8;
        this.f17372k = false;
        if (z8) {
            this.f17362a.g();
        }
    }

    @Override // v0.x1
    public void b() {
        n(false);
    }

    @Override // v0.x1
    public boolean c() {
        return this.f17370i;
    }

    @Override // v0.x1
    public void d(d3[] d3VarArr, u1.y0 y0Var, n2.t[] tVarArr) {
        int iL = this.f17367f;
        if (iL == -1) {
            iL = l(d3VarArr, tVarArr);
        }
        this.f17371j = iL;
        this.f17362a.h(iL);
    }

    @Override // v0.x1
    public long e() {
        return this.f17369h;
    }

    @Override // v0.x1
    public void f() {
        n(true);
    }

    @Override // v0.x1
    public boolean g(long j8, float f8, boolean z8, long j9) {
        long jE0 = p2.m0.e0(j8, f8);
        long jMin = z8 ? this.f17366e : this.f17365d;
        if (j9 != -9223372036854775807L) {
            jMin = Math.min(j9 / 2, jMin);
        }
        return jMin <= 0 || jE0 >= jMin || (!this.f17368g && this.f17362a.f() >= this.f17371j);
    }

    @Override // v0.x1
    public boolean h(long j8, long j9, float f8) {
        boolean z8 = true;
        boolean z9 = this.f17362a.f() >= this.f17371j;
        long jMin = this.f17363b;
        if (f8 > 1.0f) {
            jMin = Math.min(p2.m0.Z(jMin, f8), this.f17364c);
        }
        if (j9 < Math.max(jMin, 500000L)) {
            if (!this.f17368g && z9) {
                z8 = false;
            }
            this.f17372k = z8;
            if (!z8 && j9 < 500000) {
                p2.r.i("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j9 >= this.f17364c || z9) {
            this.f17372k = false;
        }
        return this.f17372k;
    }

    @Override // v0.x1
    public o2.b i() {
        return this.f17362a;
    }

    @Override // v0.x1
    public void j() {
        n(true);
    }

    protected int l(d3[] d3VarArr, n2.t[] tVarArr) {
        int iM = 0;
        for (int i8 = 0; i8 < d3VarArr.length; i8++) {
            if (tVarArr[i8] != null) {
                iM += m(d3VarArr[i8].h());
            }
        }
        return Math.max(13107200, iM);
    }
}
