package okhttp3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class v extends a0 {

    /* renamed from: f, reason: collision with root package name */
    public static final u f15692f = u.b("multipart/mixed");

    /* renamed from: g, reason: collision with root package name */
    public static final u f15693g = u.b("multipart/alternative");

    /* renamed from: h, reason: collision with root package name */
    public static final u f15694h = u.b("multipart/digest");

    /* renamed from: i, reason: collision with root package name */
    public static final u f15695i = u.b("multipart/parallel");

    /* renamed from: j, reason: collision with root package name */
    public static final u f15696j = u.b("multipart/form-data");

    /* renamed from: k, reason: collision with root package name */
    private static final byte[] f15697k = {58, 32};

    /* renamed from: l, reason: collision with root package name */
    private static final byte[] f15698l = {13, 10};

    /* renamed from: m, reason: collision with root package name */
    private static final byte[] f15699m = {45, 45};

    /* renamed from: a, reason: collision with root package name */
    private final v7.f f15700a;

    /* renamed from: b, reason: collision with root package name */
    private final u f15701b;

    /* renamed from: c, reason: collision with root package name */
    private final u f15702c;

    /* renamed from: d, reason: collision with root package name */
    private final List<b> f15703d;

    /* renamed from: e, reason: collision with root package name */
    private long f15704e = -1;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final v7.f f15705a;

        /* renamed from: b, reason: collision with root package name */
        private u f15706b;

        /* renamed from: c, reason: collision with root package name */
        private final List<b> f15707c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a(String str) {
            this.f15706b = v.f15692f;
            this.f15707c = new ArrayList();
            this.f15705a = v7.f.m(str);
        }

        public a a(r rVar, a0 a0Var) {
            return b(b.a(rVar, a0Var));
        }

        public a b(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.f15707c.add(bVar);
            return this;
        }

        public v c() {
            if (this.f15707c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new v(this.f15705a, this.f15706b, this.f15707c);
        }

        public a d(u uVar) {
            if (uVar == null) {
                throw new NullPointerException("type == null");
            }
            if (uVar.d().equals("multipart")) {
                this.f15706b = uVar;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + uVar);
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        final r f15708a;

        /* renamed from: b, reason: collision with root package name */
        final a0 f15709b;

        private b(r rVar, a0 a0Var) {
            this.f15708a = rVar;
            this.f15709b = a0Var;
        }

        public static b a(r rVar, a0 a0Var) {
            if (a0Var == null) {
                throw new NullPointerException("body == null");
            }
            if (rVar != null && rVar.c("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (rVar == null || rVar.c("Content-Length") == null) {
                return new b(rVar, a0Var);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    v(v7.f fVar, u uVar, List<b> list) {
        this.f15700a = fVar;
        this.f15701b = uVar;
        this.f15702c = u.b(uVar + "; boundary=" + fVar.z());
        this.f15703d = l7.c.s(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long g(v7.d dVar, boolean z8) throws IOException {
        v7.c cVar;
        if (z8) {
            dVar = new v7.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f15703d.size();
        long j8 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = this.f15703d.get(i8);
            r rVar = bVar.f15708a;
            a0 a0Var = bVar.f15709b;
            dVar.H(f15699m);
            dVar.J(this.f15700a);
            dVar.H(f15698l);
            if (rVar != null) {
                int iH = rVar.h();
                for (int i9 = 0; i9 < iH; i9++) {
                    dVar.v(rVar.e(i9)).H(f15697k).v(rVar.i(i9)).H(f15698l);
                }
            }
            u uVarB = a0Var.b();
            if (uVarB != null) {
                dVar.v("Content-Type: ").v(uVarB.toString()).H(f15698l);
            }
            long jA = a0Var.a();
            if (jA != -1) {
                dVar.v("Content-Length: ").Q(jA).H(f15698l);
            } else if (z8) {
                cVar.f();
                return -1L;
            }
            byte[] bArr = f15698l;
            dVar.H(bArr);
            if (z8) {
                j8 += jA;
            } else {
                a0Var.f(dVar);
            }
            dVar.H(bArr);
        }
        byte[] bArr2 = f15699m;
        dVar.H(bArr2);
        dVar.J(this.f15700a);
        dVar.H(bArr2);
        dVar.H(f15698l);
        if (!z8) {
            return j8;
        }
        long jD0 = j8 + cVar.d0();
        cVar.f();
        return jD0;
    }

    @Override // okhttp3.a0
    public long a() throws IOException {
        long j8 = this.f15704e;
        if (j8 != -1) {
            return j8;
        }
        long jG = g(null, true);
        this.f15704e = jG;
        return jG;
    }

    @Override // okhttp3.a0
    public u b() {
        return this.f15702c;
    }

    @Override // okhttp3.a0
    public void f(v7.d dVar) throws IOException {
        g(dVar, false);
    }
}
