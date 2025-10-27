package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzal;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
public final class zzss {

    /* renamed from: a, reason: collision with root package name */
    private final Context f9835a;

    /* renamed from: b, reason: collision with root package name */
    private final zzxn f9836b;

    /* renamed from: c, reason: collision with root package name */
    private final zzang f9837c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.ads.internal.zzw f9838d;

    zzss(Context context, zzxn zzxnVar, zzang zzangVar, com.google.android.gms.ads.internal.zzw zzwVar) {
        this.f9835a = context;
        this.f9836b = zzxnVar;
        this.f9837c = zzangVar;
        this.f9838d = zzwVar;
    }

    @VisibleForTesting
    public final Context a() {
        return this.f9835a.getApplicationContext();
    }

    @VisibleForTesting
    public final zzal b(String str) {
        return new zzal(this.f9835a, new zzjn(), str, this.f9836b, this.f9837c, this.f9838d);
    }

    @VisibleForTesting
    public final zzal c(String str) {
        return new zzal(this.f9835a.getApplicationContext(), new zzjn(), str, this.f9836b, this.f9837c, this.f9838d);
    }

    @VisibleForTesting
    public final zzss d() {
        return new zzss(this.f9835a.getApplicationContext(), this.f9836b, this.f9837c, this.f9838d);
    }
}
