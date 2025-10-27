package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
final class p7 implements zzauf {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaum f6993a;

    p7(zzaum zzaumVar) {
        this.f6993a = zzaumVar;
    }

    @Override // com.google.android.gms.internal.ads.zzauf
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return zzayk.b(this.f6993a.c().b(), ((zzauf) this.f6993a.c().a()).a(bArr, bArr2));
    }
}
