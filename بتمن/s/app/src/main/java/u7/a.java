package u7;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import o7.e;
import okhttp3.a0;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.h;
import okhttp3.r;
import okhttp3.t;
import okhttp3.u;
import okhttp3.z;
import r7.g;
import v7.c;
import v7.j;

/* loaded from: classes.dex */
public final class a implements t {

    /* renamed from: d, reason: collision with root package name */
    private static final Charset f17090d = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final b f17091a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Set<String> f17092b;

    /* renamed from: c, reason: collision with root package name */
    private volatile EnumC0210a f17093c;

    /* renamed from: u7.a$a, reason: collision with other inner class name */
    public enum EnumC0210a {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f17094a = new C0211a();

        /* renamed from: u7.a$b$a, reason: collision with other inner class name */
        class C0211a implements b {
            C0211a() {
            }

            @Override // u7.a.b
            public void a(String str) {
                g.l().s(4, str, null);
            }
        }

        void a(String str);
    }

    public a() {
        this(b.f17094a);
    }

    public a(b bVar) {
        this.f17092b = Collections.emptySet();
        this.f17093c = EnumC0210a.NONE;
        this.f17091a = bVar;
    }

    private static boolean b(r rVar) {
        String strC = rVar.c("Content-Encoding");
        return (strC == null || strC.equalsIgnoreCase("identity") || strC.equalsIgnoreCase("gzip")) ? false : true;
    }

    static boolean c(c cVar) {
        try {
            c cVar2 = new c();
            cVar.C(cVar2, 0L, cVar.d0() < 64 ? cVar.d0() : 64L);
            for (int i8 = 0; i8 < 16; i8++) {
                if (cVar2.m()) {
                    return true;
                }
                int iB0 = cVar2.b0();
                if (Character.isISOControl(iB0) && !Character.isWhitespace(iB0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    private void d(r rVar, int i8) {
        String strI = this.f17092b.contains(rVar.e(i8)) ? "██" : rVar.i(i8);
        this.f17091a.a(rVar.e(i8) + ": " + strI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Long] */
    @Override // okhttp3.t
    public b0 a(t.a aVar) throws Exception {
        long j8;
        char c8;
        String string;
        b bVar;
        String str;
        j jVar;
        b bVar2;
        StringBuilder sb;
        String strF;
        String string2;
        StringBuilder sb2;
        EnumC0210a enumC0210a = this.f17093c;
        z zVarA = aVar.a();
        if (enumC0210a == EnumC0210a.NONE) {
            return aVar.d(zVarA);
        }
        boolean z8 = enumC0210a == EnumC0210a.BODY;
        boolean z9 = z8 || enumC0210a == EnumC0210a.HEADERS;
        a0 a0VarA = zVarA.a();
        boolean z10 = a0VarA != null;
        h hVarE = aVar.e();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("--> ");
        sb3.append(zVarA.f());
        sb3.append(' ');
        sb3.append(zVarA.i());
        sb3.append(hVarE != null ? " " + hVarE.a() : "");
        String string3 = sb3.toString();
        if (!z9 && z10) {
            string3 = string3 + " (" + a0VarA.a() + "-byte body)";
        }
        this.f17091a.a(string3);
        if (z9) {
            if (z10) {
                if (a0VarA.b() != null) {
                    this.f17091a.a("Content-Type: " + a0VarA.b());
                }
                if (a0VarA.a() != -1) {
                    this.f17091a.a("Content-Length: " + a0VarA.a());
                }
            }
            r rVarD = zVarA.d();
            int iH = rVarD.h();
            for (int i8 = 0; i8 < iH; i8++) {
                String strE = rVarD.e(i8);
                if (!"Content-Type".equalsIgnoreCase(strE) && !"Content-Length".equalsIgnoreCase(strE)) {
                    d(rVarD, i8);
                }
            }
            if (!z8 || !z10) {
                bVar2 = this.f17091a;
                sb = new StringBuilder();
                sb.append("--> END ");
                strF = zVarA.f();
            } else if (b(zVarA.d())) {
                bVar2 = this.f17091a;
                sb = new StringBuilder();
                sb.append("--> END ");
                sb.append(zVarA.f());
                strF = " (encoded body omitted)";
            } else {
                c cVar = new c();
                a0VarA.f(cVar);
                Charset charsetA = f17090d;
                u uVarB = a0VarA.b();
                if (uVarB != null) {
                    charsetA = uVarB.a(charsetA);
                }
                this.f17091a.a("");
                if (c(cVar)) {
                    this.f17091a.a(cVar.w(charsetA));
                    bVar2 = this.f17091a;
                    sb2 = new StringBuilder();
                    sb2.append("--> END ");
                    sb2.append(zVarA.f());
                    sb2.append(" (");
                    sb2.append(a0VarA.a());
                    sb2.append("-byte body)");
                } else {
                    bVar2 = this.f17091a;
                    sb2 = new StringBuilder();
                    sb2.append("--> END ");
                    sb2.append(zVarA.f());
                    sb2.append(" (binary ");
                    sb2.append(a0VarA.a());
                    sb2.append("-byte body omitted)");
                }
                string2 = sb2.toString();
                bVar2.a(string2);
            }
            sb.append(strF);
            string2 = sb.toString();
            bVar2.a(string2);
        }
        long jNanoTime = System.nanoTime();
        try {
            b0 b0VarD = aVar.d(zVarA);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            c0 c0VarA = b0VarD.a();
            long jF = c0VarA.f();
            String str2 = jF != -1 ? jF + "-byte" : "unknown-length";
            b bVar3 = this.f17091a;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("<-- ");
            sb4.append(b0VarD.e());
            if (b0VarD.t().isEmpty()) {
                string = "";
                j8 = jF;
                c8 = ' ';
            } else {
                StringBuilder sb5 = new StringBuilder();
                j8 = jF;
                c8 = ' ';
                sb5.append(' ');
                sb5.append(b0VarD.t());
                string = sb5.toString();
            }
            sb4.append(string);
            sb4.append(c8);
            sb4.append(b0VarD.F().i());
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            sb4.append(z9 ? "" : ", " + str2 + " body");
            sb4.append(')');
            bVar3.a(sb4.toString());
            if (z9) {
                r rVarO = b0VarD.o();
                int iH2 = rVarO.h();
                for (int i9 = 0; i9 < iH2; i9++) {
                    d(rVarO, i9);
                }
                if (!z8 || !e.c(b0VarD)) {
                    bVar = this.f17091a;
                    str = "<-- END HTTP";
                } else if (b(b0VarD.o())) {
                    bVar = this.f17091a;
                    str = "<-- END HTTP (encoded body omitted)";
                } else {
                    v7.e eVarR = c0VarA.r();
                    eVarR.A(Long.MAX_VALUE);
                    c cVarC = eVarR.c();
                    j jVar2 = null;
                    if ("gzip".equalsIgnoreCase(rVarO.c("Content-Encoding"))) {
                        ?? ValueOf = Long.valueOf(cVarC.d0());
                        try {
                            jVar = new j(cVarC.clone());
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            cVarC = new c();
                            cVarC.k0(jVar);
                            jVar.close();
                            jVar2 = ValueOf;
                        } catch (Throwable th2) {
                            th = th2;
                            jVar2 = jVar;
                            if (jVar2 != null) {
                                jVar2.close();
                            }
                            throw th;
                        }
                    }
                    Charset charsetA2 = f17090d;
                    u uVarH = c0VarA.h();
                    if (uVarH != null) {
                        charsetA2 = uVarH.a(charsetA2);
                    }
                    if (!c(cVarC)) {
                        this.f17091a.a("");
                        this.f17091a.a("<-- END HTTP (binary " + cVarC.d0() + "-byte body omitted)");
                        return b0VarD;
                    }
                    if (j8 != 0) {
                        this.f17091a.a("");
                        this.f17091a.a(cVarC.clone().w(charsetA2));
                    }
                    this.f17091a.a(jVar2 != null ? "<-- END HTTP (" + cVarC.d0() + "-byte, " + jVar2 + "-gzipped-byte body)" : "<-- END HTTP (" + cVarC.d0() + "-byte body)");
                }
                bVar.a(str);
            }
            return b0VarD;
        } catch (Exception e8) {
            this.f17091a.a("<-- HTTP FAILED: " + e8);
            throw e8;
        }
    }

    public a e(EnumC0210a enumC0210a) {
        if (enumC0210a == null) {
            throw new NullPointerException("level == null. Use Level.NONE instead.");
        }
        this.f17093c = enumC0210a;
        return this;
    }
}
