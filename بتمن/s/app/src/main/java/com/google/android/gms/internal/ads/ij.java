package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzal;
import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class ij {

    /* renamed from: a, reason: collision with root package name */
    zzal f6740a;

    /* renamed from: b, reason: collision with root package name */
    zzjj f6741b;

    /* renamed from: c, reason: collision with root package name */
    ci f6742c;

    /* renamed from: d, reason: collision with root package name */
    long f6743d;

    /* renamed from: e, reason: collision with root package name */
    boolean f6744e;

    /* renamed from: f, reason: collision with root package name */
    boolean f6745f;

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ hj f6746g;

    ij(hj hjVar, zzss zzssVar) {
        this.f6746g = hjVar;
        this.f6740a = zzssVar.c(hjVar.f6708c);
        ci ciVar = new ci();
        this.f6742c = ciVar;
        zzal zzalVar = this.f6740a;
        zzalVar.k2(new di(ciVar));
        zzalVar.W6(new mi(ciVar));
        zzalVar.y2(new oi(ciVar));
        zzalVar.Z4(new qi(ciVar));
        zzalVar.y0(new si(ciVar));
    }

    ij(hj hjVar, zzss zzssVar, zzjj zzjjVar) {
        this(hjVar, zzssVar);
        this.f6741b = zzjjVar;
    }

    final boolean a() {
        if (this.f6744e) {
            return false;
        }
        zzjj zzjjVar = this.f6741b;
        if (zzjjVar == null) {
            zzjjVar = this.f6746g.f6707b;
        }
        this.f6745f = this.f6740a.P6(zztw.j(zzjjVar));
        this.f6744e = true;
        this.f6743d = zzbv.m().b();
        return true;
    }
}
