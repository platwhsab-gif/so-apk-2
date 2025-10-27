package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes.dex */
final class k0 implements GoogleApiClient.OnConnectionFailedListener {

    /* renamed from: g, reason: collision with root package name */
    public final int f5707g;

    /* renamed from: h, reason: collision with root package name */
    public final GoogleApiClient f5708h;

    /* renamed from: i, reason: collision with root package name */
    public final GoogleApiClient.OnConnectionFailedListener f5709i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ zak f5710j;

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void O(ConnectionResult connectionResult) {
        Log.d("AutoManageHelper", "beginFailureResolution for ".concat(String.valueOf(connectionResult)));
        this.f5710j.s(connectionResult, this.f5707g);
    }
}
