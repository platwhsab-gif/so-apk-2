package b7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
final class n1 extends r1 {

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3008l = AtomicIntegerFieldUpdater.newUpdater(n1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* renamed from: k, reason: collision with root package name */
    private final u6.l<Throwable, k6.r> f3009k;

    /* JADX WARN: Multi-variable type inference failed */
    public n1(u6.l<? super Throwable, k6.r> lVar) {
        this.f3009k = lVar;
    }

    @Override // u6.l
    public /* bridge */ /* synthetic */ k6.r invoke(Throwable th) {
        y(th);
        return k6.r.f14034a;
    }

    @Override // b7.b0
    public void y(Throwable th) {
        if (f3008l.compareAndSet(this, 0, 1)) {
            this.f3009k.invoke(th);
        }
    }
}
