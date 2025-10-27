package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
final class ge implements zzcv {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6660a;

    ge(ce ceVar, Activity activity) {
        this.f6660a = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzcv
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityPaused(this.f6660a);
    }
}
