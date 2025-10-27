package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class t1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzjj f7135g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzxq f7136h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzahn f7137i;

    t1(zzahn zzahnVar, zzjj zzjjVar, zzxq zzxqVar) {
        this.f7137i = zzahnVar;
        this.f7135g = zzjjVar;
        this.f7136h = zzxqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7137i.m(this.f7135g, this.f7136h);
    }
}
