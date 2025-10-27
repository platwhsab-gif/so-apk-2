package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.zzv;

/* loaded from: classes.dex */
final class a extends zzv {

    /* renamed from: g, reason: collision with root package name */
    private final ListenerHolder<LocationCallback> f10132g;

    @Override // com.google.android.gms.location.zzu
    public final void r4(LocationAvailability locationAvailability) {
        this.f10132g.c(new c(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.zzu
    public final void w5(LocationResult locationResult) {
        this.f10132g.c(new b(this, locationResult));
    }
}
