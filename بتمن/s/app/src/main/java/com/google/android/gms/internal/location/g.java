package com.google.android.gms.internal.location;

import android.os.DeadObjectException;
import android.os.IInterface;

/* loaded from: classes.dex */
final class g implements zzbj<zzao> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzk f10137a;

    g(zzk zzkVar) {
        this.f10137a = zzkVar;
    }

    @Override // com.google.android.gms.internal.location.zzbj
    public final void a() {
        this.f10137a.w();
    }

    @Override // com.google.android.gms.internal.location.zzbj
    public final /* synthetic */ IInterface b() throws DeadObjectException {
        return (zzao) this.f10137a.I();
    }
}
