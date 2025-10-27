package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f628a;

    /* renamed from: b, reason: collision with root package name */
    private CopyOnWriteArrayList<a> f629b = new CopyOnWriteArrayList<>();

    public b(boolean z8) {
        this.f628a = z8;
    }

    void a(a aVar) {
        this.f629b.add(aVar);
    }

    public abstract void b();

    public final boolean c() {
        return this.f628a;
    }

    public final void d() {
        Iterator<a> it = this.f629b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    void e(a aVar) {
        this.f629b.remove(aVar);
    }

    public final void f(boolean z8) {
        this.f628a = z8;
    }
}
