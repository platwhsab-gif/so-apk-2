package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzazx {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f8474a = new byte[256];

    /* renamed from: b, reason: collision with root package name */
    private int f8475b;

    /* renamed from: c, reason: collision with root package name */
    private int f8476c;

    public zzazx(byte[] bArr) {
        for (int i8 = 0; i8 < 256; i8++) {
            this.f8474a[i8] = (byte) i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < 256; i10++) {
            byte[] bArr2 = this.f8474a;
            i9 = (i9 + bArr2[i10] + bArr[i10 % bArr.length]) & 255;
            byte b8 = bArr2[i10];
            bArr2[i10] = bArr2[i9];
            bArr2[i9] = b8;
        }
        this.f8475b = 0;
        this.f8476c = 0;
    }

    public final void a(byte[] bArr) {
        int i8 = this.f8475b;
        int i9 = this.f8476c;
        for (int i10 = 0; i10 < bArr.length; i10++) {
            i8 = (i8 + 1) & 255;
            byte[] bArr2 = this.f8474a;
            i9 = (i9 + bArr2[i8]) & 255;
            byte b8 = bArr2[i8];
            bArr2[i8] = bArr2[i9];
            bArr2[i9] = b8;
            bArr[i10] = (byte) (bArr2[(bArr2[i8] + bArr2[i9]) & 255] ^ bArr[i10]);
        }
        this.f8475b = i8;
        this.f8476c = i9;
    }
}
