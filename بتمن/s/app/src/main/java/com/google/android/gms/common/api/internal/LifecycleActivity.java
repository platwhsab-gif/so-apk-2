package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

@KeepForSdk
/* loaded from: classes.dex */
public class LifecycleActivity {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5619a;

    public LifecycleActivity(Activity activity) {
        Preconditions.l(activity, "Activity must not be null");
        this.f5619a = activity;
    }

    public final Activity a() {
        return (Activity) this.f5619a;
    }

    public final androidx.fragment.app.d b() {
        return (androidx.fragment.app.d) this.f5619a;
    }

    public final boolean c() {
        return this.f5619a instanceof Activity;
    }

    public final boolean d() {
        return this.f5619a instanceof androidx.fragment.app.d;
    }
}
