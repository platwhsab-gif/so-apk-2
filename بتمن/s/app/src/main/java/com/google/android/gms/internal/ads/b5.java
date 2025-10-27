package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class b5 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ String f6482g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ String f6483h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzaov f6484i;

    b5(zzaov zzaovVar, String str, String str2) {
        this.f6484i = zzaovVar;
        this.f6482g = str;
        this.f6483h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f6484i.f8187w != null) {
            this.f6484i.f8187w.d(this.f6482g, this.f6483h);
        }
    }
}
