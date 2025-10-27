package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
final class kj {

    /* renamed from: a, reason: collision with root package name */
    private static final zzua f6837a = zzua.a();

    /* renamed from: b, reason: collision with root package name */
    private static final float f6838b = ((Float) zzkb.g().c(zznk.K1)).floatValue();

    /* renamed from: c, reason: collision with root package name */
    private static final long f6839c = ((Long) zzkb.g().c(zznk.I1)).longValue();

    /* renamed from: d, reason: collision with root package name */
    private static final float f6840d = ((Float) zzkb.g().c(zznk.L1)).floatValue();

    /* renamed from: e, reason: collision with root package name */
    private static final long f6841e = ((Long) zzkb.g().c(zznk.J1)).longValue();

    @VisibleForTesting
    private static int a(long j8, int i8) {
        return (int) ((j8 >>> ((i8 % 16) * 4)) & 15);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean b() {
        /*
            com.google.android.gms.internal.ads.zzua r0 = com.google.android.gms.internal.ads.kj.f6837a
            int r1 = r0.h()
            int r2 = r0.i()
            int r3 = r0.g()
            int r0 = r0.f()
            int r3 = r3 + r0
            r0 = 1
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = 0
            r7 = 0
            r8 = 16
            if (r1 >= r8) goto L29
            long r9 = com.google.android.gms.internal.ads.kj.f6841e
            int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r11 == 0) goto L29
            int r9 = a(r9, r1)
            goto L38
        L29:
            float r9 = com.google.android.gms.internal.ads.kj.f6840d
            int r10 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r10 == 0) goto L35
            float r10 = (float) r1
            float r9 = r9 * r10
            int r9 = (int) r9
            int r9 = r9 + r0
            goto L38
        L35:
            r9 = 2147483647(0x7fffffff, float:NaN)
        L38:
            if (r2 > r9) goto L54
            if (r1 >= r8) goto L47
            long r8 = com.google.android.gms.internal.ads.kj.f6839c
            int r2 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r2 == 0) goto L47
            int r4 = a(r8, r1)
            goto L51
        L47:
            float r2 = com.google.android.gms.internal.ads.kj.f6838b
            int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r5 == 0) goto L51
            float r1 = (float) r1
            float r2 = r2 * r1
            int r4 = (int) r2
        L51:
            if (r3 > r4) goto L54
            return r0
        L54:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.kj.b():boolean");
    }
}
