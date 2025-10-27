package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class th implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzpd f7168g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzpp f7169h;

    th(zzpp zzppVar, zzpd zzpdVar) {
        this.f7169h = zzppVar;
        this.f7168g = zzpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7169h.m7(this.f7168g);
    }
}
