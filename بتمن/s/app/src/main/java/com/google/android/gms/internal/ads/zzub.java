package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.zzal;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;

@zzadh
/* loaded from: classes.dex */
public final class zzub extends zzkt {

    /* renamed from: g, reason: collision with root package name */
    private final String f9848g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9849h;

    /* renamed from: i, reason: collision with root package name */
    private final zzss f9850i;

    /* renamed from: j, reason: collision with root package name */
    private zzal f9851j;

    /* renamed from: k, reason: collision with root package name */
    private final dj f9852k;

    public zzub(Context context, String str, zzxn zzxnVar, zzang zzangVar, com.google.android.gms.ads.internal.zzw zzwVar) {
        this(str, new zzss(context, zzxnVar, zzangVar, zzwVar));
    }

    @VisibleForTesting
    private zzub(String str, zzss zzssVar) {
        this.f9848g = str;
        this.f9850i = zzssVar;
        this.f9852k = new dj();
        zzbv.s().b(zzssVar);
    }

    @VisibleForTesting
    private final void n7() {
        if (this.f9851j != null) {
            return;
        }
        zzal zzalVarB = this.f9850i.b(this.f9848g);
        this.f9851j = zzalVarB;
        this.f9852k.a(zzalVarB);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void A() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.A();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean F() throws RemoteException {
        zzal zzalVar = this.f9851j;
        return zzalVar != null && zzalVar.F();
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void I(boolean z8) {
        this.f9849h = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void J0(zzkx zzkxVar) throws RemoteException {
        dj djVar = this.f9852k;
        djVar.f6570b = zzkxVar;
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            djVar.a(zzalVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void L1(zzabc zzabcVar, String str) throws RemoteException {
        zzane.i("setPlayStorePurchaseParams is deprecated and should not be called.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzkh L5() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String M0() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void M1(zzlu zzluVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean P6(zzjj zzjjVar) throws RemoteException {
        if (!zztw.i(zzjjVar).contains("gw")) {
            n7();
        }
        if (zztw.i(zzjjVar).contains("_skipMediation")) {
            n7();
        }
        if (zzjjVar.f9288p != null) {
            n7();
        }
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            return zzalVar.P6(zzjjVar);
        }
        zztw zztwVarS = zzbv.s();
        if (zztw.i(zzjjVar).contains("_ad")) {
            zztwVarS.h(zzjjVar, this.f9848g);
        }
        ij ijVarA = zztwVarS.a(zzjjVar, this.f9848g);
        if (ijVarA == null) {
            n7();
            zzua.a().e();
            return this.f9851j.P6(zzjjVar);
        }
        if (ijVarA.f6744e) {
            zzua.a().d();
        } else {
            ijVarA.a();
            zzua.a().e();
        }
        this.f9851j = ijVarA.f6740a;
        ijVarA.f6742c.b(this.f9852k);
        this.f9852k.a(this.f9851j);
        return ijVarA.f6745f;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void R5(zzlg zzlgVar) throws RemoteException {
        n7();
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.R5(zzlgVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void S6(zzaaw zzaawVar) throws RemoteException {
        zzane.i("setInAppPurchaseListener is deprecated and should not be called.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void T1(boolean z8) throws RemoteException {
        n7();
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.T1(z8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzla U4() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final IObjectWrapper V1() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            return zzalVar.V1();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void W6(zzla zzlaVar) throws RemoteException {
        dj djVar = this.f9852k;
        djVar.f6571c = zzlaVar;
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            djVar.a(zzalVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzjn Z0() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            return zzalVar.Z0();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void Z4(zzke zzkeVar) throws RemoteException {
        dj djVar = this.f9852k;
        djVar.f6573e = zzkeVar;
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            djVar.a(zzalVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void c6() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.c6();
        } else {
            zzane.i("Interstitial ad must be loaded before pingManualTrackingUrl().");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void destroy() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.destroy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f0(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f7(zzmu zzmuVar) {
        throw new IllegalStateException("getVideoController not implemented for interstitials");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String g() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            return zzalVar.g();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzlo getVideoController() {
        throw new IllegalStateException("getVideoController not implemented for interstitials");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void k2(zzkh zzkhVar) throws RemoteException {
        dj djVar = this.f9852k;
        djVar.f6569a = zzkhVar;
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            djVar.a(zzalVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String l0() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            return zzalVar.l0();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean n() throws RemoteException {
        zzal zzalVar = this.f9851j;
        return zzalVar != null && zzalVar.n();
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void pause() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.pause();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final Bundle q0() throws RemoteException {
        zzal zzalVar = this.f9851j;
        return zzalVar != null ? zzalVar.q0() : new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar == null) {
            zzane.i("Interstitial ad must be loaded before showInterstitial().");
        } else {
            zzalVar.I(this.f9849h);
            this.f9851j.showInterstitial();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void stopLoading() throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.stopLoading();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void v2(zzjn zzjnVar) throws RemoteException {
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            zzalVar.v2(zzjnVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y0(zzahe zzaheVar) {
        dj djVar = this.f9852k;
        djVar.f6574f = zzaheVar;
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            djVar.a(zzalVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y2(zzod zzodVar) throws RemoteException {
        dj djVar = this.f9852k;
        djVar.f6572d = zzodVar;
        zzal zzalVar = this.f9851j;
        if (zzalVar != null) {
            djVar.a(zzalVar);
        }
    }
}
