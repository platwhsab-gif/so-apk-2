package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes.dex */
final class jl implements zzatd<zzate, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzzh f6795a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzxt f6796b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ zzzp f6797c;

    jl(zzzp zzzpVar, zzzh zzzhVar, zzxt zzxtVar) {
        this.f6797c = zzzpVar;
        this.f6795a = zzzhVar;
        this.f6796b = zzxtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzatd
    public final void a(String str) {
        try {
            this.f6795a.P0(str);
        } catch (RemoteException e8) {
            zzane.d("", e8);
        }
    }
}
