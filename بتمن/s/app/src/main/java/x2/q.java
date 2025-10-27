package x2;

/* loaded from: classes.dex */
final class q<T> implements b3.a<T> {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f18722c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Object f18723a = f18722c;

    /* renamed from: b, reason: collision with root package name */
    private volatile b3.a<T> f18724b;

    q(c<T> cVar, b bVar) {
        this.f18724b = r.a(cVar, bVar);
    }

    @Override // b3.a
    public final T get() {
        T t8 = (T) this.f18723a;
        Object obj = f18722c;
        if (t8 == obj) {
            synchronized (this) {
                t8 = (T) this.f18723a;
                if (t8 == obj) {
                    t8 = this.f18724b.get();
                    this.f18723a = t8;
                    this.f18724b = null;
                }
            }
        }
        return t8;
    }
}
