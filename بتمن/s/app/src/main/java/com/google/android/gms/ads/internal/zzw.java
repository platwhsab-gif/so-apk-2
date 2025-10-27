package com.google.android.gms.ads.internal;

import android.content.Context;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaio;
import com.google.android.gms.internal.ads.zzaip;
import com.google.android.gms.internal.ads.zzaiu;
import com.google.android.gms.internal.ads.zzaph;
import com.google.android.gms.internal.ads.zzapo;
import com.google.android.gms.internal.ads.zzaqb;
import com.google.android.gms.internal.ads.zzaqm;
import com.google.android.gms.internal.ads.zzhx;

@zzadh
/* loaded from: classes.dex */
public final class zzw {

    /* renamed from: a, reason: collision with root package name */
    public final zzaqm f5340a;

    /* renamed from: b, reason: collision with root package name */
    public final zzaph f5341b;

    /* renamed from: c, reason: collision with root package name */
    public final zzaiu f5342c;

    /* renamed from: d, reason: collision with root package name */
    public final zzhx f5343d;

    private zzw(zzaqm zzaqmVar, zzaph zzaphVar, zzaiu zzaiuVar, zzhx zzhxVar) {
        this.f5340a = zzaqmVar;
        this.f5341b = zzaphVar;
        this.f5342c = zzaiuVar;
        this.f5343d = zzhxVar;
    }

    public static zzw a(Context context) {
        return new zzw(new zzaqb(), new zzapo(), new zzaio(new zzaip()), new zzhx(context));
    }
}
