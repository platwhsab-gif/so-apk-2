package l7;

/* loaded from: classes.dex */
public abstract class b implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    protected final String f14404g;

    public b(String str, Object... objArr) {
        this.f14404g = c.q(str, objArr);
    }

    protected abstract void k();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f14404g);
        try {
            k();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
