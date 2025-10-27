package a1;

import a1.b0;
import p2.m0;

/* loaded from: classes.dex */
public final class z implements b0 {

    /* renamed from: a, reason: collision with root package name */
    private final long[] f208a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f209b;

    /* renamed from: c, reason: collision with root package name */
    private final long f210c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f211d;

    public z(long[] jArr, long[] jArr2, long j8) {
        p2.a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z8 = length > 0;
        this.f211d = z8;
        if (!z8 || jArr2[0] <= 0) {
            this.f208a = jArr;
            this.f209b = jArr2;
        } else {
            int i8 = length + 1;
            long[] jArr3 = new long[i8];
            this.f208a = jArr3;
            long[] jArr4 = new long[i8];
            this.f209b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f210c = j8;
    }

    @Override // a1.b0
    public boolean g() {
        return this.f211d;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        if (!this.f211d) {
            return new b0.a(c0.f101c);
        }
        int i8 = m0.i(this.f209b, j8, true, true);
        c0 c0Var = new c0(this.f209b[i8], this.f208a[i8]);
        if (c0Var.f102a == j8 || i8 == this.f209b.length - 1) {
            return new b0.a(c0Var);
        }
        int i9 = i8 + 1;
        return new b0.a(c0Var, new c0(this.f209b[i9], this.f208a[i9]));
    }

    @Override // a1.b0
    public long j() {
        return this.f210c;
    }
}
