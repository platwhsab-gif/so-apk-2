package com.google.android.gms.internal.ads;

import android.content.Context;

@zzadh
/* loaded from: classes.dex */
public final class zzaio implements zzaiu {

    /* renamed from: a, reason: collision with root package name */
    private zzaiv f7905a;

    public zzaio(zzaiv zzaivVar) {
        this.f7905a = zzaivVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaiu
    public final zzait a(Context context, zzang zzangVar, zzaej zzaejVar) {
        if (zzaejVar.T == null) {
            return null;
        }
        return new zzaii(context, zzangVar, zzaejVar.T, zzaejVar.f7639i, this.f7905a);
    }
}
