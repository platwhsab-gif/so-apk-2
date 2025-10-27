package kotlinx.coroutines.scheduling;

import b7.r0;

/* loaded from: classes.dex */
public final class k extends i {

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f14167i;

    public k(Runnable runnable, long j8, j jVar) {
        super(j8, jVar);
        this.f14167i = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f14167i.run();
        } finally {
            this.f14166h.a();
        }
    }

    public String toString() {
        return "Task[" + r0.a(this.f14167i) + '@' + r0.b(this.f14167i) + ", " + this.f14165g + ", " + this.f14166h + ']';
    }
}
