package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzane;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class q implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ JSONObject f5002g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ p f5003h;

    q(p pVar, JSONObject jSONObject) {
        this.f5003h = pVar;
        this.f5002g = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5003h.f5000h.P("fetchHttpRequestCompleted", this.f5002g);
        zzane.f("Dispatched http response.");
    }
}
