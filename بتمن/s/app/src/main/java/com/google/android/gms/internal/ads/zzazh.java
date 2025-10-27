package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzazh {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f8464a;

    private zzazh(byte[] bArr, int i8, int i9) {
        byte[] bArr2 = new byte[i9];
        this.f8464a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i9);
    }

    public static zzazh b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new zzazh(bArr, 0, bArr.length);
    }

    public final byte[] a() {
        byte[] bArr = this.f8464a;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
