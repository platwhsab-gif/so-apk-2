package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzbv;

@zzadh
/* loaded from: classes.dex */
public final class zzafm {

    /* renamed from: b, reason: collision with root package name */
    public final zzhn f7704b;

    /* renamed from: c, reason: collision with root package name */
    public final zzajc f7705c;

    /* renamed from: d, reason: collision with root package name */
    public final zzmz f7706d;

    /* renamed from: e, reason: collision with root package name */
    public final zzagh f7707e;

    /* renamed from: f, reason: collision with root package name */
    public final zzwu f7708f;

    /* renamed from: g, reason: collision with root package name */
    public final zzagi f7709g;

    /* renamed from: h, reason: collision with root package name */
    public final zzagj f7710h;

    /* renamed from: i, reason: collision with root package name */
    public final zzaav f7711i;

    /* renamed from: j, reason: collision with root package name */
    public final zzajg f7712j;

    /* renamed from: l, reason: collision with root package name */
    public final zzafr f7714l;

    /* renamed from: a, reason: collision with root package name */
    public final zzafy f7703a = null;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f7713k = true;

    private zzafm(zzafy zzafyVar, zzhn zzhnVar, zzajc zzajcVar, zzmz zzmzVar, zzagh zzaghVar, zzwu zzwuVar, zzagi zzagiVar, zzagj zzagjVar, zzaav zzaavVar, zzajg zzajgVar, boolean z8, zzafr zzafrVar) {
        this.f7704b = zzhnVar;
        this.f7705c = zzajcVar;
        this.f7706d = zzmzVar;
        this.f7707e = zzaghVar;
        this.f7708f = zzwuVar;
        this.f7709g = zzagiVar;
        this.f7710h = zzagjVar;
        this.f7711i = zzaavVar;
        this.f7712j = zzajgVar;
        this.f7714l = zzafrVar;
    }

    public static zzafm a(Context context) {
        zzbv.D().a(context);
        zzagn zzagnVar = new zzagn(context);
        return new zzafm(null, new zzhq(), new zzajd(), new zzmy(), new zzagf(context, zzagnVar.a()), new zzwv(), new zzagl(), new zzagm(), new zzaau(), new zzaje(), true, zzagnVar);
    }
}
