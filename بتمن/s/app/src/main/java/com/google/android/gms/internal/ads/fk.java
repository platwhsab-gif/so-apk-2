package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class fk implements com.google.android.gms.ads.internal.gmsg.zzv<zzwb> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzvw f6627a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzuu f6628b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzvf f6629c;

    fk(zzvf zzvfVar, zzvw zzvwVar, zzuu zzuuVar) {
        this.f6629c = zzvfVar;
        this.f6627a = zzvwVar;
        this.f6628b = zzuuVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzwb zzwbVar, Map map) {
        synchronized (this.f6629c.f9868a) {
            if (this.f6627a.c() != -1 && this.f6627a.c() != 1) {
                this.f6629c.f9875h = 0;
                this.f6629c.f9872e.a(this.f6628b);
                this.f6627a.a(this.f6628b);
                this.f6629c.f9874g = this.f6627a;
                zzakb.l("Successfully loaded JS Engine.");
            }
        }
    }
}
