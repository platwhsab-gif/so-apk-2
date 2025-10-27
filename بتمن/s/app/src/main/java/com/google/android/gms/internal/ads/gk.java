package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class gk implements com.google.android.gms.ads.internal.gmsg.zzv<zzwb> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzci f6664a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzuu f6665b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzamk f6666c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ zzvf f6667d;

    gk(zzvf zzvfVar, zzci zzciVar, zzuu zzuuVar, zzamk zzamkVar) {
        this.f6667d = zzvfVar;
        this.f6664a = zzciVar;
        this.f6665b = zzuuVar;
        this.f6666c = zzamkVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzwb zzwbVar, Map map) {
        synchronized (this.f6667d.f9868a) {
            zzane.h("JS Engine is requesting an update");
            if (this.f6667d.f9875h == 0) {
                zzane.h("Starting reload.");
                this.f6667d.f9875h = 2;
                this.f6667d.b(this.f6664a);
            }
            this.f6665b.O("/requestReload", (com.google.android.gms.ads.internal.gmsg.zzv) this.f6666c.a());
        }
    }
}
