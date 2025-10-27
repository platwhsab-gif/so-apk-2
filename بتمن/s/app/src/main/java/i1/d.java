package i1;

import p2.m0;

/* loaded from: classes.dex */
final class d {

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final long[] f12090a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f12091b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12092c;

        /* renamed from: d, reason: collision with root package name */
        public final long[] f12093d;

        /* renamed from: e, reason: collision with root package name */
        public final int[] f12094e;

        /* renamed from: f, reason: collision with root package name */
        public final long f12095f;

        private b(long[] jArr, int[] iArr, int i8, long[] jArr2, int[] iArr2, long j8) {
            this.f12090a = jArr;
            this.f12091b = iArr;
            this.f12092c = i8;
            this.f12093d = jArr2;
            this.f12094e = iArr2;
            this.f12095f = j8;
        }
    }

    public static b a(int i8, long[] jArr, int[] iArr, long j8) {
        int i9 = 8192 / i8;
        int iL = 0;
        for (int i10 : iArr) {
            iL += m0.l(i10, i9);
        }
        long[] jArr2 = new long[iL];
        int[] iArr2 = new int[iL];
        long[] jArr3 = new long[iL];
        int[] iArr3 = new int[iL];
        int i11 = 0;
        int i12 = 0;
        int iMax = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            int i14 = iArr[i13];
            long j9 = jArr[i13];
            while (i14 > 0) {
                int iMin = Math.min(i9, i14);
                jArr2[i12] = j9;
                iArr2[i12] = i8 * iMin;
                iMax = Math.max(iMax, iArr2[i12]);
                jArr3[i12] = i11 * j8;
                iArr3[i12] = 1;
                j9 += iArr2[i12];
                i11 += iMin;
                i14 -= iMin;
                i12++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j8 * i11);
    }
}
