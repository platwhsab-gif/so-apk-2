package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
final class dg implements BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzhd f6567a;

    dg(zzhd zzhdVar) {
        this.f6567a = zzhdVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        synchronized (this.f6567a.f9120b) {
            this.f6567a.f9123e = null;
            if (this.f6567a.f9121c != null) {
                zzhd.e(this.f6567a, null);
            }
            this.f6567a.f9120b.notifyAll();
        }
    }
}
