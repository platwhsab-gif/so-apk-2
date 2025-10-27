package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
final class t5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7142g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f7143h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ int f7144i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ zzaqh f7145j;

    t5(zzaqh zzaqhVar, String str, String str2, int i8) {
        this.f7145j = zzaqhVar;
        this.f7142g = str;
        this.f7143h = str2;
        this.f7144i = i8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put("src", this.f7142g);
        map.put("cachedSrc", this.f7143h);
        map.put("totalBytes", Integer.toString(this.f7144i));
        this.f7145j.g("onPrecacheEvent", map);
    }
}
