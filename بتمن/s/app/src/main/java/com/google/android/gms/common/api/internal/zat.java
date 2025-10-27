package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class zat implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: g, reason: collision with root package name */
    public final Api<?> f5878g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f5879h;

    /* renamed from: i, reason: collision with root package name */
    private zau f5880i;

    private final zau b() {
        Preconditions.l(this.f5880i, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.f5880i;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void C(int i8) {
        b().C(i8);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        b().Z(connectionResult, this.f5878g, this.f5879h);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void T(Bundle bundle) {
        b().T(bundle);
    }

    public final void a(zau zauVar) {
        this.f5880i = zauVar;
    }
}
