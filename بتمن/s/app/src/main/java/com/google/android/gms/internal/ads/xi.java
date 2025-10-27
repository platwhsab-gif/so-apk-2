package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class xi implements cj {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzagu f7356a;

    xi(si siVar, zzagu zzaguVar) {
        this.f7356a = zzaguVar;
    }

    @Override // com.google.android.gms.internal.ads.cj
    public final void a(dj djVar) throws RemoteException {
        zzahe zzaheVar = djVar.f6574f;
        if (zzaheVar != null) {
            zzaheVar.j3(this.f7356a);
        }
    }
}
