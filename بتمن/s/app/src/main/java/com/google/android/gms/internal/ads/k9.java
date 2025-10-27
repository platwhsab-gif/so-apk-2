package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* loaded from: classes.dex */
abstract class k9 implements zzazi {

    /* renamed from: c, reason: collision with root package name */
    static final int[] f6813c = d(ByteBuffer.wrap(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107}));

    /* renamed from: a, reason: collision with root package name */
    final zzazh f6814a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6815b;

    k9(byte[] bArr, int i8) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f6814a = zzazh.b(bArr);
        this.f6815b = i8;
    }

    static int b(int i8, int i9) {
        return (i8 >>> (-i9)) | (i8 << i9);
    }

    static int[] d(ByteBuffer byteBuffer) {
        IntBuffer intBufferAsIntBuffer = byteBuffer.order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }

    @Override // com.google.android.gms.internal.ads.zzazi
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        e();
        if (length > 2147483635) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(e() + bArr.length);
        c(byteBufferAllocate, bArr);
        return byteBufferAllocate.array();
    }

    final void c(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() - e() < bArr.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] bArrC = zzazl.c(e());
        byteBuffer.put(bArrC);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int iRemaining = byteBufferWrap.remaining();
        int i8 = (iRemaining / 64) + 1;
        for (int i9 = 0; i9 < i8; i9++) {
            ByteBuffer byteBufferF = f(bArrC, this.f6815b + i9);
            if (i9 == i8 - 1) {
                zzayk.a(byteBuffer, byteBufferWrap, byteBufferF, iRemaining % 64);
            } else {
                zzayk.a(byteBuffer, byteBufferWrap, byteBufferF, 64);
            }
        }
    }

    abstract int e();

    abstract ByteBuffer f(byte[] bArr, int i8);
}
