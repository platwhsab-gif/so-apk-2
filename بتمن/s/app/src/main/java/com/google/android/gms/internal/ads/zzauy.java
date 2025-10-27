package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzauy implements zzatz {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f8399c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private final zzaxn f8400a;

    /* renamed from: b, reason: collision with root package name */
    private final zzatz f8401b;

    public zzauy(zzaxn zzaxnVar, zzatz zzatzVar) {
        this.f8400a = zzaxnVar;
        this.f8401b = zzatzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrI = zzauo.i(this.f8400a).i();
        byte[] bArrA = this.f8401b.a(bArrI, f8399c);
        byte[] bArrA2 = ((zzatz) zzauo.e(this.f8400a.w(), bArrI)).a(bArr, bArr2);
        return ByteBuffer.allocate(bArrA.length + 4 + bArrA2.length).putInt(bArrA.length).put(bArrA).put(bArrA2).array();
    }
}
