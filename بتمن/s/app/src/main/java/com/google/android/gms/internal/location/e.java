package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.zzy;

/* loaded from: classes.dex */
final class e extends zzy {

    /* renamed from: g, reason: collision with root package name */
    private final ListenerHolder<LocationListener> f10135g;

    @Override // com.google.android.gms.location.zzx
    public final synchronized void onLocationChanged(Location location) {
        this.f10135g.c(new f(this, location));
    }
}
