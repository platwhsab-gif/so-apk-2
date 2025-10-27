package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* loaded from: classes.dex */
final class g2 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Context f6636g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzaoj f6637h;

    g2(zzaje zzajeVar, Context context, zzaoj zzaojVar) {
        this.f6636g = context;
        this.f6637h = zzaojVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f6637h.b(AdvertisingIdClient.b(this.f6636g));
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e8) {
            this.f6637h.c(e8);
            zzane.d("Exception while getting advertising Id info", e8);
        }
    }
}
