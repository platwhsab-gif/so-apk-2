package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes.dex */
final class de implements zzcv {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6564a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Bundle f6565b;

    de(ce ceVar, Activity activity, Bundle bundle) {
        this.f6564a = activity;
        this.f6565b = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzcv
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityCreated(this.f6564a, this.f6565b);
    }
}
