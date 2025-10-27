package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class pi implements cj {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzoa f7022a;

    pi(oi oiVar, zzoa zzoaVar) {
        this.f7022a = zzoaVar;
    }

    @Override // com.google.android.gms.internal.ads.cj
    public final void a(dj djVar) throws RemoteException {
        zzod zzodVar = djVar.f6572d;
        if (zzodVar != null) {
            zzodVar.J6(this.f7022a);
        }
    }
}
