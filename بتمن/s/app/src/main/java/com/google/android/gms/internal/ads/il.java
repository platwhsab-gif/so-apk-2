package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class il implements zzatd<Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzzf f6748a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzxt f6749b;

    il(zzzp zzzpVar, zzzf zzzfVar, zzxt zzxtVar) {
        this.f6748a = zzzfVar;
        this.f6749b = zzxtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzatd
    public final void a(String str) {
        try {
            this.f6748a.P0(str);
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
    }
}
