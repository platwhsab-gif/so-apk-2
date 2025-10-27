package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
class da extends ca {

    /* renamed from: j, reason: collision with root package name */
    protected final byte[] f6556j;

    da(byte[] bArr) {
        this.f6556j = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    protected final String b(Charset charset) {
        return new String(this.f6556j, v(), size(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    final void c(zzbag zzbagVar) throws IOException {
        zzbagVar.a(this.f6556j, v(), size());
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    protected void d(byte[] bArr, int i8, int i9, int i10) {
        System.arraycopy(this.f6556j, 0, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbah) || size() != ((zzbah) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof da)) {
            return obj.equals(this);
        }
        da daVar = (da) obj;
        int iJ = j();
        int iJ2 = daVar.j();
        if (iJ == 0 || iJ2 == 0 || iJ == iJ2) {
            return t(daVar, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    public final boolean g() {
        int iV = v();
        return xc.g(this.f6556j, iV, size() + iV);
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    public final zzbaq i() {
        return zzbaq.d(this.f6556j, v(), size(), true);
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    public byte k(int i8) {
        return this.f6556j[i8];
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    protected final int m(int i8, int i9, int i10) {
        return zzbbq.c(i8, this.f6556j, v(), i10);
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    public final zzbah q(int i8, int i9) {
        int iO = zzbah.o(0, i9, size());
        return iO == 0 ? zzbah.f8521h : new z9(this.f6556j, v(), iO);
    }

    @Override // com.google.android.gms.internal.ads.zzbah
    public int size() {
        return this.f6556j.length;
    }

    @Override // com.google.android.gms.internal.ads.ca
    final boolean t(zzbah zzbahVar, int i8, int i9) {
        if (i9 > zzbahVar.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i9);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i9 > zzbahVar.size()) {
            int size2 = zzbahVar.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i9);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(zzbahVar instanceof da)) {
            return zzbahVar.q(0, i9).equals(q(0, i9));
        }
        da daVar = (da) zzbahVar;
        byte[] bArr = this.f6556j;
        byte[] bArr2 = daVar.f6556j;
        int iV = v() + i9;
        int iV2 = v();
        int iV3 = daVar.v();
        while (iV2 < iV) {
            if (bArr[iV2] != bArr2[iV3]) {
                return false;
            }
            iV2++;
            iV3++;
        }
        return true;
    }

    protected int v() {
        return 0;
    }
}
