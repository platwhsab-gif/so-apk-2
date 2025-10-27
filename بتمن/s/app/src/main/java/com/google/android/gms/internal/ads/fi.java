package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class fi implements cj {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f6625a;

    fi(di diVar, int i8) {
        this.f6625a = i8;
    }

    @Override // com.google.android.gms.internal.ads.cj
    public final void a(dj djVar) throws RemoteException {
        zzkh zzkhVar = djVar.f6569a;
        if (zzkhVar != null) {
            zzkhVar.D0(this.f6625a);
        }
    }
}
