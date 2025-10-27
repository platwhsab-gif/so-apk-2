package b7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class b1 extends c1 {

    /* renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2968k = AtomicReferenceFieldUpdater.newUpdater(b1.class, Object.class, "_queue");

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2969l = AtomicReferenceFieldUpdater.newUpdater(b1.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    public static abstract class a implements Runnable, Comparable<a>, y0, kotlinx.coroutines.internal.e0 {

        /* renamed from: g, reason: collision with root package name */
        public long f2970g;

        /* renamed from: h, reason: collision with root package name */
        private Object f2971h;

        /* renamed from: i, reason: collision with root package name */
        private int f2972i;

        @Override // kotlinx.coroutines.internal.e0
        public void a(kotlinx.coroutines.internal.d0<?> d0Var) {
            if (!(this.f2971h != e1.f2977a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.f2971h = d0Var;
        }

        @Override // b7.y0
        public final synchronized void c() {
            Object obj = this.f2971h;
            if (obj == e1.f2977a) {
                return;
            }
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar != null) {
                bVar.g(this);
            }
            this.f2971h = e1.f2977a;
        }

        @Override // kotlinx.coroutines.internal.e0
        public kotlinx.coroutines.internal.d0<?> h() {
            Object obj = this.f2971h;
            if (obj instanceof kotlinx.coroutines.internal.d0) {
                return (kotlinx.coroutines.internal.d0) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.e0
        public void j(int i8) {
            this.f2972i = i8;
        }

        @Override // kotlinx.coroutines.internal.e0
        public int k() {
            return this.f2972i;
        }

        @Override // java.lang.Comparable
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            long j8 = this.f2970g - aVar.f2970g;
            if (j8 > 0) {
                return 1;
            }
            return j8 < 0 ? -1 : 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0040 A[Catch: all -> 0x0048, TryCatch #0 {, blocks: (B:9:0x000d, B:17:0x0021, B:25:0x0037, B:27:0x0040, B:28:0x0042, B:18:0x0024, B:22:0x002e), top: B:39:0x000d, outer: #1 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final synchronized int n(long r8, b7.b1.b r10, b7.b1 r11) {
            /*
                r7 = this;
                monitor-enter(r7)
                java.lang.Object r0 = r7.f2971h     // Catch: java.lang.Throwable -> L4b
                kotlinx.coroutines.internal.y r1 = b7.e1.b()     // Catch: java.lang.Throwable -> L4b
                if (r0 != r1) goto Lc
                r8 = 2
            La:
                monitor-exit(r7)
                return r8
            Lc:
                monitor-enter(r10)     // Catch: java.lang.Throwable -> L4b
                kotlinx.coroutines.internal.e0 r0 = r10.b()     // Catch: java.lang.Throwable -> L48
                b7.b1$a r0 = (b7.b1.a) r0     // Catch: java.lang.Throwable -> L48
                boolean r11 = b7.b1.g0(r11)     // Catch: java.lang.Throwable -> L48
                if (r11 == 0) goto L1d
                r8 = 1
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L4b
                monitor-exit(r7)
                return r8
            L1d:
                r1 = 0
                if (r0 != 0) goto L24
            L21:
                r10.f2973b = r8     // Catch: java.lang.Throwable -> L48
                goto L37
            L24:
                long r3 = r0.f2970g     // Catch: java.lang.Throwable -> L48
                long r5 = r3 - r8
                int r11 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r11 < 0) goto L2d
                goto L2e
            L2d:
                r8 = r3
            L2e:
                long r3 = r10.f2973b     // Catch: java.lang.Throwable -> L48
                long r3 = r8 - r3
                int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r11 <= 0) goto L37
                goto L21
            L37:
                long r8 = r7.f2970g     // Catch: java.lang.Throwable -> L48
                long r3 = r10.f2973b     // Catch: java.lang.Throwable -> L48
                long r8 = r8 - r3
                int r11 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r11 >= 0) goto L42
                r7.f2970g = r3     // Catch: java.lang.Throwable -> L48
            L42:
                r10.a(r7)     // Catch: java.lang.Throwable -> L48
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L4b
                r8 = 0
                goto La
            L48:
                r8 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> L4b
                throw r8     // Catch: java.lang.Throwable -> L4b
            L4b:
                r8 = move-exception
                monitor-exit(r7)
                goto L4f
            L4e:
                throw r8
            L4f:
                goto L4e
            */
            throw new UnsupportedOperationException("Method not decompiled: b7.b1.a.n(long, b7.b1$b, b7.b1):int");
        }

        public final boolean o(long j8) {
            return j8 - this.f2970g >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f2970g + ']';
        }
    }

    public static final class b extends kotlinx.coroutines.internal.d0<a> {

        /* renamed from: b, reason: collision with root package name */
        public long f2973b;

        public b(long j8) {
            this.f2973b = j8;
        }
    }

    private final void h0() {
        if (q0.a() && !l0()) {
            throw new AssertionError();
        }
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (l.a(f2968k, this, null, e1.f2978b)) {
                    return;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.p) {
                ((kotlinx.coroutines.internal.p) obj).d();
                return;
            } else {
                if (obj == e1.f2978b) {
                    return;
                }
                kotlinx.coroutines.internal.p pVar = new kotlinx.coroutines.internal.p(8, true);
                pVar.a((Runnable) obj);
                if (l.a(f2968k, this, obj, pVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable i0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.p) {
                kotlinx.coroutines.internal.p pVar = (kotlinx.coroutines.internal.p) obj;
                Object objJ = pVar.j();
                if (objJ != kotlinx.coroutines.internal.p.f14108h) {
                    return (Runnable) objJ;
                }
                l.a(f2968k, this, obj, pVar.i());
            } else {
                if (obj == e1.f2978b) {
                    return null;
                }
                if (l.a(f2968k, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean k0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (l0()) {
                return false;
            }
            if (obj == null) {
                if (l.a(f2968k, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.p) {
                kotlinx.coroutines.internal.p pVar = (kotlinx.coroutines.internal.p) obj;
                int iA = pVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    l.a(f2968k, this, obj, pVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == e1.f2978b) {
                    return false;
                }
                kotlinx.coroutines.internal.p pVar2 = new kotlinx.coroutines.internal.p(8, true);
                pVar2.a((Runnable) obj);
                pVar2.a(runnable);
                if (l.a(f2968k, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean l0() {
        return this._isCompleted;
    }

    private final void o0() {
        c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            b bVar = (b) this._delayed;
            a aVarI = bVar == null ? null : bVar.i();
            if (aVarI == null) {
                return;
            } else {
                e0(jNanoTime, aVarI);
            }
        }
    }

    private final int r0(long j8, a aVar) {
        if (l0()) {
            return 1;
        }
        b bVar = (b) this._delayed;
        if (bVar == null) {
            l.a(f2969l, this, null, new b(j8));
            Object obj = this._delayed;
            kotlin.jvm.internal.i.c(obj);
            bVar = (b) obj;
        }
        return aVar.n(j8, bVar, this);
    }

    private final void s0(boolean z8) {
        this._isCompleted = z8 ? 1 : 0;
    }

    private final boolean t0(a aVar) {
        b bVar = (b) this._delayed;
        return (bVar == null ? null : bVar.e()) == aVar;
    }

    @Override // b7.g0
    public final void M(n6.g gVar, Runnable runnable) {
        j0(runnable);
    }

    @Override // b7.a1
    protected long X() {
        if (super.X() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.p)) {
                return obj == e1.f2978b ? Long.MAX_VALUE : 0L;
            }
            if (!((kotlinx.coroutines.internal.p) obj).g()) {
                return 0L;
            }
        }
        b bVar = (b) this._delayed;
        a aVarE = bVar == null ? null : bVar.e();
        if (aVarE == null) {
            return Long.MAX_VALUE;
        }
        long j8 = aVarE.f2970g;
        c.a();
        return x6.f.b(j8 - System.nanoTime(), 0L);
    }

    public final void j0(Runnable runnable) {
        if (k0(runnable)) {
            f0();
        } else {
            s0.f3022m.j0(runnable);
        }
    }

    protected boolean m0() {
        if (!b0()) {
            return false;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.p) {
                return ((kotlinx.coroutines.internal.p) obj).g();
            }
            if (obj != e1.f2978b) {
                return false;
            }
        }
        return true;
    }

    public long n0() {
        a aVarH;
        if (c0()) {
            return 0L;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.d()) {
            c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (bVar) {
                    a aVarB = bVar.b();
                    aVarH = null;
                    if (aVarB != null) {
                        a aVar = aVarB;
                        if (aVar.o(jNanoTime) ? k0(aVar) : false) {
                            aVarH = bVar.h(0);
                        }
                    }
                }
            } while (aVarH != null);
        }
        Runnable runnableI0 = i0();
        if (runnableI0 == null) {
            return X();
        }
        runnableI0.run();
        return 0L;
    }

    protected final void p0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void q0(long j8, a aVar) {
        int iR0 = r0(j8, aVar);
        if (iR0 == 0) {
            if (t0(aVar)) {
                f0();
            }
        } else if (iR0 == 1) {
            e0(j8, aVar);
        } else if (iR0 != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    @Override // b7.a1
    protected void shutdown() {
        g2.f2985a.b();
        s0(true);
        h0();
        while (n0() <= 0) {
        }
        o0();
    }
}
