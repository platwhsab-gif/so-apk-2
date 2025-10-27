package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes.dex */
final class u5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f7187g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f7188h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ String f7189i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ String f7190j;

    /* renamed from: k, reason: collision with root package name */
    private final /* synthetic */ zzaqh f7191k;

    u5(zzaqh zzaqhVar, String str, String str2, String str3, String str4) {
        this.f7191k = zzaqhVar;
        this.f7187g = str;
        this.f7188h = str2;
        this.f7189i = str3;
        this.f7190j = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheCanceled");
        map.put("src", this.f7187g);
        if (!TextUtils.isEmpty(this.f7188h)) {
            map.put("cachedSrc", this.f7188h);
        }
        zzaqh zzaqhVar = this.f7191k;
        map.put("type", zzaqh.i(this.f7189i));
        map.put("reason", this.f7189i);
        if (!TextUtils.isEmpty(this.f7190j)) {
            map.put("message", this.f7190j);
        }
        this.f7191k.g("onPrecacheEvent", map);
    }
}
