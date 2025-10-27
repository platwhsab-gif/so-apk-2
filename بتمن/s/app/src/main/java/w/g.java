package w;

/* loaded from: classes.dex */
public class g<T> extends f<T> {

    /* renamed from: c, reason: collision with root package name */
    private final Object f18003c;

    public g(int i8) {
        super(i8);
        this.f18003c = new Object();
    }

    @Override // w.f, w.e
    public boolean a(T t8) {
        boolean zA;
        synchronized (this.f18003c) {
            zA = super.a(t8);
        }
        return zA;
    }

    @Override // w.f, w.e
    public T b() {
        T t8;
        synchronized (this.f18003c) {
            t8 = (T) super.b();
        }
        return t8;
    }
}
