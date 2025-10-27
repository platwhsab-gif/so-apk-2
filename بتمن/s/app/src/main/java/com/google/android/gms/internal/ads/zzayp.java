package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* loaded from: classes.dex */
public final class zzayp implements zzauf {

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f8439f = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private final zzayr f8440a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8441b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f8442c;

    /* renamed from: d, reason: collision with root package name */
    private final zzayw f8443d;

    /* renamed from: e, reason: collision with root package name */
    private final zzayn f8444e;

    public zzayp(ECPublicKey eCPublicKey, byte[] bArr, String str, zzayw zzaywVar, zzayn zzaynVar) throws GeneralSecurityException {
        zzayt.f(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.f8440a = new zzayr(eCPublicKey);
        this.f8442c = bArr;
        this.f8441b = str;
        this.f8443d = zzaywVar;
        this.f8444e = zzaynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzauf
    public final byte[] a(byte[] bArr, byte[] bArr2) throws IllegalStateException, GeneralSecurityException {
        zzays zzaysVarA = this.f8440a.a(this.f8441b, this.f8442c, bArr2, this.f8444e.b(), this.f8443d);
        byte[] bArrA = this.f8444e.a(zzaysVarA.b()).a(bArr, f8439f);
        byte[] bArrA2 = zzaysVarA.a();
        return ByteBuffer.allocate(bArrA2.length + bArrA.length).put(bArrA2).put(bArrA).array();
    }
}
