package j1;

import a1.h0;
import com.google.common.collect.q;
import j1.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p2.a0;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
final class j extends i {

    /* renamed from: n, reason: collision with root package name */
    private a f13471n;

    /* renamed from: o, reason: collision with root package name */
    private int f13472o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13473p;

    /* renamed from: q, reason: collision with root package name */
    private h0.d f13474q;

    /* renamed from: r, reason: collision with root package name */
    private h0.b f13475r;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final h0.d f13476a;

        /* renamed from: b, reason: collision with root package name */
        public final h0.b f13477b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f13478c;

        /* renamed from: d, reason: collision with root package name */
        public final h0.c[] f13479d;

        /* renamed from: e, reason: collision with root package name */
        public final int f13480e;

        public a(h0.d dVar, h0.b bVar, byte[] bArr, h0.c[] cVarArr, int i8) {
            this.f13476a = dVar;
            this.f13477b = bVar;
            this.f13478c = bArr;
            this.f13479d = cVarArr;
            this.f13480e = i8;
        }
    }

    j() {
    }

    static void n(a0 a0Var, long j8) {
        if (a0Var.b() < a0Var.f() + 4) {
            a0Var.L(Arrays.copyOf(a0Var.d(), a0Var.f() + 4));
        } else {
            a0Var.N(a0Var.f() + 4);
        }
        byte[] bArrD = a0Var.d();
        bArrD[a0Var.f() - 4] = (byte) (j8 & 255);
        bArrD[a0Var.f() - 3] = (byte) ((j8 >>> 8) & 255);
        bArrD[a0Var.f() - 2] = (byte) ((j8 >>> 16) & 255);
        bArrD[a0Var.f() - 1] = (byte) ((j8 >>> 24) & 255);
    }

    private static int o(byte b8, a aVar) {
        return !aVar.f13479d[p(b8, aVar.f13480e, 1)].f149a ? aVar.f13476a.f159g : aVar.f13476a.f160h;
    }

    static int p(byte b8, int i8, int i9) {
        return (b8 >> i9) & (255 >>> (8 - i8));
    }

    public static boolean r(a0 a0Var) {
        try {
            return h0.m(1, a0Var, true);
        } catch (m2 unused) {
            return false;
        }
    }

    @Override // j1.i
    protected void e(long j8) {
        super.e(j8);
        this.f13473p = j8 != 0;
        h0.d dVar = this.f13474q;
        this.f13472o = dVar != null ? dVar.f159g : 0;
    }

    @Override // j1.i
    protected long f(a0 a0Var) {
        if ((a0Var.d()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(a0Var.d()[0], (a) p2.a.h(this.f13471n));
        long j8 = this.f13473p ? (this.f13472o + iO) / 4 : 0;
        n(a0Var, j8);
        this.f13473p = true;
        this.f13472o = iO;
        return j8;
    }

    @Override // j1.i
    protected boolean i(a0 a0Var, long j8, i.b bVar) throws IOException {
        if (this.f13471n != null) {
            p2.a.e(bVar.f13469a);
            return false;
        }
        a aVarQ = q(a0Var);
        this.f13471n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        h0.d dVar = aVarQ.f13476a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f162j);
        arrayList.add(aVarQ.f13478c);
        bVar.f13469a = new r1.b().e0("audio/vorbis").G(dVar.f157e).Z(dVar.f156d).H(dVar.f154b).f0(dVar.f155c).T(arrayList).X(h0.c(q.o(aVarQ.f13477b.f147b))).E();
        return true;
    }

    @Override // j1.i
    protected void l(boolean z8) {
        super.l(z8);
        if (z8) {
            this.f13471n = null;
            this.f13474q = null;
            this.f13475r = null;
        }
        this.f13472o = 0;
        this.f13473p = false;
    }

    a q(a0 a0Var) throws IOException {
        h0.d dVar = this.f13474q;
        if (dVar == null) {
            this.f13474q = h0.k(a0Var);
            return null;
        }
        h0.b bVar = this.f13475r;
        if (bVar == null) {
            this.f13475r = h0.i(a0Var);
            return null;
        }
        byte[] bArr = new byte[a0Var.f()];
        System.arraycopy(a0Var.d(), 0, bArr, 0, a0Var.f());
        return new a(dVar, bVar, bArr, h0.l(a0Var, dVar.f154b), h0.a(r4.length - 1));
    }
}
