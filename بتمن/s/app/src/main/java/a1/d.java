package a1;

import a1.b0;
import java.util.Arrays;
import p2.m0;

/* loaded from: classes.dex */
public final class d implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f104a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f105b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f106c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f107d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f108e;

    /* renamed from: f, reason: collision with root package name */
    private final long f109f;

    public d(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f105b = iArr;
        this.f106c = jArr;
        this.f107d = jArr2;
        this.f108e = jArr3;
        int length = iArr.length;
        this.f104a = length;
        if (length > 0) {
            this.f109f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f109f = 0L;
        }
    }

    public int a(long j8) {
        return m0.i(this.f108e, j8, true, true);
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        int iA = a(j8);
        c0 c0Var = new c0(this.f108e[iA], this.f106c[iA]);
        if (c0Var.f102a >= j8 || iA == this.f104a - 1) {
            return new b0.a(c0Var);
        }
        int i8 = iA + 1;
        return new b0.a(c0Var, new c0(this.f108e[i8], this.f106c[i8]));
    }

    @Override // a1.b0
    public long j() {
        return this.f109f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f104a + ", sizes=" + Arrays.toString(this.f105b) + ", offsets=" + Arrays.toString(this.f106c) + ", timeUs=" + Arrays.toString(this.f108e) + ", durationsUs=" + Arrays.toString(this.f107d) + ")";
    }
}
