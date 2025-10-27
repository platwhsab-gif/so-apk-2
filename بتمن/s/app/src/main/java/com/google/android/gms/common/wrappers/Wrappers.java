package com.google.android.gms.common.wrappers;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* loaded from: classes.dex */
public class Wrappers {

    /* renamed from: b, reason: collision with root package name */
    private static Wrappers f6275b = new Wrappers();

    /* renamed from: a, reason: collision with root package name */
    private PackageManagerWrapper f6276a = null;

    @KeepForSdk
    public static PackageManagerWrapper a(Context context) {
        return f6275b.b(context);
    }

    @VisibleForTesting
    public final synchronized PackageManagerWrapper b(Context context) {
        if (this.f6276a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f6276a = new PackageManagerWrapper(context);
        }
        return this.f6276a;
    }
}
