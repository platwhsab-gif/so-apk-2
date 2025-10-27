package v7;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f17995a = Charset.forName("UTF-8");

    public static boolean a(byte[] bArr, int i8, byte[] bArr2, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i8] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    public static void b(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j8), Long.valueOf(j9), Long.valueOf(j10)));
        }
    }

    public static int c(int i8) {
        return ((i8 & 255) << 24) | (((-16777216) & i8) >>> 24) | ((16711680 & i8) >>> 8) | ((65280 & i8) << 8);
    }

    public static short d(short s8) {
        int i8 = s8 & 65535;
        return (short) (((i8 & 255) << 8) | ((65280 & i8) >>> 8));
    }

    public static void e(Throwable th) throws Throwable {
        f(th);
    }

    private static <T extends Throwable> void f(Throwable th) throws Throwable {
        throw th;
    }
}
