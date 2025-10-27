package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class zzvw extends zzaop<zzuu> {

    /* renamed from: f, reason: collision with root package name */
    private zzalo<zzuu> f9880f;

    /* renamed from: e, reason: collision with root package name */
    private final Object f9879e = new Object();

    /* renamed from: g, reason: collision with root package name */
    private boolean f9881g = false;

    /* renamed from: h, reason: collision with root package name */
    private int f9882h = 0;

    public zzvw(zzalo<zzuu> zzaloVar) {
        this.f9880f = zzaloVar;
    }

    private final void i() {
        synchronized (this.f9879e) {
            Preconditions.m(this.f9882h >= 0);
            if (this.f9881g && this.f9882h == 0) {
                zzakb.l("No reference is left (including root). Cleaning up engine.");
                b(new rk(this), new zzaon());
            } else {
                zzakb.l("There are still references to the engine. Not destroying.");
            }
        }
    }

    public final zzvs f() {
        zzvs zzvsVar = new zzvs(this);
        synchronized (this.f9879e) {
            b(new pk(this, zzvsVar), new qk(this, zzvsVar));
            Preconditions.m(this.f9882h >= 0);
            this.f9882h++;
        }
        return zzvsVar;
    }

    protected final void g() {
        synchronized (this.f9879e) {
            Preconditions.m(this.f9882h > 0);
            zzakb.l("Releasing 1 reference for JS Engine");
            this.f9882h--;
            i();
        }
    }

    public final void h() {
        synchronized (this.f9879e) {
            Preconditions.m(this.f9882h >= 0);
            zzakb.l("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.f9881g = true;
            i();
        }
    }
}
