package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class h implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzajh f6670g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzabh f6671h;

    h(zzabh zzabhVar, zzajh zzajhVar) {
        this.f6671h = zzabhVar;
        this.f6670g = zzajhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f6671h.f7480f) {
            zzabh zzabhVar = this.f6671h;
            zzabhVar.f7478d.i6(this.f6670g);
        }
    }
}
