package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
final class s5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7096g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f7097h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ int f7098i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ int f7099j;

    /* renamed from: k, reason: collision with root package name */
    private final /* synthetic */ boolean f7100k = false;

    /* renamed from: l, reason: collision with root package name */
    private final /* synthetic */ zzaqh f7101l;

    s5(zzaqh zzaqhVar, String str, String str2, int i8, int i9, boolean z8) {
        this.f7101l = zzaqhVar;
        this.f7096g = str;
        this.f7097h = str2;
        this.f7098i = i8;
        this.f7099j = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheProgress");
        map.put("src", this.f7096g);
        map.put("cachedSrc", this.f7097h);
        map.put("bytesLoaded", Integer.toString(this.f7098i));
        map.put("totalBytes", Integer.toString(this.f7099j));
        map.put("cacheReady", this.f7100k ? "1" : "0");
        this.f7101l.g("onPrecacheEvent", map);
    }
}
