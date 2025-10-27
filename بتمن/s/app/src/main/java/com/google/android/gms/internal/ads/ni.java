package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class ni implements cj {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f6946a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f6947b;

    ni(mi miVar, String str, String str2) {
        this.f6946a = str;
        this.f6947b = str2;
    }

    @Override // com.google.android.gms.internal.ads.cj
    public final void a(dj djVar) throws RemoteException {
        zzla zzlaVar = djVar.f6571c;
        if (zzlaVar != null) {
            zzlaVar.l(this.f6946a, this.f6947b);
        }
    }
}
