package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class l0 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzanf f6848g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f6849h;

    l0(zzadb zzadbVar, zzanf zzanfVar, String str) {
        this.f6848g = zzanfVar;
        this.f6849h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6848g.a(this.f6849h);
    }
}
