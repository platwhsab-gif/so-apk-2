package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
final class ie implements zzcv {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6731a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Bundle f6732b;

    ie(ce ceVar, Activity activity, Bundle bundle) {
        this.f6731a = activity;
        this.f6732b = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzcv
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivitySaveInstanceState(this.f6731a, this.f6732b);
    }
}
