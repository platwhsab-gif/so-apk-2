package kotlinx.coroutines.scheduling;

import b7.q0;
import b7.r0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import k6.r;
import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public final class a implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    volatile /* synthetic */ long controlState;

    /* renamed from: g, reason: collision with root package name */
    public final int f14133g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14134h;

    /* renamed from: i, reason: collision with root package name */
    public final long f14135i;

    /* renamed from: j, reason: collision with root package name */
    public final String f14136j;

    /* renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f14137k;

    /* renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.scheduling.d f14138l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReferenceArray<c> f14139m;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* renamed from: n, reason: collision with root package name */
    public static final C0166a f14128n = new C0166a(null);

    /* renamed from: r, reason: collision with root package name */
    public static final y f14132r = new y("NOT_IN_STACK");

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f14129o = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: p, reason: collision with root package name */
    static final /* synthetic */ AtomicLongFieldUpdater f14130p = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14131q = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    public static final class C0166a {
        private C0166a() {
        }

        public /* synthetic */ C0166a(kotlin.jvm.internal.e eVar) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14140a;

        static {
            int[] iArr = new int[d.values().length];
            iArr[d.PARKING.ordinal()] = 1;
            iArr[d.BLOCKING.ordinal()] = 2;
            iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            iArr[d.DORMANT.ordinal()] = 4;
            iArr[d.TERMINATED.ordinal()] = 5;
            f14140a = iArr;
        }
    }

    public final class c extends Thread {

        /* renamed from: n, reason: collision with root package name */
        static final /* synthetic */ AtomicIntegerFieldUpdater f14141n = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");

        /* renamed from: g, reason: collision with root package name */
        public final m f14142g;

        /* renamed from: h, reason: collision with root package name */
        public d f14143h;

        /* renamed from: i, reason: collision with root package name */
        private long f14144i;
        private volatile int indexInArray;

        /* renamed from: j, reason: collision with root package name */
        private long f14145j;

        /* renamed from: k, reason: collision with root package name */
        private int f14146k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f14147l;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private c() {
            setDaemon(true);
            this.f14142g = new m();
            this.f14143h = d.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f14132r;
            this.f14146k = v6.c.f17931g.b();
        }

        public c(int i8) {
            this();
            n(i8);
        }

        private final void a(int i8) {
            if (i8 == 0) {
                return;
            }
            a.f14130p.addAndGet(a.this, -2097152L);
            d dVar = this.f14143h;
            if (dVar != d.TERMINATED) {
                if (q0.a()) {
                    if (!(dVar == d.BLOCKING)) {
                        throw new AssertionError();
                    }
                }
                this.f14143h = d.DORMANT;
            }
        }

        private final void b(int i8) {
            if (i8 != 0 && r(d.BLOCKING)) {
                a.this.M();
            }
        }

        private final void c(i iVar) {
            int iO = iVar.f14166h.o();
            h(iO);
            b(iO);
            a.this.F(iVar);
            a(iO);
        }

        private final i d(boolean z8) {
            i iVarL;
            i iVarL2;
            if (z8) {
                boolean z9 = j(a.this.f14133g * 2) == 0;
                if (z9 && (iVarL2 = l()) != null) {
                    return iVarL2;
                }
                i iVarH = this.f14142g.h();
                if (iVarH != null) {
                    return iVarH;
                }
                if (!z9 && (iVarL = l()) != null) {
                    return iVarL;
                }
            } else {
                i iVarL3 = l();
                if (iVarL3 != null) {
                    return iVarL3;
                }
            }
            return s(false);
        }

        private final void h(int i8) {
            this.f14144i = 0L;
            if (this.f14143h == d.PARKING) {
                if (q0.a()) {
                    if (!(i8 == 1)) {
                        throw new AssertionError();
                    }
                }
                this.f14143h = d.BLOCKING;
            }
        }

        private final boolean i() {
            return this.nextParkedWorker != a.f14132r;
        }

        private final void k() {
            if (this.f14144i == 0) {
                this.f14144i = System.nanoTime() + a.this.f14135i;
            }
            LockSupport.parkNanos(a.this.f14135i);
            if (System.nanoTime() - this.f14144i >= 0) {
                this.f14144i = 0L;
                t();
            }
        }

        private final i l() {
            kotlinx.coroutines.scheduling.d dVar;
            if (j(2) == 0) {
                i iVarD = a.this.f14137k.d();
                if (iVarD != null) {
                    return iVarD;
                }
                dVar = a.this.f14138l;
            } else {
                i iVarD2 = a.this.f14138l.d();
                if (iVarD2 != null) {
                    return iVarD2;
                }
                dVar = a.this.f14137k;
            }
            return dVar.d();
        }

        private final void m() {
            loop0: while (true) {
                boolean z8 = false;
                while (!a.this.isTerminated() && this.f14143h != d.TERMINATED) {
                    i iVarE = e(this.f14147l);
                    if (iVarE != null) {
                        this.f14145j = 0L;
                        c(iVarE);
                    } else {
                        this.f14147l = false;
                        if (this.f14145j == 0) {
                            q();
                        } else if (z8) {
                            r(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f14145j);
                            this.f14145j = 0L;
                        } else {
                            z8 = true;
                        }
                    }
                }
                break loop0;
            }
            r(d.TERMINATED);
        }

        private final boolean p() {
            boolean z8;
            if (this.f14143h != d.CPU_ACQUIRED) {
                a aVar = a.this;
                while (true) {
                    long j8 = aVar.controlState;
                    if (((int) ((9223367638808264704L & j8) >> 42)) == 0) {
                        z8 = false;
                        break;
                    }
                    if (a.f14130p.compareAndSet(aVar, j8, j8 - 4398046511104L)) {
                        z8 = true;
                        break;
                    }
                }
                if (!z8) {
                    return false;
                }
                this.f14143h = d.CPU_ACQUIRED;
            }
            return true;
        }

        private final void q() {
            if (!i()) {
                a.this.y(this);
                return;
            }
            if (q0.a()) {
                if (!(this.f14142g.f() == 0)) {
                    throw new AssertionError();
                }
            }
            this.workerCtl = -1;
            while (i() && this.workerCtl == -1 && !a.this.isTerminated() && this.f14143h != d.TERMINATED) {
                r(d.PARKING);
                Thread.interrupted();
                k();
            }
        }

        private final i s(boolean z8) {
            if (q0.a()) {
                if (!(this.f14142g.f() == 0)) {
                    throw new AssertionError();
                }
            }
            int i8 = (int) (a.this.controlState & 2097151);
            if (i8 < 2) {
                return null;
            }
            int iJ = j(i8);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i9 = 0; i9 < i8; i9++) {
                iJ++;
                if (iJ > i8) {
                    iJ = 1;
                }
                c cVar = aVar.f14139m.get(iJ);
                if (cVar != null && cVar != this) {
                    if (q0.a()) {
                        if (!(this.f14142g.f() == 0)) {
                            throw new AssertionError();
                        }
                    }
                    m mVar = this.f14142g;
                    m mVar2 = cVar.f14142g;
                    long jK = z8 ? mVar.k(mVar2) : mVar.l(mVar2);
                    if (jK == -1) {
                        return this.f14142g.h();
                    }
                    if (jK > 0) {
                        jMin = Math.min(jMin, jK);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f14145j = jMin;
            return null;
        }

        private final void t() {
            a aVar = a.this;
            synchronized (aVar.f14139m) {
                if (aVar.isTerminated()) {
                    return;
                }
                if (((int) (aVar.controlState & 2097151)) <= aVar.f14133g) {
                    return;
                }
                if (f14141n.compareAndSet(this, -1, 1)) {
                    int iF = f();
                    n(0);
                    aVar.C(this, iF, 0);
                    int andDecrement = (int) (2097151 & a.f14130p.getAndDecrement(aVar));
                    if (andDecrement != iF) {
                        c cVar = aVar.f14139m.get(andDecrement);
                        kotlin.jvm.internal.i.c(cVar);
                        c cVar2 = cVar;
                        aVar.f14139m.set(iF, cVar2);
                        cVar2.n(iF);
                        aVar.C(cVar2, andDecrement, iF);
                    }
                    aVar.f14139m.set(andDecrement, null);
                    r rVar = r.f14034a;
                    this.f14143h = d.TERMINATED;
                }
            }
        }

        public final i e(boolean z8) {
            i iVarD;
            if (p()) {
                return d(z8);
            }
            if (!z8 || (iVarD = this.f14142g.h()) == null) {
                iVarD = a.this.f14138l.d();
            }
            return iVarD == null ? s(true) : iVarD;
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i8) {
            int i9 = this.f14146k;
            int i10 = i9 ^ (i9 << 13);
            int i11 = i10 ^ (i10 >> 17);
            int i12 = i11 ^ (i11 << 5);
            this.f14146k = i12;
            int i13 = i8 - 1;
            return (i13 & i8) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % i8;
        }

        public final void n(int i8) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f14136j);
            sb.append("-worker-");
            sb.append(i8 == 0 ? "TERMINATED" : String.valueOf(i8));
            setName(sb.toString());
            this.indexInArray = i8;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(d dVar) {
            d dVar2 = this.f14143h;
            boolean z8 = dVar2 == d.CPU_ACQUIRED;
            if (z8) {
                a.f14130p.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f14143h = dVar;
            }
            return z8;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(int i8, int i9, long j8, String str) {
        this.f14133g = i8;
        this.f14134h = i9;
        this.f14135i = j8;
        this.f14136j = str;
        if (!(i8 >= 1)) {
            throw new IllegalArgumentException(("Core pool size " + i8 + " should be at least 1").toString());
        }
        if (!(i9 >= i8)) {
            throw new IllegalArgumentException(("Max pool size " + i9 + " should be greater than or equals to core pool size " + i8).toString());
        }
        if (!(i9 <= 2097150)) {
            throw new IllegalArgumentException(("Max pool size " + i9 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j8 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j8 + " must be positive").toString());
        }
        this.f14137k = new kotlinx.coroutines.scheduling.d();
        this.f14138l = new kotlinx.coroutines.scheduling.d();
        this.parkedWorkersStack = 0L;
        this.f14139m = new AtomicReferenceArray<>(i9 + 1);
        this.controlState = i8 << 42;
        this._isTerminated = 0;
    }

    private final void L(boolean z8) {
        long jAddAndGet = f14130p.addAndGet(this, 2097152L);
        if (z8 || W() || U(jAddAndGet)) {
            return;
        }
        W();
    }

    private final i N(c cVar, i iVar, boolean z8) {
        if (cVar == null || cVar.f14143h == d.TERMINATED) {
            return iVar;
        }
        if (iVar.f14166h.o() == 0 && cVar.f14143h == d.BLOCKING) {
            return iVar;
        }
        cVar.f14147l = true;
        return cVar.f14142g.a(iVar, z8);
    }

    private final boolean U(long j8) {
        if (x6.f.a(((int) (2097151 & j8)) - ((int) ((j8 & 4398044413952L) >> 21)), 0) < this.f14133g) {
            int iB = b();
            if (iB == 1 && this.f14133g > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean V(a aVar, long j8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j8 = aVar.controlState;
        }
        return aVar.U(j8);
    }

    private final boolean W() {
        c cVarU;
        do {
            cVarU = u();
            if (cVarU == null) {
                return false;
            }
        } while (!c.f14141n.compareAndSet(cVarU, -1, 0));
        LockSupport.unpark(cVarU);
        return true;
    }

    private final boolean a(i iVar) {
        return (iVar.f14166h.o() == 1 ? this.f14138l : this.f14137k).a(iVar);
    }

    private final int b() {
        int i8;
        synchronized (this.f14139m) {
            if (isTerminated()) {
                i8 = -1;
            } else {
                long j8 = this.controlState;
                int i9 = (int) (j8 & 2097151);
                int iA = x6.f.a(i9 - ((int) ((j8 & 4398044413952L) >> 21)), 0);
                if (iA >= this.f14133g) {
                    return 0;
                }
                if (i9 >= this.f14134h) {
                    return 0;
                }
                int i10 = ((int) (this.controlState & 2097151)) + 1;
                if (!(i10 > 0 && this.f14139m.get(i10) == null)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                c cVar = new c(i10);
                this.f14139m.set(i10, cVar);
                if (!(i10 == ((int) (2097151 & f14130p.incrementAndGet(this))))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                cVar.start();
                i8 = iA + 1;
            }
            return i8;
        }
    }

    private final c f() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar != null && kotlin.jvm.internal.i.a(a.this, this)) {
            return cVar;
        }
        return null;
    }

    public static /* synthetic */ void o(a aVar, Runnable runnable, j jVar, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            jVar = g.f14163g;
        }
        if ((i8 & 4) != 0) {
            z8 = false;
        }
        aVar.h(runnable, jVar, z8);
    }

    private final int t(c cVar) {
        int iF;
        do {
            Object objG = cVar.g();
            if (objG == f14132r) {
                return -1;
            }
            if (objG == null) {
                return 0;
            }
            cVar = (c) objG;
            iF = cVar.f();
        } while (iF == 0);
        return iF;
    }

    private final c u() {
        while (true) {
            long j8 = this.parkedWorkersStack;
            c cVar = this.f14139m.get((int) (2097151 & j8));
            if (cVar == null) {
                return null;
            }
            long j9 = (2097152 + j8) & (-2097152);
            int iT = t(cVar);
            if (iT >= 0 && f14129o.compareAndSet(this, j8, iT | j9)) {
                cVar.o(f14132r);
                return cVar;
            }
        }
    }

    public final void C(c cVar, int i8, int i9) {
        while (true) {
            long j8 = this.parkedWorkersStack;
            int iT = (int) (2097151 & j8);
            long j9 = (2097152 + j8) & (-2097152);
            if (iT == i8) {
                iT = i9 == 0 ? t(cVar) : i9;
            }
            if (iT >= 0 && f14129o.compareAndSet(this, j8, j9 | iT)) {
                return;
            }
        }
    }

    public final void F(i iVar) {
        try {
            iVar.run();
        } finally {
            try {
            } finally {
            }
        }
    }

    public final void K(long j8) throws InterruptedException {
        int i8;
        if (f14131q.compareAndSet(this, 0, 1)) {
            c cVarF = f();
            synchronized (this.f14139m) {
                i8 = (int) (this.controlState & 2097151);
            }
            if (1 <= i8) {
                int i9 = 1;
                while (true) {
                    int i10 = i9 + 1;
                    c cVar = this.f14139m.get(i9);
                    kotlin.jvm.internal.i.c(cVar);
                    c cVar2 = cVar;
                    if (cVar2 != cVarF) {
                        while (cVar2.isAlive()) {
                            LockSupport.unpark(cVar2);
                            cVar2.join(j8);
                        }
                        d dVar = cVar2.f14143h;
                        if (q0.a()) {
                            if (!(dVar == d.TERMINATED)) {
                                throw new AssertionError();
                            }
                        }
                        cVar2.f14142g.g(this.f14138l);
                    }
                    if (i9 == i8) {
                        break;
                    } else {
                        i9 = i10;
                    }
                }
            }
            this.f14138l.b();
            this.f14137k.b();
            while (true) {
                i iVarE = cVarF == null ? null : cVarF.e(true);
                if (iVarE == null && (iVarE = this.f14137k.d()) == null && (iVarE = this.f14138l.d()) == null) {
                    break;
                } else {
                    F(iVarE);
                }
            }
            if (cVarF != null) {
                cVarF.r(d.TERMINATED);
            }
            if (q0.a()) {
                if (!(((int) ((this.controlState & 9223367638808264704L) >> 42)) == this.f14133g)) {
                    throw new AssertionError();
                }
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    public final void M() {
        if (W() || V(this, 0L, 1, null)) {
            return;
        }
        W();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        K(10000L);
    }

    public final i e(Runnable runnable, j jVar) {
        long jA = l.f14173f.a();
        if (!(runnable instanceof i)) {
            return new k(runnable, jA, jVar);
        }
        i iVar = (i) runnable;
        iVar.f14165g = jA;
        iVar.f14166h = jVar;
        return iVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        o(this, runnable, null, false, 6, null);
    }

    public final void h(Runnable runnable, j jVar, boolean z8) {
        b7.c.a();
        i iVarE = e(runnable, jVar);
        c cVarF = f();
        i iVarN = N(cVarF, iVarE, z8);
        if (iVarN != null && !a(iVarN)) {
            throw new RejectedExecutionException(kotlin.jvm.internal.i.k(this.f14136j, " was terminated"));
        }
        boolean z9 = z8 && cVarF != null;
        if (iVarE.f14166h.o() != 0) {
            L(z9);
        } else {
            if (z9) {
                return;
            }
            M();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public String toString() {
        int i8;
        int i9;
        int i10;
        int i11;
        StringBuilder sb;
        char c8;
        ArrayList arrayList = new ArrayList();
        int length = this.f14139m.length();
        int i12 = 0;
        if (1 < length) {
            i9 = 0;
            int i13 = 0;
            i10 = 0;
            i11 = 0;
            int i14 = 1;
            while (true) {
                int i15 = i14 + 1;
                c cVar = this.f14139m.get(i14);
                if (cVar != null) {
                    int iF = cVar.f14142g.f();
                    int i16 = b.f14140a[cVar.f14143h.ordinal()];
                    if (i16 != 1) {
                        if (i16 == 2) {
                            i9++;
                            sb = new StringBuilder();
                            sb.append(iF);
                            c8 = 'b';
                        } else if (i16 == 3) {
                            i13++;
                            sb = new StringBuilder();
                            sb.append(iF);
                            c8 = 'c';
                        } else if (i16 == 4) {
                            i10++;
                            if (iF > 0) {
                                sb = new StringBuilder();
                                sb.append(iF);
                                c8 = 'd';
                            }
                        } else if (i16 == 5) {
                            i11++;
                        }
                        sb.append(c8);
                        arrayList.add(sb.toString());
                    } else {
                        i12++;
                    }
                }
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
            }
            i8 = i12;
            i12 = i13;
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
        }
        long j8 = this.controlState;
        return this.f14136j + '@' + r0.b(this) + "[Pool Size {core = " + this.f14133g + ", max = " + this.f14134h + "}, Worker States {CPU = " + i12 + ", blocking = " + i9 + ", parked = " + i8 + ", dormant = " + i10 + ", terminated = " + i11 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f14137k.c() + ", global blocking queue size = " + this.f14138l.c() + ", Control State {created workers= " + ((int) (2097151 & j8)) + ", blocking tasks = " + ((int) ((4398044413952L & j8) >> 21)) + ", CPUs acquired = " + (this.f14133g - ((int) ((9223367638808264704L & j8) >> 42))) + "}]";
    }

    public final boolean y(c cVar) {
        long j8;
        long j9;
        int iF;
        if (cVar.g() != f14132r) {
            return false;
        }
        do {
            j8 = this.parkedWorkersStack;
            int i8 = (int) (2097151 & j8);
            j9 = (2097152 + j8) & (-2097152);
            iF = cVar.f();
            if (q0.a()) {
                if (!(iF != 0)) {
                    throw new AssertionError();
                }
            }
            cVar.o(this.f14139m.get(i8));
        } while (!f14129o.compareAndSet(this, j8, iF | j9));
        return true;
    }
}
