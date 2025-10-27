package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zzbbq {

    /* renamed from: a, reason: collision with root package name */
    static final Charset f8579a = Charset.forName("UTF-8");

    /* renamed from: b, reason: collision with root package name */
    private static final Charset f8580b = Charset.forName("ISO-8859-1");

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f8581c;

    /* renamed from: d, reason: collision with root package name */
    private static final ByteBuffer f8582d;

    /* renamed from: e, reason: collision with root package name */
    private static final zzbaq f8583e;

    static {
        byte[] bArr = new byte[0];
        f8581c = bArr;
        f8582d = ByteBuffer.wrap(bArr);
        f8583e = zzbaq.d(bArr, 0, bArr.length, false);
    }

    static <T> T a(T t8) {
        t8.getClass();
        return t8;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iC = c(length, bArr, 0, length);
        if (iC == 0) {
            return 1;
        }
        return iC;
    }

    static int c(int i8, byte[] bArr, int i9, int i10) {
        for (int i11 = i9; i11 < i9 + i10; i11++) {
            i8 = (i8 * 31) + bArr[i11];
        }
        return i8;
    }

    static Object d(Object obj, Object obj2) {
        return ((zzbcu) obj).f().L((zzbcu) obj2).o();
    }

    static <T> T e(T t8, String str) {
        if (t8 != null) {
            return t8;
        }
        throw new NullPointerException(str);
    }

    public static int f(boolean z8) {
        return z8 ? 1231 : 1237;
    }

    static boolean g(zzbcu zzbcuVar) {
        return false;
    }

    public static boolean h(byte[] bArr) {
        return xc.k(bArr);
    }

    public static String i(byte[] bArr) {
        return new String(bArr, f8579a);
    }

    public static int j(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }
}
