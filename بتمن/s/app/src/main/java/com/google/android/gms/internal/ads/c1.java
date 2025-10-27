package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* loaded from: classes.dex */
final class c1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ JSONObject f6508g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f6509h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzafa f6510i;

    c1(zzafa zzafaVar, JSONObject jSONObject, String str) {
        this.f6510i = zzafaVar;
        this.f6508g = jSONObject;
        this.f6509h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6510i.f7687h = zzafa.f7679m.g(null);
        this.f6510i.f7687h.b(new d1(this), new e1(this));
    }
}
