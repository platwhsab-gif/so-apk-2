package kotlinx.coroutines.internal;

/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private Object[] f14058a = new Object[16];

    /* renamed from: b, reason: collision with root package name */
    private int f14059b;

    /* renamed from: c, reason: collision with root package name */
    private int f14060c;

    private final void b() {
        Object[] objArr = this.f14058a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        l6.d.c(objArr, objArr2, 0, this.f14059b, 0, 10, null);
        Object[] objArr3 = this.f14058a;
        int length2 = objArr3.length;
        int i8 = this.f14059b;
        l6.d.c(objArr3, objArr2, length2 - i8, 0, i8, 4, null);
        this.f14058a = objArr2;
        this.f14059b = 0;
        this.f14060c = length;
    }

    public final void a(T t8) {
        Object[] objArr = this.f14058a;
        int i8 = this.f14060c;
        objArr[i8] = t8;
        int length = (objArr.length - 1) & (i8 + 1);
        this.f14060c = length;
        if (length == this.f14059b) {
            b();
        }
    }

    public final boolean c() {
        return this.f14059b == this.f14060c;
    }

    public final T d() {
        int i8 = this.f14059b;
        if (i8 == this.f14060c) {
            return null;
        }
        Object[] objArr = this.f14058a;
        T t8 = (T) objArr[i8];
        objArr[i8] = null;
        this.f14059b = (i8 + 1) & (objArr.length - 1);
        if (t8 != null) {
            return t8;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
