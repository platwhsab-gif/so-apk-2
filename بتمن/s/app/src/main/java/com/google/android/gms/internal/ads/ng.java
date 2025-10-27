package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzjr;

/* loaded from: classes.dex */
final class ng extends zzjr.a<zzaap> {

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Activity f6942b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzjr f6943c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ng(zzjr zzjrVar, Activity activity) {
        super();
        this.f6943c = zzjrVar;
        this.f6942b = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzaap a(zzld zzldVar) throws RemoteException {
        return zzldVar.createAdOverlay(ObjectWrapper.Z(this.f6942b));
    }

    @Override // com.google.android.gms.internal.ads.zzjr.a
    public final /* synthetic */ zzaap b() throws RemoteException {
        zzaap zzaapVarC = this.f6943c.f9335h.c(this.f6942b);
        if (zzaapVarC != null) {
            return zzaapVarC;
        }
        zzjr zzjrVar = this.f6943c;
        zzjr.c(this.f6942b, "ad_overlay");
        return null;
    }
}
