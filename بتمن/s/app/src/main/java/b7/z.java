package b7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public class z {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3060b = AtomicIntegerFieldUpdater.newUpdater(z.class, "_handled");
    private volatile /* synthetic */ int _handled;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f3061a;

    public z(Throwable th, boolean z8) {
        this.f3061a = th;
        this._handled = z8 ? 1 : 0;
    }

    public /* synthetic */ z(Throwable th, boolean z8, int i8, kotlin.jvm.internal.e eVar) {
        this(th, (i8 & 2) != 0 ? false : z8);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return f3060b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return r0.a(this) + '[' + this.f3061a + ']';
    }
}
