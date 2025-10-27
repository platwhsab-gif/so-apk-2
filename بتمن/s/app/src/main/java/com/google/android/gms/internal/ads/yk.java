package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class yk implements zzaom {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaoj f7388a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzvs f7389b;

    yk(zzwq zzwqVar, zzaoj zzaojVar, zzvs zzvsVar) {
        this.f7388a = zzaojVar;
        this.f7389b = zzvsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaom
    public final void run() {
        this.f7388a.c(new zzwe("Unable to obtain a JavascriptEngine."));
        this.f7389b.e();
    }
}
