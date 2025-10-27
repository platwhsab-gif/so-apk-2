package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* loaded from: classes.dex */
abstract class l9 implements zzatz {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f6861a;

    /* renamed from: b, reason: collision with root package name */
    private final k9 f6862b;

    /* renamed from: c, reason: collision with root package name */
    private final k9 f6863c;

    l9(byte[] bArr) throws InvalidKeyException {
        this.f6861a = (byte[]) bArr.clone();
        this.f6862b = b(bArr, 1);
        this.f6863c = b(bArr, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        this.f6862b.e();
        if (length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + this.f6862b.e() + 16);
        if (byteBufferAllocate.remaining() < bArr.length + this.f6862b.e() + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBufferAllocate.position();
        this.f6862b.c(byteBufferAllocate, bArr);
        byteBufferAllocate.position(iPosition);
        byte[] bArr3 = new byte[this.f6862b.e()];
        byteBufferAllocate.get(bArr3);
        byteBufferAllocate.limit(byteBufferAllocate.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArr4 = new byte[32];
        this.f6863c.f(bArr3, 0).get(bArr4);
        int length2 = bArr2.length % 16 == 0 ? bArr2.length : (bArr2.length + 16) - (bArr2.length % 16);
        int iRemaining = byteBufferAllocate.remaining();
        int i8 = iRemaining % 16;
        int i9 = (i8 == 0 ? iRemaining : (iRemaining + 16) - i8) + length2;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i9 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr2);
        byteBufferOrder.position(length2);
        byteBufferOrder.put(byteBufferAllocate);
        byteBufferOrder.position(i9);
        byteBufferOrder.putLong(bArr2.length);
        byteBufferOrder.putLong(iRemaining);
        byte[] bArrD = i9.d(bArr4, byteBufferOrder.array());
        byteBufferAllocate.limit(byteBufferAllocate.limit() + 16);
        byteBufferAllocate.put(bArrD);
        return byteBufferAllocate.array();
    }

    abstract k9 b(byte[] bArr, int i8) throws InvalidKeyException;
}
