package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzayx implements zzatz {

    /* renamed from: a, reason: collision with root package name */
    private final zzazi f8449a;

    /* renamed from: b, reason: collision with root package name */
    private final zzauk f8450b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8451c;

    public zzayx(zzazi zzaziVar, zzauk zzaukVar, int i8) {
        this.f8449a = zzaziVar;
        this.f8450b = zzaukVar;
        this.f8451c = i8;
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrA = this.f8449a.a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return zzayk.b(bArrA, this.f8450b.a(zzayk.b(bArr2, bArrA, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }
}
