package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
final class bi implements BaseGmsClient.BaseOnConnectionFailedListener {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaoj f6495a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzsm f6496b;

    bi(zzsm zzsmVar, zzaoj zzaojVar) {
        this.f6496b = zzsmVar;
        this.f6495a = zzaojVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        synchronized (this.f6496b.f9834d) {
            this.f6495a.c(new RuntimeException("Connection failed."));
        }
    }
}
