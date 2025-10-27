package com.google.android.gms.iid;

import android.content.Intent;
import android.util.Log;

/* loaded from: classes.dex */
final class h implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Intent f6411g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ g f6412h;

    h(g gVar, Intent intent) {
        this.f6412h = gVar;
        this.f6411g = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String action = this.f6411g.getAction();
        StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
        sb.append("Service took too long to process intent: ");
        sb.append(action);
        sb.append(" App may get closed.");
        Log.w("EnhancedIntentService", sb.toString());
        this.f6412h.a();
    }
}
