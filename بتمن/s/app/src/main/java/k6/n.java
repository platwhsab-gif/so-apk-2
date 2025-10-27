package k6;

import java.io.Serializable;

/* loaded from: classes.dex */
final class n<T> implements f<T>, Serializable {

    /* renamed from: g, reason: collision with root package name */
    private u6.a<? extends T> f14030g;

    /* renamed from: h, reason: collision with root package name */
    private volatile Object f14031h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f14032i;

    public n(u6.a<? extends T> initializer, Object obj) {
        kotlin.jvm.internal.i.e(initializer, "initializer");
        this.f14030g = initializer;
        this.f14031h = p.f14033a;
        this.f14032i = obj == null ? this : obj;
    }

    public /* synthetic */ n(u6.a aVar, Object obj, int i8, kotlin.jvm.internal.e eVar) {
        this(aVar, (i8 & 2) != 0 ? null : obj);
    }

    public boolean a() {
        return this.f14031h != p.f14033a;
    }

    @Override // k6.f
    public T getValue() {
        T tInvoke;
        T t8 = (T) this.f14031h;
        p pVar = p.f14033a;
        if (t8 != pVar) {
            return t8;
        }
        synchronized (this.f14032i) {
            tInvoke = (T) this.f14031h;
            if (tInvoke == pVar) {
                u6.a<? extends T> aVar = this.f14030g;
                kotlin.jvm.internal.i.c(aVar);
                tInvoke = aVar.invoke();
                this.f14031h = tInvoke;
                this.f14030g = null;
            }
        }
        return tInvoke;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
