package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationListener;

/* loaded from: classes.dex */
final class f implements ListenerHolder.Notifier<LocationListener> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Location f10136a;

    f(e eVar, Location location) {
        this.f10136a = location;
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final /* synthetic */ void a(LocationListener locationListener) {
        locationListener.onLocationChanged(this.f10136a);
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void b() {
    }
}
