package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class n implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzaoj f6921g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f6922h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzabv f6923i;

    n(zzabv zzabvVar, zzaoj zzaojVar, String str) {
        this.f6923i = zzabvVar;
        this.f6921g = zzaojVar;
        this.f6922h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6921g.b(this.f6923i.f7507c.j8().get(this.f6922h));
    }
}
