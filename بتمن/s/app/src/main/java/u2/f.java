package u2;

import s2.j;

/* loaded from: classes.dex */
public final class f {
    public static int a(long j8, long j9) {
        if (j8 < j9) {
            return -1;
        }
        return j8 > j9 ? 1 : 0;
    }

    public static int b(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }

    public static long c(long... jArr) {
        j.d(jArr.length > 0);
        long j8 = jArr[0];
        for (int i8 = 1; i8 < jArr.length; i8++) {
            if (jArr[i8] > j8) {
                j8 = jArr[i8];
            }
        }
        return j8;
    }
}
