package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
final class mf implements zzgc {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6911a;

    mf(kf kfVar, Activity activity) {
        this.f6911a = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzgc
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStarted(this.f6911a);
    }
}
