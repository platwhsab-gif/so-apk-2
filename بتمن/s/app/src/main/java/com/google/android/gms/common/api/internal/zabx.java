package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class zabx extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    Context f5826a;

    /* renamed from: b, reason: collision with root package name */
    private final zabw f5827b;

    public zabx(zabw zabwVar) {
        this.f5827b = zabwVar;
    }

    public final void a(Context context) {
        this.f5826a = context;
    }

    public final synchronized void b() {
        Context context = this.f5826a;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.f5826a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f5827b.a();
            b();
        }
    }
}
