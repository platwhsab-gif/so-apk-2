package w;

/* loaded from: classes.dex */
public class f<T> implements e<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f18001a;

    /* renamed from: b, reason: collision with root package name */
    private int f18002b;

    public f(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f18001a = new Object[i8];
    }

    private boolean c(T t8) {
        for (int i8 = 0; i8 < this.f18002b; i8++) {
            if (this.f18001a[i8] == t8) {
                return true;
            }
        }
        return false;
    }

    @Override // w.e
    public boolean a(T t8) {
        if (c(t8)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i8 = this.f18002b;
        Object[] objArr = this.f18001a;
        if (i8 >= objArr.length) {
            return false;
        }
        objArr[i8] = t8;
        this.f18002b = i8 + 1;
        return true;
    }

    @Override // w.e
    public T b() {
        int i8 = this.f18002b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        Object[] objArr = this.f18001a;
        T t8 = (T) objArr[i9];
        objArr[i9] = null;
        this.f18002b = i8 - 1;
        return t8;
    }
}
