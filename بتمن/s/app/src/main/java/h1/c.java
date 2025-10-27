package h1;

import a1.b0;
import a1.c0;
import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import p2.m0;

/* loaded from: classes.dex */
final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    private final long[] f11918a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f11919b;

    /* renamed from: c, reason: collision with root package name */
    private final long f11920c;

    private c(long[] jArr, long[] jArr2, long j8) {
        this.f11918a = jArr;
        this.f11919b = jArr2;
        this.f11920c = j8 == -9223372036854775807L ? m0.B0(jArr2[jArr2.length - 1]) : j8;
    }

    public static c a(long j8, MlltFrame mlltFrame, long j9) {
        int length = mlltFrame.f4610k.length;
        int i8 = length + 1;
        long[] jArr = new long[i8];
        long[] jArr2 = new long[i8];
        jArr[0] = j8;
        long j10 = 0;
        jArr2[0] = 0;
        for (int i9 = 1; i9 <= length; i9++) {
            int i10 = i9 - 1;
            j8 += mlltFrame.f4608i + mlltFrame.f4610k[i10];
            j10 += mlltFrame.f4609j + mlltFrame.f4611l[i10];
            jArr[i9] = j8;
            jArr2[i9] = j10;
        }
        return new c(jArr, jArr2, j9);
    }

    private static Pair<Long, Long> c(long j8, long[] jArr, long[] jArr2) {
        double d8;
        Long lValueOf;
        Long lValueOf2;
        int i8 = m0.i(jArr, j8, true, true);
        long j9 = jArr[i8];
        long j10 = jArr2[i8];
        int i9 = i8 + 1;
        if (i9 == jArr.length) {
            lValueOf = Long.valueOf(j9);
            lValueOf2 = Long.valueOf(j10);
        } else {
            long j11 = jArr[i9];
            long j12 = jArr2[i9];
            if (j11 == j9) {
                d8 = 0.0d;
            } else {
                double d9 = j8;
                double d10 = j9;
                Double.isNaN(d9);
                Double.isNaN(d10);
                double d11 = j11 - j9;
                Double.isNaN(d11);
                d8 = (d9 - d10) / d11;
            }
            double d12 = j12 - j10;
            Double.isNaN(d12);
            lValueOf = Long.valueOf(j8);
            lValueOf2 = Long.valueOf(((long) (d8 * d12)) + j10);
        }
        return Pair.create(lValueOf, lValueOf2);
    }

    @Override // h1.g
    public long b(long j8) {
        return m0.B0(((Long) c(j8, this.f11918a, this.f11919b).second).longValue());
    }

    @Override // h1.g
    public long e() {
        return -1L;
    }

    @Override // a1.b0
    public boolean g() {
        return true;
    }

    @Override // a1.b0
    public b0.a i(long j8) {
        Pair<Long, Long> pairC = c(m0.Y0(m0.r(j8, 0L, this.f11920c)), this.f11919b, this.f11918a);
        return new b0.a(new c0(m0.B0(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue()));
    }

    @Override // a1.b0
    public long j() {
        return this.f11920c;
    }
}
