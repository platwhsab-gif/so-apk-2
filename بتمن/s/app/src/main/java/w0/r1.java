package w0;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import u1.x;
import v0.r3;
import w0.c;
import w0.t1;

/* loaded from: classes.dex */
public final class r1 implements t1 {

    /* renamed from: h, reason: collision with root package name */
    public static final s2.o<String> f18146h = new s2.o() { // from class: w0.q1
        @Override // s2.o
        public final Object get() {
            return r1.k();
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private static final Random f18147i = new Random();

    /* renamed from: a, reason: collision with root package name */
    private final r3.d f18148a;

    /* renamed from: b, reason: collision with root package name */
    private final r3.b f18149b;

    /* renamed from: c, reason: collision with root package name */
    private final HashMap<String, a> f18150c;

    /* renamed from: d, reason: collision with root package name */
    private final s2.o<String> f18151d;

    /* renamed from: e, reason: collision with root package name */
    private t1.a f18152e;

    /* renamed from: f, reason: collision with root package name */
    private r3 f18153f;

    /* renamed from: g, reason: collision with root package name */
    private String f18154g;

    private final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f18155a;

        /* renamed from: b, reason: collision with root package name */
        private int f18156b;

        /* renamed from: c, reason: collision with root package name */
        private long f18157c;

        /* renamed from: d, reason: collision with root package name */
        private x.b f18158d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f18159e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f18160f;

        public a(String str, int i8, x.b bVar) {
            this.f18155a = str;
            this.f18156b = i8;
            this.f18157c = bVar == null ? -1L : bVar.f17016d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.f18158d = bVar;
        }

        private int l(r3 r3Var, r3 r3Var2, int i8) {
            if (i8 >= r3Var.t()) {
                if (i8 < r3Var2.t()) {
                    return i8;
                }
                return -1;
            }
            r3Var.r(i8, r1.this.f18148a);
            for (int i9 = r1.this.f18148a.f17624u; i9 <= r1.this.f18148a.f17625v; i9++) {
                int iF = r3Var2.f(r3Var.q(i9));
                if (iF != -1) {
                    return r3Var2.j(iF, r1.this.f18149b).f17598i;
                }
            }
            return -1;
        }

        public boolean i(int i8, x.b bVar) {
            if (bVar == null) {
                return i8 == this.f18156b;
            }
            x.b bVar2 = this.f18158d;
            return bVar2 == null ? !bVar.b() && bVar.f17016d == this.f18157c : bVar.f17016d == bVar2.f17016d && bVar.f17014b == bVar2.f17014b && bVar.f17015c == bVar2.f17015c;
        }

        public boolean j(c.a aVar) {
            long j8 = this.f18157c;
            if (j8 == -1) {
                return false;
            }
            x.b bVar = aVar.f18017d;
            if (bVar == null) {
                return this.f18156b != aVar.f18016c;
            }
            if (bVar.f17016d > j8) {
                return true;
            }
            if (this.f18158d == null) {
                return false;
            }
            int iF = aVar.f18015b.f(bVar.f17013a);
            int iF2 = aVar.f18015b.f(this.f18158d.f17013a);
            x.b bVar2 = aVar.f18017d;
            if (bVar2.f17016d < this.f18158d.f17016d || iF < iF2) {
                return false;
            }
            if (iF > iF2) {
                return true;
            }
            boolean zB = bVar2.b();
            x.b bVar3 = aVar.f18017d;
            if (!zB) {
                int i8 = bVar3.f17017e;
                return i8 == -1 || i8 > this.f18158d.f17014b;
            }
            int i9 = bVar3.f17014b;
            int i10 = bVar3.f17015c;
            x.b bVar4 = this.f18158d;
            int i11 = bVar4.f17014b;
            return i9 > i11 || (i9 == i11 && i10 > bVar4.f17015c);
        }

        public void k(int i8, x.b bVar) {
            if (this.f18157c == -1 && i8 == this.f18156b && bVar != null) {
                this.f18157c = bVar.f17016d;
            }
        }

        public boolean m(r3 r3Var, r3 r3Var2) {
            int iL = l(r3Var, r3Var2, this.f18156b);
            this.f18156b = iL;
            if (iL == -1) {
                return false;
            }
            x.b bVar = this.f18158d;
            return bVar == null || r3Var2.f(bVar.f17013a) != -1;
        }
    }

    public r1() {
        this(f18146h);
    }

    public r1(s2.o<String> oVar) {
        this.f18151d = oVar;
        this.f18148a = new r3.d();
        this.f18149b = new r3.b();
        this.f18150c = new HashMap<>();
        this.f18153f = r3.f17593g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k() {
        byte[] bArr = new byte[12];
        f18147i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    private a l(int i8, x.b bVar) {
        a aVar = null;
        long j8 = Long.MAX_VALUE;
        for (a aVar2 : this.f18150c.values()) {
            aVar2.k(i8, bVar);
            if (aVar2.i(i8, bVar)) {
                long j9 = aVar2.f18157c;
                if (j9 == -1 || j9 < j8) {
                    aVar = aVar2;
                    j8 = j9;
                } else if (j9 == j8 && ((a) p2.m0.j(aVar)).f18158d != null && aVar2.f18158d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = this.f18151d.get();
        a aVar3 = new a(str, i8, bVar);
        this.f18150c.put(str, aVar3);
        return aVar3;
    }

    private void m(c.a aVar) {
        if (aVar.f18015b.u()) {
            this.f18154g = null;
            return;
        }
        a aVar2 = this.f18150c.get(this.f18154g);
        a aVarL = l(aVar.f18016c, aVar.f18017d);
        this.f18154g = aVarL.f18155a;
        f(aVar);
        x.b bVar = aVar.f18017d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.f18157c == aVar.f18017d.f17016d && aVar2.f18158d != null && aVar2.f18158d.f17014b == aVar.f18017d.f17014b && aVar2.f18158d.f17015c == aVar.f18017d.f17015c) {
            return;
        }
        x.b bVar2 = aVar.f18017d;
        this.f18152e.s0(aVar, l(aVar.f18016c, new x.b(bVar2.f17013a, bVar2.f17016d)).f18155a, aVarL.f18155a);
    }

    @Override // w0.t1
    public synchronized String a() {
        return this.f18154g;
    }

    @Override // w0.t1
    public synchronized void b(c.a aVar) {
        p2.a.e(this.f18152e);
        r3 r3Var = this.f18153f;
        this.f18153f = aVar.f18015b;
        Iterator<a> it = this.f18150c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!next.m(r3Var, this.f18153f) || next.j(aVar)) {
                it.remove();
                if (next.f18159e) {
                    if (next.f18155a.equals(this.f18154g)) {
                        this.f18154g = null;
                    }
                    this.f18152e.a0(aVar, next.f18155a, false);
                }
            }
        }
        m(aVar);
    }

    @Override // w0.t1
    public synchronized void c(c.a aVar) {
        t1.a aVar2;
        this.f18154g = null;
        Iterator<a> it = this.f18150c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            it.remove();
            if (next.f18159e && (aVar2 = this.f18152e) != null) {
                aVar2.a0(aVar, next.f18155a, false);
            }
        }
    }

    @Override // w0.t1
    public void d(t1.a aVar) {
        this.f18152e = aVar;
    }

    @Override // w0.t1
    public synchronized void e(c.a aVar, int i8) {
        p2.a.e(this.f18152e);
        boolean z8 = i8 == 0;
        Iterator<a> it = this.f18150c.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.j(aVar)) {
                it.remove();
                if (next.f18159e) {
                    boolean zEquals = next.f18155a.equals(this.f18154g);
                    boolean z9 = z8 && zEquals && next.f18160f;
                    if (zEquals) {
                        this.f18154g = null;
                    }
                    this.f18152e.a0(aVar, next.f18155a, z9);
                }
            }
        }
        m(aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1 A[Catch: all -> 0x0118, TryCatch #0 {, blocks: (B:4:0x0005, B:8:0x0014, B:11:0x0025, B:13:0x0030, B:16:0x003a, B:23:0x004b, B:25:0x0057, B:26:0x005d, B:28:0x0061, B:30:0x0067, B:32:0x0080, B:34:0x00db, B:36:0x00e1, B:38:0x00f7, B:40:0x0103, B:42:0x0109), top: B:50:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    @Override // w0.t1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void f(w0.c.a r25) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.r1.f(w0.c$a):void");
    }

    @Override // w0.t1
    public synchronized String g(r3 r3Var, x.b bVar) {
        return l(r3Var.l(bVar.f17013a, this.f18149b).f17598i, bVar).f18155a;
    }
}
