package p2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class h0<V> {

    /* renamed from: a, reason: collision with root package name */
    private long[] f15830a;

    /* renamed from: b, reason: collision with root package name */
    private V[] f15831b;

    /* renamed from: c, reason: collision with root package name */
    private int f15832c;

    /* renamed from: d, reason: collision with root package name */
    private int f15833d;

    public h0() {
        this(10);
    }

    public h0(int i8) {
        this.f15830a = new long[i8];
        this.f15831b = (V[]) f(i8);
    }

    private void b(long j8, V v8) {
        int i8 = this.f15832c;
        int i9 = this.f15833d;
        V[] vArr = this.f15831b;
        int length = (i8 + i9) % vArr.length;
        this.f15830a[length] = j8;
        vArr[length] = v8;
        this.f15833d = i9 + 1;
    }

    private void d(long j8) {
        if (this.f15833d > 0) {
            if (j8 <= this.f15830a[((this.f15832c + r0) - 1) % this.f15831b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f15831b.length;
        if (this.f15833d < length) {
            return;
        }
        int i8 = length * 2;
        long[] jArr = new long[i8];
        V[] vArr = (V[]) f(i8);
        int i9 = this.f15832c;
        int i10 = length - i9;
        System.arraycopy(this.f15830a, i9, jArr, 0, i10);
        System.arraycopy(this.f15831b, this.f15832c, vArr, 0, i10);
        int i11 = this.f15832c;
        if (i11 > 0) {
            System.arraycopy(this.f15830a, 0, jArr, i10, i11);
            System.arraycopy(this.f15831b, 0, vArr, i10, this.f15832c);
        }
        this.f15830a = jArr;
        this.f15831b = vArr;
        this.f15832c = 0;
    }

    private static <V> V[] f(int i8) {
        return (V[]) new Object[i8];
    }

    private V g(long j8, boolean z8) {
        V vJ = null;
        long j9 = Long.MAX_VALUE;
        while (this.f15833d > 0) {
            long j10 = j8 - this.f15830a[this.f15832c];
            if (j10 < 0 && (z8 || (-j10) >= j9)) {
                break;
            }
            vJ = j();
            j9 = j10;
        }
        return vJ;
    }

    private V j() {
        a.f(this.f15833d > 0);
        V[] vArr = this.f15831b;
        int i8 = this.f15832c;
        V v8 = vArr[i8];
        vArr[i8] = null;
        this.f15832c = (i8 + 1) % vArr.length;
        this.f15833d--;
        return v8;
    }

    public synchronized void a(long j8, V v8) {
        d(j8);
        e();
        b(j8, v8);
    }

    public synchronized void c() {
        this.f15832c = 0;
        this.f15833d = 0;
        Arrays.fill(this.f15831b, (Object) null);
    }

    public synchronized V h() {
        return this.f15833d == 0 ? null : j();
    }

    public synchronized V i(long j8) {
        return g(j8, true);
    }

    public synchronized int k() {
        return this.f15833d;
    }
}
