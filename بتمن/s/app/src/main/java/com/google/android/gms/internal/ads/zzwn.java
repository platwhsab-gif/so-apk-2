package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzwn {

    /* renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    private static final zzalo<zzuu> f9890b = new vk();

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    private static final zzalo<zzuu> f9891c = new wk();

    /* renamed from: a, reason: collision with root package name */
    private final zzvf f9892a;

    public zzwn(Context context, zzang zzangVar, String str) {
        this.f9892a = new zzvf(context, zzangVar, str, f9890b, f9891c);
    }

    public final <I, O> zzwf<I, O> a(String str, zzwi<I> zzwiVar, zzwh<O> zzwhVar) {
        return new zzwq(this.f9892a, str, zzwiVar, zzwhVar);
    }
}
