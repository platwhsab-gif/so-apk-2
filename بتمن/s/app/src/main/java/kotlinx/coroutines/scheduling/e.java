package kotlinx.coroutines.scheduling;

import b7.g1;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
final class e extends g1 implements j, Executor {

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14156n = AtomicIntegerFieldUpdater.newUpdater(e.class, "inFlightTasks");

    /* renamed from: i, reason: collision with root package name */
    private final c f14157i;

    /* renamed from: j, reason: collision with root package name */
    private final int f14158j;

    /* renamed from: k, reason: collision with root package name */
    private final String f14159k;

    /* renamed from: l, reason: collision with root package name */
    private final int f14160l;

    /* renamed from: m, reason: collision with root package name */
    private final ConcurrentLinkedQueue<Runnable> f14161m = new ConcurrentLinkedQueue<>();
    private volatile /* synthetic */ int inFlightTasks = 0;

    public e(c cVar, int i8, String str, int i9) {
        this.f14157i = cVar;
        this.f14158j = i8;
        this.f14159k = str;
        this.f14160l = i9;
    }

    private final void U(Runnable runnable, boolean z8) {
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f14156n;
            if (atomicIntegerFieldUpdater.incrementAndGet(this) <= this.f14158j) {
                this.f14157i.V(runnable, this, z8);
                return;
            }
            this.f14161m.add(runnable);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) >= this.f14158j) {
                return;
            } else {
                runnable = this.f14161m.poll();
            }
        } while (runnable != null);
    }

    @Override // b7.g0
    public void M(n6.g gVar, Runnable runnable) {
        U(runnable, false);
    }

    @Override // kotlinx.coroutines.scheduling.j
    public void a() {
        Runnable runnablePoll = this.f14161m.poll();
        if (runnablePoll != null) {
            this.f14157i.V(runnablePoll, this, true);
            return;
        }
        f14156n.decrementAndGet(this);
        Runnable runnablePoll2 = this.f14161m.poll();
        if (runnablePoll2 == null) {
            return;
        }
        U(runnablePoll2, true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        U(runnable, false);
    }

    @Override // kotlinx.coroutines.scheduling.j
    public int o() {
        return this.f14160l;
    }

    @Override // b7.g0
    public String toString() {
        String str = this.f14159k;
        if (str != null) {
            return str;
        }
        return super.toString() + "[dispatcher = " + this.f14157i + ']';
    }
}
