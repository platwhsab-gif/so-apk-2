package n7;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import n7.f;
import okhttp3.d0;
import okhttp3.i;
import okhttp3.o;
import okhttp3.t;
import okhttp3.w;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final okhttp3.a f15084a;

    /* renamed from: b, reason: collision with root package name */
    private f.a f15085b;

    /* renamed from: c, reason: collision with root package name */
    private d0 f15086c;

    /* renamed from: d, reason: collision with root package name */
    private final i f15087d;

    /* renamed from: e, reason: collision with root package name */
    public final okhttp3.d f15088e;

    /* renamed from: f, reason: collision with root package name */
    public final o f15089f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f15090g;

    /* renamed from: h, reason: collision with root package name */
    private final f f15091h;

    /* renamed from: i, reason: collision with root package name */
    private int f15092i;

    /* renamed from: j, reason: collision with root package name */
    private c f15093j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15094k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f15095l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f15096m;

    /* renamed from: n, reason: collision with root package name */
    private o7.c f15097n;

    public static final class a extends WeakReference<g> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f15098a;

        a(g gVar, Object obj) {
            super(gVar);
            this.f15098a = obj;
        }
    }

    public g(i iVar, okhttp3.a aVar, okhttp3.d dVar, o oVar, Object obj) {
        this.f15087d = iVar;
        this.f15084a = aVar;
        this.f15088e = dVar;
        this.f15089f = oVar;
        this.f15091h = new f(aVar, p(), dVar, oVar);
        this.f15090g = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.Socket e(boolean r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            r0 = 0
            if (r4 == 0) goto L5
            r1.f15097n = r0
        L5:
            r4 = 1
            if (r3 == 0) goto La
            r1.f15095l = r4
        La:
            n7.c r3 = r1.f15093j
            if (r3 == 0) goto L4a
            if (r2 == 0) goto L12
            r3.f15066k = r4
        L12:
            o7.c r2 = r1.f15097n
            if (r2 != 0) goto L4a
            boolean r2 = r1.f15095l
            if (r2 != 0) goto L1e
            boolean r2 = r3.f15066k
            if (r2 == 0) goto L4a
        L1e:
            r1.l(r3)
            n7.c r2 = r1.f15093j
            java.util.List<java.lang.ref.Reference<n7.g>> r2 = r2.f15069n
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L46
            n7.c r2 = r1.f15093j
            long r3 = java.lang.System.nanoTime()
            r2.f15070o = r3
            l7.a r2 = l7.a.f14403a
            okhttp3.i r3 = r1.f15087d
            n7.c r4 = r1.f15093j
            boolean r2 = r2.e(r3, r4)
            if (r2 == 0) goto L46
            n7.c r2 = r1.f15093j
            java.net.Socket r2 = r2.r()
            goto L47
        L46:
            r2 = r0
        L47:
            r1.f15093j = r0
            r0 = r2
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.g.e(boolean, boolean, boolean):java.net.Socket");
    }

    private c f(int i8, int i9, int i10, int i11, boolean z8) throws Throwable {
        c cVar;
        Socket socketN;
        c cVar2;
        Socket socketF;
        d0 d0VarC;
        boolean z9;
        boolean z10;
        f.a aVar;
        synchronized (this.f15087d) {
            if (this.f15095l) {
                throw new IllegalStateException("released");
            }
            if (this.f15097n != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.f15096m) {
                throw new IOException("Canceled");
            }
            cVar = this.f15093j;
            socketN = n();
            cVar2 = this.f15093j;
            socketF = null;
            if (cVar2 != null) {
                cVar = null;
            } else {
                cVar2 = null;
            }
            if (!this.f15094k) {
                cVar = null;
            }
            if (cVar2 == null) {
                l7.a.f14403a.h(this.f15087d, this.f15084a, this, null);
                c cVar3 = this.f15093j;
                if (cVar3 != null) {
                    cVar2 = cVar3;
                    z9 = true;
                    d0VarC = null;
                } else {
                    d0VarC = this.f15086c;
                }
            } else {
                d0VarC = null;
            }
            z9 = false;
        }
        l7.c.g(socketN);
        if (cVar != null) {
            this.f15089f.h(this.f15088e, cVar);
        }
        if (z9) {
            this.f15089f.g(this.f15088e, cVar2);
        }
        if (cVar2 != null) {
            this.f15086c = this.f15093j.q();
            return cVar2;
        }
        if (d0VarC != null || ((aVar = this.f15085b) != null && aVar.b())) {
            z10 = false;
        } else {
            this.f15085b = this.f15091h.e();
            z10 = true;
        }
        synchronized (this.f15087d) {
            if (this.f15096m) {
                throw new IOException("Canceled");
            }
            if (z10) {
                List<d0> listA = this.f15085b.a();
                int size = listA.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        break;
                    }
                    d0 d0Var = listA.get(i12);
                    l7.a.f14403a.h(this.f15087d, this.f15084a, this, d0Var);
                    c cVar4 = this.f15093j;
                    if (cVar4 != null) {
                        this.f15086c = d0Var;
                        cVar2 = cVar4;
                        z9 = true;
                        break;
                    }
                    i12++;
                }
            }
            if (!z9) {
                if (d0VarC == null) {
                    d0VarC = this.f15085b.c();
                }
                this.f15086c = d0VarC;
                this.f15092i = 0;
                cVar2 = new c(this.f15087d, d0VarC);
                a(cVar2, false);
            }
        }
        if (z9) {
            this.f15089f.g(this.f15088e, cVar2);
            return cVar2;
        }
        cVar2.e(i8, i9, i10, i11, z8, this.f15088e, this.f15089f);
        p().a(cVar2.q());
        synchronized (this.f15087d) {
            this.f15094k = true;
            l7.a.f14403a.i(this.f15087d, cVar2);
            if (cVar2.o()) {
                socketF = l7.a.f14403a.f(this.f15087d, this.f15084a, this);
                cVar2 = this.f15093j;
            }
        }
        l7.c.g(socketF);
        this.f15089f.g(this.f15088e, cVar2);
        return cVar2;
    }

    private c g(int i8, int i9, int i10, int i11, boolean z8, boolean z9) throws Throwable {
        while (true) {
            c cVarF = f(i8, i9, i10, i11, z8);
            synchronized (this.f15087d) {
                if (cVarF.f15067l == 0 && !cVarF.o()) {
                    return cVarF;
                }
                if (cVarF.n(z9)) {
                    return cVarF;
                }
                j();
            }
        }
    }

    private void l(c cVar) {
        int size = cVar.f15069n.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (cVar.f15069n.get(i8).get() == this) {
                cVar.f15069n.remove(i8);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private Socket n() {
        c cVar = this.f15093j;
        if (cVar == null || !cVar.f15066k) {
            return null;
        }
        return e(false, false, true);
    }

    private d p() {
        return l7.a.f14403a.j(this.f15087d);
    }

    public void a(c cVar, boolean z8) {
        if (this.f15093j != null) {
            throw new IllegalStateException();
        }
        this.f15093j = cVar;
        this.f15094k = z8;
        cVar.f15069n.add(new a(this, this.f15090g));
    }

    public void b() {
        o7.c cVar;
        c cVar2;
        synchronized (this.f15087d) {
            this.f15096m = true;
            cVar = this.f15097n;
            cVar2 = this.f15093j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.d();
        }
    }

    public o7.c c() {
        o7.c cVar;
        synchronized (this.f15087d) {
            cVar = this.f15097n;
        }
        return cVar;
    }

    public synchronized c d() {
        return this.f15093j;
    }

    public boolean h() {
        f.a aVar;
        return this.f15086c != null || ((aVar = this.f15085b) != null && aVar.b()) || this.f15091h.c();
    }

    public o7.c i(w wVar, t.a aVar, boolean z8) {
        try {
            o7.c cVarP = g(aVar.f(), aVar.b(), aVar.c(), wVar.A(), wVar.G(), z8).p(wVar, aVar, this);
            synchronized (this.f15087d) {
                this.f15097n = cVarP;
            }
            return cVarP;
        } catch (IOException e8) {
            throw new e(e8);
        }
    }

    public void j() {
        c cVar;
        Socket socketE;
        synchronized (this.f15087d) {
            cVar = this.f15093j;
            socketE = e(true, false, false);
            if (this.f15093j != null) {
                cVar = null;
            }
        }
        l7.c.g(socketE);
        if (cVar != null) {
            this.f15089f.h(this.f15088e, cVar);
        }
    }

    public void k() {
        c cVar;
        Socket socketE;
        synchronized (this.f15087d) {
            cVar = this.f15093j;
            socketE = e(false, true, false);
            if (this.f15093j != null) {
                cVar = null;
            }
        }
        l7.c.g(socketE);
        if (cVar != null) {
            l7.a.f14403a.k(this.f15088e, null);
            this.f15089f.h(this.f15088e, cVar);
            this.f15089f.a(this.f15088e);
        }
    }

    public Socket m(c cVar) {
        if (this.f15097n != null || this.f15093j.f15069n.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<g> reference = this.f15093j.f15069n.get(0);
        Socket socketE = e(true, false, false);
        this.f15093j = cVar;
        cVar.f15069n.add(reference);
        return socketE;
    }

    public d0 o() {
        return this.f15086c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
    
        if (r7 != q7.b.CANCEL) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:8:0x0012, B:13:0x001e, B:28:0x0044, B:30:0x004e, B:34:0x0054, B:11:0x001a, B:14:0x0021, B:16:0x0025, B:18:0x002b, B:20:0x002f, B:22:0x0035, B:25:0x003b), top: B:44:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(java.io.IOException r7) {
        /*
            r6 = this;
            okhttp3.i r0 = r6.f15087d
            monitor-enter(r0)
            boolean r1 = r7 instanceof q7.n     // Catch: java.lang.Throwable -> L62
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L21
            q7.n r7 = (q7.n) r7     // Catch: java.lang.Throwable -> L62
            q7.b r7 = r7.f16321g     // Catch: java.lang.Throwable -> L62
            q7.b r1 = q7.b.REFUSED_STREAM     // Catch: java.lang.Throwable -> L62
            if (r7 != r1) goto L1a
            int r7 = r6.f15092i     // Catch: java.lang.Throwable -> L62
            int r7 = r7 + r4
            r6.f15092i = r7     // Catch: java.lang.Throwable -> L62
            if (r7 <= r4) goto L43
            goto L1e
        L1a:
            q7.b r1 = q7.b.CANCEL     // Catch: java.lang.Throwable -> L62
            if (r7 == r1) goto L43
        L1e:
            r6.f15086c = r3     // Catch: java.lang.Throwable -> L62
            goto L41
        L21:
            n7.c r1 = r6.f15093j     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L43
            boolean r1 = r1.o()     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L2f
            boolean r1 = r7 instanceof q7.a     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L43
        L2f:
            n7.c r1 = r6.f15093j     // Catch: java.lang.Throwable -> L62
            int r1 = r1.f15067l     // Catch: java.lang.Throwable -> L62
            if (r1 != 0) goto L41
            okhttp3.d0 r1 = r6.f15086c     // Catch: java.lang.Throwable -> L62
            if (r1 == 0) goto L1e
            if (r7 == 0) goto L1e
            n7.f r5 = r6.f15091h     // Catch: java.lang.Throwable -> L62
            r5.a(r1, r7)     // Catch: java.lang.Throwable -> L62
            goto L1e
        L41:
            r7 = 1
            goto L44
        L43:
            r7 = 0
        L44:
            n7.c r1 = r6.f15093j     // Catch: java.lang.Throwable -> L62
            java.net.Socket r7 = r6.e(r7, r2, r4)     // Catch: java.lang.Throwable -> L62
            n7.c r2 = r6.f15093j     // Catch: java.lang.Throwable -> L62
            if (r2 != 0) goto L54
            boolean r2 = r6.f15094k     // Catch: java.lang.Throwable -> L62
            if (r2 != 0) goto L53
            goto L54
        L53:
            r3 = r1
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L62
            l7.c.g(r7)
            if (r3 == 0) goto L61
            okhttp3.o r7 = r6.f15089f
            okhttp3.d r0 = r6.f15088e
            r7.h(r0, r3)
        L61:
            return
        L62:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L62
            goto L66
        L65:
            throw r7
        L66:
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.g.q(java.io.IOException):void");
    }

    public void r(boolean z8, o7.c cVar, long j8, IOException iOException) {
        c cVar2;
        Socket socketE;
        boolean z9;
        this.f15089f.p(this.f15088e, j8);
        synchronized (this.f15087d) {
            if (cVar != null) {
                if (cVar == this.f15097n) {
                    if (!z8) {
                        this.f15093j.f15067l++;
                    }
                    cVar2 = this.f15093j;
                    socketE = e(z8, false, true);
                    if (this.f15093j != null) {
                        cVar2 = null;
                    }
                    z9 = this.f15095l;
                }
            }
            throw new IllegalStateException("expected " + this.f15097n + " but was " + cVar);
        }
        l7.c.g(socketE);
        if (cVar2 != null) {
            this.f15089f.h(this.f15088e, cVar2);
        }
        if (iOException != null) {
            this.f15089f.b(this.f15088e, l7.a.f14403a.k(this.f15088e, iOException));
        } else if (z9) {
            l7.a.f14403a.k(this.f15088e, null);
            this.f15089f.a(this.f15088e);
        }
    }

    public String toString() {
        c cVarD = d();
        return cVarD != null ? cVarD.toString() : this.f15084a.toString();
    }
}
