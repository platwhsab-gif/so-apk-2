package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
final class l0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f5713a;

    /* renamed from: b, reason: collision with root package name */
    private final ConnectionResult f5714b;

    l0(ConnectionResult connectionResult, int i8) {
        Preconditions.k(connectionResult);
        this.f5714b = connectionResult;
        this.f5713a = i8;
    }

    final int a() {
        return this.f5713a;
    }

    final ConnectionResult b() {
        return this.f5714b;
    }
}
