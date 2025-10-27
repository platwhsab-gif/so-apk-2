package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.MessageDigest;

@zzadh
/* loaded from: classes.dex */
public final class zzgz extends zzgq {

    /* renamed from: c, reason: collision with root package name */
    private MessageDigest f9103c;

    /* renamed from: d, reason: collision with root package name */
    private final int f9104d;

    /* renamed from: e, reason: collision with root package name */
    private final int f9105e;

    public zzgz(int i8) {
        int i9 = i8 / 8;
        this.f9104d = i8 % 8 > 0 ? i9 + 1 : i9;
        this.f9105e = i8;
    }

    @Override // com.google.android.gms.internal.ads.zzgq
    public final byte[] b(String str) {
        synchronized (this.f9094a) {
            MessageDigest messageDigestA = a();
            this.f9103c = messageDigestA;
            if (messageDigestA == null) {
                return new byte[0];
            }
            messageDigestA.reset();
            this.f9103c.update(str.getBytes(Charset.forName("UTF-8")));
            byte[] bArrDigest = this.f9103c.digest();
            int length = bArrDigest.length;
            int length2 = this.f9104d;
            if (length <= length2) {
                length2 = bArrDigest.length;
            }
            byte[] bArr = new byte[length2];
            System.arraycopy(bArrDigest, 0, bArr, 0, length2);
            if (this.f9105e % 8 > 0) {
                long j8 = 0;
                for (int i8 = 0; i8 < length2; i8++) {
                    if (i8 > 0) {
                        j8 <<= 8;
                    }
                    j8 += bArr[i8] & 255;
                }
                long j9 = j8 >>> (8 - (this.f9105e % 8));
                for (int i9 = this.f9104d - 1; i9 >= 0; i9--) {
                    bArr[i9] = (byte) (255 & j9);
                    j9 >>>= 8;
                }
            }
            return bArr;
        }
    }
}
