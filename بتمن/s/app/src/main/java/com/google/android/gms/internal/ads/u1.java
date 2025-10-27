package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
final class u1 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzxq f7179g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzjj f7180h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzahv f7181i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ zzahn f7182j;

    u1(zzahn zzahnVar, zzxq zzxqVar, zzjj zzjjVar, zzahv zzahvVar) {
        this.f7182j = zzahnVar;
        this.f7179g = zzxqVar;
        this.f7180h = zzjjVar;
        this.f7181i = zzahvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7179g.O1(ObjectWrapper.Z(this.f7182j.f7852f), this.f7180h, null, this.f7181i, this.f7182j.f7856j);
        } catch (RemoteException e8) {
            String strValueOf = String.valueOf(this.f7182j.f7850d);
            zzane.e(strValueOf.length() != 0 ? "Fail to initialize adapter ".concat(strValueOf) : new String("Fail to initialize adapter "), e8);
            zzahn zzahnVar = this.f7182j;
            zzahnVar.e(zzahnVar.f7850d, 0);
        }
    }
}
