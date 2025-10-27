package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzaaq;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzjd;

@zzadh
/* loaded from: classes.dex */
public final class zzs extends zzaaq {

    /* renamed from: g, reason: collision with root package name */
    private AdOverlayInfoParcel f5141g;

    /* renamed from: h, reason: collision with root package name */
    private Activity f5142h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5143i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f5144j = false;

    public zzs(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f5141g = adOverlayInfoParcel;
        this.f5142h = activity;
    }

    private final synchronized void n7() {
        if (!this.f5144j) {
            zzn zznVar = this.f5141g.f5081i;
            if (zznVar != null) {
                zznVar.y5();
            }
            this.f5144j = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final boolean E4() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void H(Bundle bundle) throws RemoteException {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f5143i);
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void J5() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void Q() throws RemoteException {
        if (this.f5142h.isFinishing()) {
            n7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void U1() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void W1(IObjectWrapper iObjectWrapper) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void d7(Bundle bundle) {
        zzn zznVar;
        boolean z8 = bundle != null ? bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false) : false;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f5141g;
        if (adOverlayInfoParcel == null || z8) {
            this.f5142h.finish();
            return;
        }
        if (bundle == null) {
            zzjd zzjdVar = adOverlayInfoParcel.f5080h;
            if (zzjdVar != null) {
                zzjdVar.i();
            }
            if (this.f5142h.getIntent() != null && this.f5142h.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (zznVar = this.f5141g.f5081i) != null) {
                zznVar.i3();
            }
        }
        zzbv.c();
        Activity activity = this.f5142h;
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f5141g;
        if (zza.b(activity, adOverlayInfoParcel2.f5079g, adOverlayInfoParcel2.f5087o)) {
            return;
        }
        this.f5142h.finish();
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onDestroy() throws RemoteException {
        if (this.f5142h.isFinishing()) {
            n7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onPause() throws RemoteException {
        zzn zznVar = this.f5141g.f5081i;
        if (zznVar != null) {
            zznVar.onPause();
        }
        if (this.f5142h.isFinishing()) {
            n7();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onResume() throws RemoteException {
        if (this.f5143i) {
            this.f5142h.finish();
            return;
        }
        this.f5143i = true;
        zzn zznVar = this.f5141g.f5081i;
        if (zznVar != null) {
            zznVar.onResume();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onStart() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void t6() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void w(int i8, int i9, Intent intent) throws RemoteException {
    }
}
