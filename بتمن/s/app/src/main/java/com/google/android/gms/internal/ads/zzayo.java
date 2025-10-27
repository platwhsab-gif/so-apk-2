package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;

/* loaded from: classes.dex */
public final class zzayo implements zzaue {

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f8432g = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    private final ECPrivateKey f8433a;

    /* renamed from: b, reason: collision with root package name */
    private final zzayq f8434b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8435c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f8436d;

    /* renamed from: e, reason: collision with root package name */
    private final zzayw f8437e;

    /* renamed from: f, reason: collision with root package name */
    private final zzayn f8438f;

    public zzayo(ECPrivateKey eCPrivateKey, byte[] bArr, String str, zzayw zzaywVar, zzayn zzaynVar) throws GeneralSecurityException {
        this.f8433a = eCPrivateKey;
        this.f8434b = new zzayq(eCPrivateKey);
        this.f8436d = bArr;
        this.f8435c = str;
        this.f8437e = zzaywVar;
        this.f8438f = zzaynVar;
    }
}
