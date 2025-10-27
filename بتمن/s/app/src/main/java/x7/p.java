package x7;

import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.a0;
import okhttp3.p;
import okhttp3.r;
import okhttp3.s;
import okhttp3.v;
import okhttp3.z;

/* loaded from: classes.dex */
final class p {

    /* renamed from: l, reason: collision with root package name */
    private static final char[] f18874l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m, reason: collision with root package name */
    private static final Pattern f18875m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a, reason: collision with root package name */
    private final String f18876a;

    /* renamed from: b, reason: collision with root package name */
    private final okhttp3.s f18877b;

    /* renamed from: c, reason: collision with root package name */
    private String f18878c;

    /* renamed from: d, reason: collision with root package name */
    private s.a f18879d;

    /* renamed from: e, reason: collision with root package name */
    private final z.a f18880e = new z.a();

    /* renamed from: f, reason: collision with root package name */
    private final r.a f18881f;

    /* renamed from: g, reason: collision with root package name */
    private okhttp3.u f18882g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f18883h;

    /* renamed from: i, reason: collision with root package name */
    private v.a f18884i;

    /* renamed from: j, reason: collision with root package name */
    private p.a f18885j;

    /* renamed from: k, reason: collision with root package name */
    private a0 f18886k;

    private static class a extends a0 {

        /* renamed from: a, reason: collision with root package name */
        private final a0 f18887a;

        /* renamed from: b, reason: collision with root package name */
        private final okhttp3.u f18888b;

        a(a0 a0Var, okhttp3.u uVar) {
            this.f18887a = a0Var;
            this.f18888b = uVar;
        }

        @Override // okhttp3.a0
        public long a() throws IOException {
            return this.f18887a.a();
        }

        @Override // okhttp3.a0
        public okhttp3.u b() {
            return this.f18888b;
        }

        @Override // okhttp3.a0
        public void f(v7.d dVar) throws IOException {
            this.f18887a.f(dVar);
        }
    }

    p(String str, okhttp3.s sVar, String str2, okhttp3.r rVar, okhttp3.u uVar, boolean z8, boolean z9, boolean z10) {
        this.f18876a = str;
        this.f18877b = sVar;
        this.f18878c = str2;
        this.f18882g = uVar;
        this.f18883h = z8;
        this.f18881f = rVar != null ? rVar.f() : new r.a();
        if (z9) {
            this.f18885j = new p.a();
        } else if (z10) {
            v.a aVar = new v.a();
            this.f18884i = aVar;
            aVar.d(okhttp3.v.f15696j);
        }
    }

    private static String i(String str, boolean z8) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z8 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                v7.c cVar = new v7.c();
                cVar.s0(str, 0, iCharCount);
                j(cVar, str, iCharCount, length, z8);
                return cVar.Z();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    private static void j(v7.c cVar, String str, int i8, int i9, boolean z8) {
        v7.c cVar2 = null;
        while (i8 < i9) {
            int iCodePointAt = str.codePointAt(i8);
            if (!z8 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z8 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (cVar2 == null) {
                        cVar2 = new v7.c();
                    }
                    cVar2.t0(iCodePointAt);
                    while (!cVar2.m()) {
                        int i10 = cVar2.readByte() & 255;
                        cVar.n(37);
                        char[] cArr = f18874l;
                        cVar.n(cArr[(i10 >> 4) & 15]);
                        cVar.n(cArr[i10 & 15]);
                    }
                } else {
                    cVar.t0(iCodePointAt);
                }
            }
            i8 += Character.charCount(iCodePointAt);
        }
    }

    void a(String str, String str2, boolean z8) {
        if (z8) {
            this.f18885j.b(str, str2);
        } else {
            this.f18885j.a(str, str2);
        }
    }

    void b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f18881f.a(str, str2);
            return;
        }
        try {
            this.f18882g = okhttp3.u.b(str2);
        } catch (IllegalArgumentException e8) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e8);
        }
    }

    void c(okhttp3.r rVar) {
        this.f18881f.b(rVar);
    }

    void d(okhttp3.r rVar, a0 a0Var) {
        this.f18884i.a(rVar, a0Var);
    }

    void e(v.b bVar) {
        this.f18884i.b(bVar);
    }

    void f(String str, String str2, boolean z8) {
        if (this.f18878c == null) {
            throw new AssertionError();
        }
        String strI = i(str2, z8);
        String strReplace = this.f18878c.replace("{" + str + "}", strI);
        if (!f18875m.matcher(strReplace).matches()) {
            this.f18878c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    void g(String str, String str2, boolean z8) {
        String str3 = this.f18878c;
        if (str3 != null) {
            s.a aVarQ = this.f18877b.q(str3);
            this.f18879d = aVarQ;
            if (aVarQ == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f18877b + ", Relative: " + this.f18878c);
            }
            this.f18878c = null;
        }
        if (z8) {
            this.f18879d.a(str, str2);
        } else {
            this.f18879d.b(str, str2);
        }
    }

    <T> void h(Class<T> cls, T t8) {
        this.f18880e.g(cls, t8);
    }

    z.a k() {
        okhttp3.s sVarC;
        s.a aVar = this.f18879d;
        if (aVar != null) {
            sVarC = aVar.c();
        } else {
            sVarC = this.f18877b.C(this.f18878c);
            if (sVarC == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f18877b + ", Relative: " + this.f18878c);
            }
        }
        a0 aVar2 = this.f18886k;
        if (aVar2 == null) {
            p.a aVar3 = this.f18885j;
            if (aVar3 != null) {
                aVar2 = aVar3.c();
            } else {
                v.a aVar4 = this.f18884i;
                if (aVar4 != null) {
                    aVar2 = aVar4.c();
                } else if (this.f18883h) {
                    aVar2 = a0.d(null, new byte[0]);
                }
            }
        }
        okhttp3.u uVar = this.f18882g;
        if (uVar != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, uVar);
            } else {
                this.f18881f.a("Content-Type", uVar.toString());
            }
        }
        return this.f18880e.i(sVarC).d(this.f18881f.e()).e(this.f18876a, aVar2);
    }

    void l(a0 a0Var) {
        this.f18886k = a0Var;
    }

    void m(Object obj) {
        this.f18878c = obj.toString();
    }
}
