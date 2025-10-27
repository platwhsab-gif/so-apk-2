package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* loaded from: classes.dex */
final class a0 implements BaseGmsClient.ConnectionProgressReportCallbacks, zacs {

    /* renamed from: a, reason: collision with root package name */
    private final Api.Client f5667a;

    /* renamed from: b, reason: collision with root package name */
    private final ApiKey<?> f5668b;

    /* renamed from: c, reason: collision with root package name */
    private IAccountAccessor f5669c = null;

    /* renamed from: d, reason: collision with root package name */
    private Set<Scope> f5670d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5671e = false;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ GoogleApiManager f5672f;

    public a0(GoogleApiManager googleApiManager, Api.Client client, ApiKey<?> apiKey) {
        this.f5672f = googleApiManager;
        this.f5667a = client;
        this.f5668b = apiKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        IAccountAccessor iAccountAccessor;
        if (!this.f5671e || (iAccountAccessor = this.f5669c) == null) {
            return;
        }
        this.f5667a.d(iAccountAccessor, this.f5670d);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void a(ConnectionResult connectionResult) {
        this.f5672f.f5616v.post(new z(this, connectionResult));
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    public final void b(ConnectionResult connectionResult) {
        zabq zabqVar = (zabq) this.f5672f.f5612r.get(this.f5668b);
        if (zabqVar != null) {
            zabqVar.G(connectionResult);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    public final void c(IAccountAccessor iAccountAccessor, Set<Scope> set) {
        if (iAccountAccessor == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            b(new ConnectionResult(4));
        } else {
            this.f5669c = iAccountAccessor;
            this.f5670d = set;
            h();
        }
    }
}
