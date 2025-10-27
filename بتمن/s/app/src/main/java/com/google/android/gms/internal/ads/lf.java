package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
final class lf implements zzgc {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6872a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Bundle f6873b;

    lf(kf kfVar, Activity activity, Bundle bundle) {
        this.f6872a = activity;
        this.f6873b = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzgc
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityCreated(this.f6872a, this.f6873b);
    }
}
