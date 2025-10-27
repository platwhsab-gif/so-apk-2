package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class kd {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f6822a = false;

    /* renamed from: b, reason: collision with root package name */
    private static MessageDigest f6823b;

    /* renamed from: c, reason: collision with root package name */
    private static final Object f6824c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static final Object f6825d = new Object();

    /* renamed from: e, reason: collision with root package name */
    static CountDownLatch f6826e = new CountDownLatch(1);

    static String a(zzba zzbaVar, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        byte[] bArrD;
        byte[] bArrG = zzbfi.g(zzbaVar);
        if (((Boolean) zzkb.g().c(zznk.f9589y2)).booleanValue()) {
            Vector<byte[]> vectorC = c(bArrG, 255);
            if (vectorC == null || vectorC.size() == 0) {
                bArrD = d(zzbfi.g(f(4096L)), str, true);
            } else {
                zzbg zzbgVar = new zzbg();
                zzbgVar.f8707c = new byte[vectorC.size()][];
                Iterator<byte[]> it = vectorC.iterator();
                int i8 = 0;
                while (it.hasNext()) {
                    zzbgVar.f8707c[i8] = d(it.next(), str, false);
                    i8++;
                }
                zzbgVar.f8708d = e(bArrG);
                bArrD = zzbfi.g(zzbgVar);
            }
        } else {
            if (oe.f6965a == null) {
                throw new GeneralSecurityException();
            }
            byte[] bArrA = oe.f6965a.a(bArrG, str != null ? str.getBytes() : new byte[0]);
            zzbg zzbgVar2 = new zzbg();
            zzbgVar2.f8707c = new byte[][]{bArrA};
            zzbgVar2.f8710f = 2;
            bArrD = zzbfi.g(zzbgVar2);
        }
        return zzbi.a(bArrD, true);
    }

    private static Vector<byte[]> c(byte[] bArr, int i8) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        int length = ((bArr.length + 255) - 1) / 255;
        Vector<byte[]> vector = new Vector<>();
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 255;
            try {
                vector.add(Arrays.copyOfRange(bArr, i10, bArr.length - i10 > 255 ? i10 + 255 : bArr.length));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    private static byte[] d(byte[] bArr, String str, boolean z8) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        ByteBuffer byteBufferPut;
        int i8 = z8 ? 239 : 255;
        if (bArr.length > i8) {
            bArr = zzbfi.g(f(4096L));
        }
        if (bArr.length < i8) {
            byte[] bArr2 = new byte[i8 - bArr.length];
            new SecureRandom().nextBytes(bArr2);
            byteBufferPut = ByteBuffer.allocate(i8 + 1).put((byte) bArr.length).put(bArr).put(bArr2);
        } else {
            byteBufferPut = ByteBuffer.allocate(i8 + 1).put((byte) bArr.length).put(bArr);
        }
        byte[] bArrArray = byteBufferPut.array();
        if (z8) {
            bArrArray = ByteBuffer.allocate(256).put(e(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        for (od odVar : new zzbn().N2) {
            odVar.a(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzazx(str.getBytes("UTF-8")).a(bArr3);
        }
        return bArr3;
    }

    public static byte[] e(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        synchronized (f6824c) {
            MessageDigest messageDigestH = h();
            if (messageDigestH == null) {
                throw new NoSuchAlgorithmException("Cannot compute hash");
            }
            messageDigestH.reset();
            messageDigestH.update(bArr);
            bArrDigest = f6823b.digest();
        }
        return bArrDigest;
    }

    private static zzba f(long j8) {
        zzba zzbaVar = new zzba();
        zzbaVar.f8515v = 4096L;
        return zzbaVar;
    }

    static void g() {
        synchronized (f6825d) {
            if (!f6822a) {
                f6822a = true;
                new Thread(new md()).start();
            }
        }
    }

    private static MessageDigest h() {
        boolean zAwait;
        MessageDigest messageDigest;
        g();
        try {
            zAwait = f6826e.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            zAwait = false;
        }
        if (zAwait && (messageDigest = f6823b) != null) {
            return messageDigest;
        }
        return null;
    }
}
