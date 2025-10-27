package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

/* loaded from: classes.dex */
final class je implements zzcv {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f6783a;

    je(ce ceVar, Activity activity) {
        this.f6783a = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzcv
    public final void a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityDestroyed(this.f6783a);
    }
}
