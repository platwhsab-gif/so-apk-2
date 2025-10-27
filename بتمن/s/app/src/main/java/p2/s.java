package p2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private int f15891a;

    /* renamed from: b, reason: collision with root package name */
    private long[] f15892b;

    public s() {
        this(32);
    }

    public s(int i8) {
        this.f15892b = new long[i8];
    }

    public void a(long j8) {
        int i8 = this.f15891a;
        long[] jArr = this.f15892b;
        if (i8 == jArr.length) {
            this.f15892b = Arrays.copyOf(jArr, i8 * 2);
        }
        long[] jArr2 = this.f15892b;
        int i9 = this.f15891a;
        this.f15891a = i9 + 1;
        jArr2[i9] = j8;
    }

    public long b(int i8) {
        if (i8 >= 0 && i8 < this.f15891a) {
            return this.f15892b[i8];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i8 + ", size is " + this.f15891a);
    }

    public int c() {
        return this.f15891a;
    }

    public long[] d() {
        return Arrays.copyOf(this.f15892b, this.f15891a);
    }
}
