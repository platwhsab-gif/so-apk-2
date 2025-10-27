package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
/* loaded from: classes.dex */
public class HashAccumulator {

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static int f5460b = 31;

    /* renamed from: a, reason: collision with root package name */
    private int f5461a = 1;

    @KeepForSdk
    public HashAccumulator a(Object obj) {
        this.f5461a = (f5460b * this.f5461a) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    @KeepForSdk
    public int b() {
        return this.f5461a;
    }

    public final HashAccumulator c(boolean z8) {
        this.f5461a = (f5460b * this.f5461a) + (z8 ? 1 : 0);
        return this;
    }
}
