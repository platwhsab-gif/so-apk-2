package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
final class nf implements zzgc {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6941a;

    nf(kf kfVar, Activity activity) {
        this.f6941a = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzgc
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityResumed(this.f6941a);
    }
}
