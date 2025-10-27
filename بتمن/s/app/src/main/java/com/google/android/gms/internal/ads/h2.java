package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;

@zzadh
/* loaded from: classes.dex */
final class h2 {

    /* renamed from: a, reason: collision with root package name */
    private long f6677a = -1;

    /* renamed from: b, reason: collision with root package name */
    private long f6678b = -1;

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putLong("topen", this.f6677a);
        bundle.putLong("tclose", this.f6678b);
        return bundle;
    }

    public final long b() {
        return this.f6678b;
    }

    public final void c() {
        this.f6678b = SystemClock.elapsedRealtime();
    }

    public final void d() {
        this.f6677a = SystemClock.elapsedRealtime();
    }
}
