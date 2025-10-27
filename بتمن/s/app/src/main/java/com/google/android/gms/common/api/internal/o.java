package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class o implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ zaaw f5722g;

    /* synthetic */ o(zaaw zaawVar, zaas zaasVar) {
        this.f5722g = zaawVar;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void C(int i8) {
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        this.f5722g.f5754b.lock();
        try {
            if (this.f5722g.p(connectionResult)) {
                this.f5722g.h();
                this.f5722g.m();
            } else {
                this.f5722g.k(connectionResult);
            }
        } finally {
            this.f5722g.f5754b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void T(Bundle bundle) {
        ((com.google.android.gms.signin.zae) Preconditions.k(this.f5722g.f5763k)).m(new n(this.f5722g));
    }
}
