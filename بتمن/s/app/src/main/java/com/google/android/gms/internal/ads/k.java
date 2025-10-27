package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class k implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzajh f6798g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzabt f6799h;

    k(zzabt zzabtVar, zzajh zzajhVar) {
        this.f6799h = zzabtVar;
        this.f6798g = zzajhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6799h.f7498d.i6(this.f6798g);
    }
}
