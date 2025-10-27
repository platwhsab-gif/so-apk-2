package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

@KeepForSdk
/* loaded from: classes.dex */
public class LifecycleCallback {

    /* renamed from: g, reason: collision with root package name */
    @KeepForSdk
    protected final LifecycleFragment f5620g;

    @KeepForSdk
    protected LifecycleCallback(LifecycleFragment lifecycleFragment) {
        this.f5620g = lifecycleFragment;
    }

    @KeepForSdk
    public static LifecycleFragment c(Activity activity) {
        return d(new LifecycleActivity(activity));
    }

    @KeepForSdk
    protected static LifecycleFragment d(LifecycleActivity lifecycleActivity) {
        if (lifecycleActivity.d()) {
            return zzd.Y1(lifecycleActivity.b());
        }
        if (lifecycleActivity.c()) {
            return zzb.f(lifecycleActivity.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @Keep
    private static LifecycleFragment getChimeraLifecycleFragmentImpl(LifecycleActivity lifecycleActivity) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    @KeepForSdk
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @KeepForSdk
    public Activity b() {
        Activity activityC = this.f5620g.c();
        Preconditions.k(activityC);
        return activityC;
    }

    @KeepForSdk
    public void e(int i8, int i9, Intent intent) {
    }

    @KeepForSdk
    public void f(Bundle bundle) {
    }

    @KeepForSdk
    public void g() {
    }

    @KeepForSdk
    public void h() {
    }

    @KeepForSdk
    public void i(Bundle bundle) {
    }

    @KeepForSdk
    public void j() {
    }

    @KeepForSdk
    public void k() {
    }
}
