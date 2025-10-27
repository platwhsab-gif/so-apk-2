package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

@zzadh
/* loaded from: classes.dex */
public final class zzgv extends zzgq {

    /* renamed from: c, reason: collision with root package name */
    private MessageDigest f9099c;

    @Override // com.google.android.gms.internal.ads.zzgq
    public final byte[] b(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(" ");
        int length = 4;
        if (strArrSplit.length == 1) {
            int iB = zzgu.b(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iB);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (strArrSplit.length < 5) {
                bArr = new byte[strArrSplit.length << 1];
                for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                    int iB2 = zzgu.b(strArrSplit[i8]);
                    int i9 = (iB2 >> 16) ^ (65535 & iB2);
                    byte[] bArr2 = {(byte) i9, (byte) (i9 >> 8)};
                    int i10 = i8 << 1;
                    bArr[i10] = bArr2[0];
                    bArr[i10 + 1] = bArr2[1];
                }
            } else {
                bArr = new byte[strArrSplit.length];
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    int iB3 = zzgu.b(strArrSplit[i11]);
                    bArr[i11] = (byte) ((iB3 >> 24) ^ (((iB3 & 255) ^ ((iB3 >> 8) & 255)) ^ ((iB3 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.f9099c = a();
        synchronized (this.f9094a) {
            MessageDigest messageDigest = this.f9099c;
            if (messageDigest == null) {
                return new byte[0];
            }
            messageDigest.reset();
            this.f9099c.update(bArrArray);
            byte[] bArrDigest = this.f9099c.digest();
            if (bArrDigest.length <= 4) {
                length = bArrDigest.length;
            }
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArrDigest, 0, bArr3, 0, length);
            return bArr3;
        }
    }
}
