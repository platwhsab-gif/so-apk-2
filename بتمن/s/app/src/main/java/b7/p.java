package b7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class p extends z {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3012c = AtomicIntegerFieldUpdater.newUpdater(p.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public p(n6.d<?> dVar, Throwable th, boolean z8) {
        if (th == null) {
            th = new CancellationException("Continuation " + dVar + " was cancelled normally");
        }
        super(th, z8);
        this._resumed = 0;
    }

    public final boolean c() {
        return f3012c.compareAndSet(this, 0, 1);
    }
}
