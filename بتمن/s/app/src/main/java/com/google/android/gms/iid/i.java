package com.google.android.gms.iid;

import android.util.Log;

/* loaded from: classes.dex */
final class i implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ g f6413g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzi f6414h;

    i(zzi zziVar, g gVar) {
        this.f6414h = zziVar;
        this.f6413g = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "bg processing of the intent starting now");
        }
        this.f6414h.f6433g.handleIntent(this.f6413g.f6407a);
        this.f6413g.a();
    }
}
