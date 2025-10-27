package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzvs extends zzaop<zzwb> {

    /* renamed from: e, reason: collision with root package name */
    private final Object f9876e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private final zzvw f9877f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9878g;

    public zzvs(zzvw zzvwVar) {
        this.f9877f = zzvwVar;
    }

    public final void e() {
        synchronized (this.f9876e) {
            if (this.f9878g) {
                return;
            }
            this.f9878g = true;
            b(new mk(this), new zzaon());
            b(new nk(this), new ok(this));
        }
    }
}
