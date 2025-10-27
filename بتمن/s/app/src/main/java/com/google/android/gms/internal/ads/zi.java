package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class zi implements cj {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f7411a;

    zi(si siVar, int i8) {
        this.f7411a = i8;
    }

    @Override // com.google.android.gms.internal.ads.cj
    public final void a(dj djVar) throws RemoteException {
        zzahe zzaheVar = djVar.f6574f;
        if (zzaheVar != null) {
            zzaheVar.e0(this.f7411a);
        }
    }
}
