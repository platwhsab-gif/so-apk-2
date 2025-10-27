package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzoo;
import com.google.android.gms.internal.ads.zzoq;
import com.google.android.gms.internal.ads.zzov;
import com.google.android.gms.internal.ads.zzpb;
import java.util.List;

/* loaded from: classes.dex */
final class t implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzpb f5164g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ int f5165h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ List f5166i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ zzbc f5167j;

    t(zzbc zzbcVar, zzpb zzpbVar, int i8, List list) {
        this.f5167j = zzbcVar;
        this.f5164g = zzpbVar;
        this.f5165h = i8;
        this.f5166i = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzpb zzpbVar = this.f5164g;
            if (zzpbVar instanceof zzoq) {
                zzbc zzbcVar = this.f5167j;
                if (zzbcVar.f5192l.f5330z != null) {
                    zzbcVar.f5190j = this.f5165h != this.f5166i.size() - 1;
                    zzov zzovVarT7 = zzbc.T7(this.f5164g);
                    this.f5167j.f5192l.f5330z.w4(zzovVarT7);
                    this.f5167j.a8(zzovVarT7.r());
                    return;
                }
            }
            if (zzpbVar instanceof zzoq) {
                zzbc zzbcVar2 = this.f5167j;
                if (zzbcVar2.f5192l.f5329y != null) {
                    zzbcVar2.f5190j = this.f5165h != this.f5166i.size() - 1;
                    zzoq zzoqVar = (zzoq) this.f5164g;
                    this.f5167j.f5192l.f5329y.A4(zzoqVar);
                    this.f5167j.a8(zzoqVar.r());
                    return;
                }
            }
            if (zzpbVar instanceof zzoo) {
                zzbc zzbcVar3 = this.f5167j;
                if (zzbcVar3.f5192l.f5330z != null) {
                    zzbcVar3.f5190j = this.f5165h != this.f5166i.size() - 1;
                    zzov zzovVarT72 = zzbc.T7(this.f5164g);
                    this.f5167j.f5192l.f5330z.w4(zzovVarT72);
                    this.f5167j.a8(zzovVarT72.r());
                    return;
                }
            }
            if (zzpbVar instanceof zzoo) {
                zzbc zzbcVar4 = this.f5167j;
                if (zzbcVar4.f5192l.f5328x != null) {
                    zzbcVar4.f5190j = this.f5165h != this.f5166i.size() - 1;
                    zzoo zzooVar = (zzoo) this.f5164g;
                    this.f5167j.f5192l.f5328x.R1(zzooVar);
                    this.f5167j.a8(zzooVar.r());
                    return;
                }
            }
            this.f5167j.F7(3, this.f5165h != this.f5166i.size() - 1);
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }
}
