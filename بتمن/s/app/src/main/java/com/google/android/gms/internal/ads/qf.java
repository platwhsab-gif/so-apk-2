package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
final class qf implements zzgc {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f7049a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Bundle f7050b;

    qf(kf kfVar, Activity activity, Bundle bundle) {
        this.f7049a = activity;
        this.f7050b = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzgc
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivitySaveInstanceState(this.f7049a, this.f7050b);
    }
}
