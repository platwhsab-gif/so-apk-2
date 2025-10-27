package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: classes.dex */
public final class zzauh {

    /* renamed from: a, reason: collision with root package name */
    private zzaxr f8384a;

    private zzauh(zzaxr zzaxrVar) {
        this.f8384a = zzaxrVar;
    }

    static final zzauh a(zzaxr zzaxrVar) throws GeneralSecurityException {
        if (zzaxrVar == null || zzaxrVar.z() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new zzauh(zzaxrVar);
    }

    final zzaxr b() {
        return this.f8384a;
    }

    public final String toString() {
        return c7.a(this.f8384a).toString();
    }
}
