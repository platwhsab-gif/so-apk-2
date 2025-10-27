package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
/* loaded from: classes.dex */
public final class zzd extends zzab {

    /* renamed from: g, reason: collision with root package name */
    private BaseGmsClient f6117g;

    /* renamed from: h, reason: collision with root package name */
    private final int f6118h;

    public zzd(BaseGmsClient baseGmsClient, int i8) {
        this.f6117g = baseGmsClient;
        this.f6118h = i8;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void K4(int i8, IBinder iBinder, zzj zzjVar) {
        BaseGmsClient baseGmsClient = this.f6117g;
        Preconditions.l(baseGmsClient, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        Preconditions.k(zzjVar);
        BaseGmsClient.h0(baseGmsClient, zzjVar);
        p4(i8, iBinder, zzjVar.f6124g);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void Y2(int i8, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void p4(int i8, IBinder iBinder, Bundle bundle) {
        Preconditions.l(this.f6117g, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f6117g.S(i8, iBinder, bundle, this.f6118h);
        this.f6117g = null;
    }
}
