package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;

/* loaded from: classes.dex */
final class xh extends zzaoj<ParcelFileDescriptor> {

    /* renamed from: m, reason: collision with root package name */
    private final /* synthetic */ zzsm f7355m;

    xh(zzsm zzsmVar) {
        this.f7355m = zzsmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaoj, java.util.concurrent.Future
    public final boolean cancel(boolean z8) {
        this.f7355m.b();
        return super.cancel(z8);
    }
}
