package m7;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import o7.e;
import okhttp3.b0;
import okhttp3.r;
import okhttp3.z;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final z f14699a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f14700b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final long f14701a;

        /* renamed from: b, reason: collision with root package name */
        final z f14702b;

        /* renamed from: c, reason: collision with root package name */
        final b0 f14703c;

        /* renamed from: d, reason: collision with root package name */
        private Date f14704d;

        /* renamed from: e, reason: collision with root package name */
        private String f14705e;

        /* renamed from: f, reason: collision with root package name */
        private Date f14706f;

        /* renamed from: g, reason: collision with root package name */
        private String f14707g;

        /* renamed from: h, reason: collision with root package name */
        private Date f14708h;

        /* renamed from: i, reason: collision with root package name */
        private long f14709i;

        /* renamed from: j, reason: collision with root package name */
        private long f14710j;

        /* renamed from: k, reason: collision with root package name */
        private String f14711k;

        /* renamed from: l, reason: collision with root package name */
        private int f14712l;

        public a(long j8, z zVar, b0 b0Var) {
            this.f14712l = -1;
            this.f14701a = j8;
            this.f14702b = zVar;
            this.f14703c = b0Var;
            if (b0Var != null) {
                this.f14709i = b0Var.K();
                this.f14710j = b0Var.C();
                r rVarO = b0Var.o();
                int iH = rVarO.h();
                for (int i8 = 0; i8 < iH; i8++) {
                    String strE = rVarO.e(i8);
                    String strI = rVarO.i(i8);
                    if ("Date".equalsIgnoreCase(strE)) {
                        this.f14704d = o7.d.b(strI);
                        this.f14705e = strI;
                    } else if ("Expires".equalsIgnoreCase(strE)) {
                        this.f14708h = o7.d.b(strI);
                    } else if ("Last-Modified".equalsIgnoreCase(strE)) {
                        this.f14706f = o7.d.b(strI);
                        this.f14707g = strI;
                    } else if ("ETag".equalsIgnoreCase(strE)) {
                        this.f14711k = strI;
                    } else if ("Age".equalsIgnoreCase(strE)) {
                        this.f14712l = e.d(strI, -1);
                    }
                }
            }
        }

        private long a() {
            Date date = this.f14704d;
            long jMax = date != null ? Math.max(0L, this.f14710j - date.getTime()) : 0L;
            int i8 = this.f14712l;
            if (i8 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i8));
            }
            long j8 = this.f14710j;
            return jMax + (j8 - this.f14709i) + (this.f14701a - j8);
        }

        private long b() {
            if (this.f14703c.b().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            if (this.f14708h != null) {
                Date date = this.f14704d;
                long time = this.f14708h.getTime() - (date != null ? date.getTime() : this.f14710j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f14706f == null || this.f14703c.F().i().z() != null) {
                return 0L;
            }
            Date date2 = this.f14704d;
            long time2 = (date2 != null ? date2.getTime() : this.f14709i) - this.f14706f.getTime();
            if (time2 > 0) {
                return time2 / 10;
            }
            return 0L;
        }

        private c d() {
            if (this.f14703c == null) {
                return new c(this.f14702b, null);
            }
            if ((!this.f14702b.e() || this.f14703c.f() != null) && c.a(this.f14703c, this.f14702b)) {
                okhttp3.c cVarB = this.f14702b.b();
                if (cVarB.h() || e(this.f14702b)) {
                    return new c(this.f14702b, null);
                }
                okhttp3.c cVarB2 = this.f14703c.b();
                long jA = a();
                long jB = b();
                if (cVarB.d() != -1) {
                    jB = Math.min(jB, TimeUnit.SECONDS.toMillis(cVarB.d()));
                }
                long millis = 0;
                long millis2 = cVarB.f() != -1 ? TimeUnit.SECONDS.toMillis(cVarB.f()) : 0L;
                if (!cVarB2.g() && cVarB.e() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(cVarB.e());
                }
                if (!cVarB2.h()) {
                    long j8 = millis2 + jA;
                    if (j8 < millis + jB) {
                        b0.a aVarU = this.f14703c.u();
                        if (j8 >= jB) {
                            aVarU.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                        }
                        if (jA > 86400000 && f()) {
                            aVarU.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                        }
                        return new c(null, aVarU.c());
                    }
                }
                String str = this.f14711k;
                String str2 = "If-Modified-Since";
                if (str != null) {
                    str2 = "If-None-Match";
                } else if (this.f14706f != null) {
                    str = this.f14707g;
                } else {
                    if (this.f14704d == null) {
                        return new c(this.f14702b, null);
                    }
                    str = this.f14705e;
                }
                r.a aVarF = this.f14702b.d().f();
                l7.a.f14403a.b(aVarF, str2, str);
                return new c(this.f14702b.g().d(aVarF.e()).b(), this.f14703c);
            }
            return new c(this.f14702b, null);
        }

        private static boolean e(z zVar) {
            return (zVar.c("If-Modified-Since") == null && zVar.c("If-None-Match") == null) ? false : true;
        }

        private boolean f() {
            return this.f14703c.b().d() == -1 && this.f14708h == null;
        }

        public c c() {
            c cVarD = d();
            return (cVarD.f14699a == null || !this.f14702b.b().j()) ? cVarD : new c(null, null);
        }
    }

    c(z zVar, b0 b0Var) {
        this.f14699a = zVar;
        this.f14700b = b0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r3.b().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(okhttp3.b0 r3, okhttp3.z r4) {
        /*
            int r0 = r3.e()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.h(r0)
            if (r0 != 0) goto L5a
            okhttp3.c r0 = r3.b()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L5a
            okhttp3.c r0 = r3.b()
            boolean r0 = r0.c()
            if (r0 != 0) goto L5a
            okhttp3.c r0 = r3.b()
            boolean r0 = r0.b()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            okhttp3.c r3 = r3.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            okhttp3.c r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m7.c.a(okhttp3.b0, okhttp3.z):boolean");
    }
}
