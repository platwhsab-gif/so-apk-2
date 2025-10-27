package com.google.android.gms.iid;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* loaded from: classes.dex */
public final class zzi extends Binder {

    /* renamed from: g, reason: collision with root package name */
    private final zze f6433g;

    zzi(zze zzeVar) {
        this.f6433g = zzeVar;
    }

    public final void b(g gVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "service received new intent via bind strategy");
        }
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "intent being queued for bg execution");
        }
        this.f6433g.f6428g.execute(new i(this, gVar));
    }
}
