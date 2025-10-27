package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* loaded from: classes.dex */
public final class zaae extends zap {

    /* renamed from: l, reason: collision with root package name */
    private final m.b<ApiKey<?>> f5748l;

    /* renamed from: m, reason: collision with root package name */
    private final GoogleApiManager f5749m;

    @VisibleForTesting
    zaae(LifecycleFragment lifecycleFragment, GoogleApiManager googleApiManager, GoogleApiAvailability googleApiAvailability) {
        super(lifecycleFragment, googleApiAvailability);
        this.f5748l = new m.b<>();
        this.f5749m = googleApiManager;
        this.f5620g.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, GoogleApiManager googleApiManager, ApiKey<?> apiKey) {
        LifecycleFragment lifecycleFragmentC = LifecycleCallback.c(activity);
        zaae zaaeVar = (zaae) lifecycleFragmentC.b("ConnectionlessLifecycleHelper", zaae.class);
        if (zaaeVar == null) {
            zaaeVar = new zaae(lifecycleFragmentC, googleApiManager, GoogleApiAvailability.p());
        }
        Preconditions.l(apiKey, "ApiKey cannot be null");
        zaaeVar.f5748l.add(apiKey);
        googleApiManager.c(zaaeVar);
    }

    private final void v() {
        if (this.f5748l.isEmpty()) {
            return;
        }
        this.f5749m.c(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.f5749m.d(this);
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void m(ConnectionResult connectionResult, int i8) {
        this.f5749m.G(connectionResult, i8);
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void n() {
        this.f5749m.a();
    }

    final m.b<ApiKey<?>> t() {
        return this.f5748l;
    }
}
