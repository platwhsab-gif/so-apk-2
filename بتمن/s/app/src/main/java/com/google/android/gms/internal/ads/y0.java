package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class y0 implements zzaoo<zzaef> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzaen f7365a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzadz f7366b;

    y0(zzadz zzadzVar, zzaen zzaenVar) {
        this.f7366b = zzadzVar;
        this.f7365a = zzaenVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final /* synthetic */ void a(zzaef zzaefVar) {
        if (this.f7366b.a(this.f7365a, zzaefVar)) {
            return;
        }
        this.f7366b.b();
    }
}
