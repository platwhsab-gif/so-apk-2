package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
final class rf implements zzgc {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f7081a;

    rf(kf kfVar, Activity activity) {
        this.f7081a = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzgc
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityDestroyed(this.f7081a);
    }
}
