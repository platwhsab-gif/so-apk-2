package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class mi extends zzlb {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ ci f6917g;

    mi(ci ciVar) {
        this.f6917g = ciVar;
    }

    @Override // com.google.android.gms.internal.ads.zzla
    public final void l(String str, String str2) throws RemoteException {
        this.f6917g.f6530a.add(new ni(this, str, str2));
    }
}
