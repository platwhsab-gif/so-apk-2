package kotlinx.coroutines.scheduling;

import b7.q0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14174b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14175c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14176d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14177e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer");

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray<i> f14178a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ i b(m mVar, i iVar, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return mVar.a(iVar, z8);
    }

    private final i c(i iVar) {
        if (iVar.f14166h.o() == 1) {
            f14177e.incrementAndGet(this);
        }
        if (e() == 127) {
            return iVar;
        }
        int i8 = this.producerIndex & 127;
        while (this.f14178a.get(i8) != null) {
            Thread.yield();
        }
        this.f14178a.lazySet(i8, iVar);
        f14175c.incrementAndGet(this);
        return null;
    }

    private final void d(i iVar) {
        if (iVar != null) {
            if (iVar.f14166h.o() == 1) {
                int iDecrementAndGet = f14177e.decrementAndGet(this);
                if (q0.a()) {
                    if (!(iDecrementAndGet >= 0)) {
                        throw new AssertionError();
                    }
                }
            }
        }
    }

    private final i i() {
        i andSet;
        while (true) {
            int i8 = this.consumerIndex;
            if (i8 - this.producerIndex == 0) {
                return null;
            }
            int i9 = i8 & 127;
            if (f14176d.compareAndSet(this, i8, i8 + 1) && (andSet = this.f14178a.getAndSet(i9, null)) != null) {
                d(andSet);
                return andSet;
            }
        }
    }

    private final boolean j(d dVar) {
        i iVarI = i();
        if (iVarI == null) {
            return false;
        }
        dVar.a(iVarI);
        return true;
    }

    private final long m(m mVar, boolean z8) {
        i iVar;
        do {
            iVar = (i) mVar.lastScheduledTask;
            if (iVar == null) {
                return -2L;
            }
            if (z8) {
                if (!(iVar.f14166h.o() == 1)) {
                    return -2L;
                }
            }
            long jA = l.f14173f.a() - iVar.f14165g;
            long j8 = l.f14168a;
            if (jA < j8) {
                return j8 - jA;
            }
        } while (!b7.l.a(f14174b, mVar, iVar, null));
        b(this, iVar, false, 2, null);
        return -1L;
    }

    public final i a(i iVar, boolean z8) {
        if (z8) {
            return c(iVar);
        }
        i iVar2 = (i) f14174b.getAndSet(this, iVar);
        if (iVar2 == null) {
            return null;
        }
        return c(iVar2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(d dVar) {
        i iVar = (i) f14174b.getAndSet(this, null);
        if (iVar != null) {
            dVar.a(iVar);
        }
        while (j(dVar)) {
        }
    }

    public final i h() {
        i iVar = (i) f14174b.getAndSet(this, null);
        return iVar == null ? i() : iVar;
    }

    public final long k(m mVar) {
        if (q0.a()) {
            if (!(e() == 0)) {
                throw new AssertionError();
            }
        }
        int i8 = mVar.producerIndex;
        AtomicReferenceArray<i> atomicReferenceArray = mVar.f14178a;
        for (int i9 = mVar.consumerIndex; i9 != i8; i9++) {
            int i10 = i9 & 127;
            if (mVar.blockingTasksInBuffer == 0) {
                break;
            }
            i iVar = atomicReferenceArray.get(i10);
            if (iVar != null) {
                if ((iVar.f14166h.o() == 1) && atomicReferenceArray.compareAndSet(i10, iVar, null)) {
                    f14177e.decrementAndGet(mVar);
                    b(this, iVar, false, 2, null);
                    return -1L;
                }
            }
        }
        return m(mVar, true);
    }

    public final long l(m mVar) {
        if (q0.a()) {
            if (!(e() == 0)) {
                throw new AssertionError();
            }
        }
        i iVarI = mVar.i();
        if (iVarI == null) {
            return m(mVar, false);
        }
        i iVarB = b(this, iVarI, false, 2, null);
        if (!q0.a()) {
            return -1L;
        }
        if (iVarB == null) {
            return -1L;
        }
        throw new AssertionError();
    }
}
