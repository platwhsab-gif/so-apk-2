package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class z9 extends da {

    /* renamed from: k, reason: collision with root package name */
    private final int f7400k;

    /* renamed from: l, reason: collision with root package name */
    private final int f7401l;

    z9(byte[] bArr, int i8, int i9) {
        super(bArr);
        zzbah.o(i8, i8 + i9, bArr.length);
        this.f7400k = i8;
        this.f7401l = i9;
    }

    @Override // com.google.android.gms.internal.ads.da, com.google.android.gms.internal.ads.zzbah
    protected final void d(byte[] bArr, int i8, int i9, int i10) {
        System.arraycopy(this.f6556j, v(), bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.ads.da, com.google.android.gms.internal.ads.zzbah
    public final byte k(int i8) {
        int size = size();
        if (((size - (i8 + 1)) | i8) >= 0) {
            return this.f6556j[this.f7400k + i8];
        }
        if (i8 < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i8);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i8);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.ads.da, com.google.android.gms.internal.ads.zzbah
    public final int size() {
        return this.f7401l;
    }

    @Override // com.google.android.gms.internal.ads.da
    protected final int v() {
        return this.f7400k;
    }
}
