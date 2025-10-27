package com.google.android.gms.ads.internal;

import android.content.Context;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaej;
import com.google.android.gms.internal.ads.zzait;
import com.google.android.gms.internal.ads.zzaix;
import com.google.android.gms.internal.ads.zzajh;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzarg;
import com.google.android.gms.internal.ads.zzasi;
import com.google.android.gms.internal.ads.zzfp;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzlo;
import com.google.android.gms.internal.ads.zzwx;
import com.google.android.gms.internal.ads.zzxn;
import com.google.android.gms.internal.ads.zzxq;
import com.google.android.gms.internal.ads.zzxz;
import com.google.android.gms.internal.ads.zzyc;
import java.lang.ref.WeakReference;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzy extends zzi implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: v, reason: collision with root package name */
    private boolean f5348v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5349w;

    /* renamed from: x, reason: collision with root package name */
    private WeakReference<Object> f5350x;

    public zzy(Context context, zzjn zzjnVar, String str, zzxn zzxnVar, zzang zzangVar, zzw zzwVar) {
        super(context, zzjnVar, str, zzxnVar, zzangVar, zzwVar);
        this.f5350x = new WeakReference<>(null);
    }

    private final void W7(zzaqw zzaqwVar) {
        WebView webView;
        View view;
        if (V7() && (webView = zzaqwVar.getWebView()) != null && (view = zzaqwVar.getView()) != null && zzbv.v().d(this.f5192l.f5313i)) {
            zzang zzangVar = this.f5192l.f5315k;
            int i8 = zzangVar.f8153h;
            int i9 = zzangVar.f8154i;
            StringBuilder sb = new StringBuilder(23);
            sb.append(i8);
            sb.append(".");
            sb.append(i9);
            IObjectWrapper iObjectWrapperB = zzbv.v().b(sb.toString(), webView, "", "javascript", D7());
            this.f5197q = iObjectWrapperB;
            if (iObjectWrapperB != null) {
                zzbv.v().c(this.f5197q, view);
                zzbv.v().f(this.f5197q);
                this.f5349w = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean Y7(zzajh zzajhVar, zzajh zzajhVar2) {
        zzaqw zzaqwVar;
        if (zzajhVar2.f7944o) {
            View viewK = zzas.k(zzajhVar2);
            if (viewK == null) {
                zzane.i("Could not get mediation view");
                return false;
            }
            View nextView = this.f5192l.f5316l.getNextView();
            if (nextView != 0) {
                if (nextView instanceof zzaqw) {
                    ((zzaqw) nextView).destroy();
                }
                this.f5192l.f5316l.removeView(nextView);
            }
            if (!zzas.m(zzajhVar2)) {
                try {
                    if (zzbv.C().w(this.f5192l.f5313i)) {
                        zzfp zzfpVar = new zzfp(this.f5192l.f5313i, viewK);
                        zzbw zzbwVar = this.f5192l;
                        zzfpVar.d(new zzaix(zzbwVar.f5313i, zzbwVar.f5312h));
                    }
                    zzjn zzjnVar = zzajhVar2.f7952w;
                    if (zzjnVar != null) {
                        this.f5192l.f5316l.setMinimumWidth(zzjnVar.f9320l);
                        this.f5192l.f5316l.setMinimumHeight(zzajhVar2.f7952w.f9317i);
                    }
                    H7(viewK);
                } catch (Exception e8) {
                    zzbv.j().g(e8, "BannerAdManager.swapViews");
                    zzane.e("Could not add mediation view to view hierarchy.", e8);
                    return false;
                }
            }
        } else {
            zzjn zzjnVar2 = zzajhVar2.f7952w;
            if (zzjnVar2 != null && (zzaqwVar = zzajhVar2.f7931b) != null) {
                zzaqwVar.a1(zzasi.b(zzjnVar2));
                this.f5192l.f5316l.removeAllViews();
                this.f5192l.f5316l.setMinimumWidth(zzajhVar2.f7952w.f9320l);
                this.f5192l.f5316l.setMinimumHeight(zzajhVar2.f7952w.f9317i);
                H7(zzajhVar2.f7931b.getView());
            }
        }
        if (this.f5192l.f5316l.getChildCount() > 1) {
            this.f5192l.f5316l.showNext();
        }
        if (zzajhVar != null) {
            View nextView2 = this.f5192l.f5316l.getNextView();
            if (nextView2 instanceof zzaqw) {
                ((zzaqw) nextView2).destroy();
            } else if (nextView2 != 0) {
                this.f5192l.f5316l.removeView(nextView2);
            }
            this.f5192l.e();
        }
        this.f5192l.f5316l.setVisibility(0);
        return true;
    }

    @Override // com.google.android.gms.ads.internal.zzd
    protected final void L7(zzajh zzajhVar, boolean z8) {
        if (V7()) {
            zzaqw zzaqwVar = zzajhVar != null ? zzajhVar.f7931b : null;
            if (zzaqwVar != null) {
                if (!this.f5349w) {
                    W7(zzaqwVar);
                }
                if (this.f5197q != null) {
                    zzaqwVar.d("onSdkImpression", new m.a());
                }
            }
        }
        super.L7(zzajhVar, z8);
        if (zzas.m(zzajhVar)) {
            zzac zzacVar = new zzac(this);
            if (zzajhVar == null || !zzas.m(zzajhVar)) {
                return;
            }
            zzaqw zzaqwVar2 = zzajhVar.f7931b;
            View view = zzaqwVar2 != null ? zzaqwVar2.getView() : null;
            if (view == null) {
                zzane.i("AdWebView is null");
                return;
            }
            try {
                zzwx zzwxVar = zzajhVar.f7945p;
                List<String> list = zzwxVar != null ? zzwxVar.f9914r : null;
                if (list != null && !list.isEmpty()) {
                    zzxq zzxqVar = zzajhVar.f7946q;
                    zzxz zzxzVarH4 = zzxqVar != null ? zzxqVar.H4() : null;
                    zzxq zzxqVar2 = zzajhVar.f7946q;
                    zzyc zzycVarU5 = zzxqVar2 != null ? zzxqVar2.u5() : null;
                    if (list.contains("2") && zzxzVarH4 != null) {
                        zzxzVarH4.M(ObjectWrapper.Z(view));
                        if (!zzxzVarH4.G()) {
                            zzxzVarH4.e();
                        }
                        zzaqwVar2.T("/nativeExpressViewClicked", zzas.a(zzxzVarH4, null, zzacVar));
                        return;
                    }
                    if (!list.contains("1") || zzycVarU5 == null) {
                        zzane.i("No matching template id and mapper");
                        return;
                    }
                    zzycVarU5.M(ObjectWrapper.Z(view));
                    if (!zzycVarU5.G()) {
                        zzycVarU5.e();
                    }
                    zzaqwVar2.T("/nativeExpressViewClicked", zzas.a(null, zzycVarU5, zzacVar));
                    return;
                }
                zzane.i("No template ids present in mediation response");
            } catch (RemoteException e8) {
                zzane.e("Error occurred while recording impression and registering for clicks", e8);
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final boolean P6(zzjj zzjjVar) {
        zzjj zzjjVar2 = zzjjVar;
        if (zzjjVar2.f9286n != this.f5348v) {
            zzjjVar2 = new zzjj(zzjjVar2.f9279g, zzjjVar2.f9280h, zzjjVar2.f9281i, zzjjVar2.f9282j, zzjjVar2.f9283k, zzjjVar2.f9284l, zzjjVar2.f9285m, zzjjVar2.f9286n || this.f5348v, zzjjVar2.f9287o, zzjjVar2.f9288p, zzjjVar2.f9289q, zzjjVar2.f9290r, zzjjVar2.f9291s, zzjjVar2.f9292t, zzjjVar2.f9293u, zzjjVar2.f9294v, zzjjVar2.f9295w, zzjjVar2.f9296x);
        }
        return super.P6(zzjjVar2);
    }

    @Override // com.google.android.gms.ads.internal.zzd
    protected final boolean R7() {
        boolean z8;
        zzbx zzbxVar;
        zzbv.f();
        if (zzakk.d0(this.f5192l.f5313i, "android.permission.INTERNET")) {
            z8 = true;
        } else {
            zzamu zzamuVarB = zzkb.b();
            zzbw zzbwVar = this.f5192l;
            zzamuVarB.h(zzbwVar.f5316l, zzbwVar.f5319o, "Missing internet permission in AndroidManifest.xml.", "Missing internet permission in AndroidManifest.xml. You must have the following declaration: <uses-permission android:name=\"android.permission.INTERNET\" />");
            z8 = false;
        }
        zzbv.f();
        if (!zzakk.y(this.f5192l.f5313i)) {
            zzamu zzamuVarB2 = zzkb.b();
            zzbw zzbwVar2 = this.f5192l;
            zzamuVarB2.h(zzbwVar2.f5316l, zzbwVar2.f5319o, "Missing AdActivity with android:configChanges in AndroidManifest.xml.", "Missing AdActivity with android:configChanges in AndroidManifest.xml. You must have the following declaration within the <application> element: <activity android:name=\"com.google.android.gms.ads.AdActivity\" android:configChanges=\"keyboard|keyboardHidden|orientation|screenLayout|uiMode|screenSize|smallestScreenSize\" />");
            z8 = false;
        }
        if (!z8 && (zzbxVar = this.f5192l.f5316l) != null) {
            zzbxVar.setVisibility(0);
        }
        return z8;
    }

    @Override // com.google.android.gms.ads.internal.zzi
    protected final zzaqw S7(zzaji zzajiVar, zzx zzxVar, zzait zzaitVar) throws zzarg {
        AdSize adSizeF;
        zzbw zzbwVar = this.f5192l;
        zzjn zzjnVar = zzbwVar.f5319o;
        if (zzjnVar.f9321m == null && zzjnVar.f9323o) {
            zzaej zzaejVar = zzajiVar.f7957b;
            if (!zzaejVar.H) {
                String str = zzaejVar.f7650t;
                if (str != null) {
                    String[] strArrSplit = str.split("[xX]");
                    strArrSplit[0] = strArrSplit[0].trim();
                    strArrSplit[1] = strArrSplit[1].trim();
                    adSizeF = new AdSize(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
                } else {
                    adSizeF = zzjnVar.F();
                }
                zzjnVar = new zzjn(this.f5192l.f5313i, adSizeF);
            }
            zzbwVar.f5319o = zzjnVar;
        }
        return super.S7(zzajiVar, zzxVar, zzaitVar);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void T1(boolean z8) {
        Preconditions.f("setManualImpressionsEnabled must be called from the main thread.");
        this.f5348v = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzaam
    public final void W4() {
        this.f5191k.g();
    }

    @VisibleForTesting
    final void X7(zzajh zzajhVar) {
        if (zzajhVar == null || zzajhVar.f7943n || this.f5192l.f5316l == null) {
            return;
        }
        zzakk zzakkVarF = zzbv.f();
        zzbw zzbwVar = this.f5192l;
        if (zzakkVarF.u(zzbwVar.f5316l, zzbwVar.f5313i) && this.f5192l.f5316l.getGlobalVisibleRect(new Rect(), null)) {
            zzaqw zzaqwVar = zzajhVar.f7931b;
            if (zzaqwVar != null && zzaqwVar.y4() != null) {
                zzajhVar.f7931b.y4().g(null);
            }
            L7(zzajhVar, false);
            zzajhVar.f7943n = true;
        }
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final zzlo getVideoController() {
        zzaqw zzaqwVar;
        Preconditions.f("getVideoController must be called from the main thread.");
        zzajh zzajhVar = this.f5192l.f5320p;
        if (zzajhVar == null || (zzaqwVar = zzajhVar.f7931b) == null) {
            return null;
        }
        return zzaqwVar.r0();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        X7(this.f5192l.f5320p);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        X7(this.f5192l.f5320p);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    @Override // com.google.android.gms.ads.internal.zzi, com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean r7(com.google.android.gms.internal.ads.zzajh r5, final com.google.android.gms.internal.ads.zzajh r6) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.zzy.r7(com.google.android.gms.internal.ads.zzajh, com.google.android.gms.internal.ads.zzajh):boolean");
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() {
        throw new IllegalStateException("Interstitial is NOT supported by BannerAdManager.");
    }

    @Override // com.google.android.gms.ads.internal.zzi, com.google.android.gms.ads.internal.zza
    protected final void z7() {
        zzajh zzajhVar = this.f5192l.f5320p;
        zzaqw zzaqwVar = zzajhVar != null ? zzajhVar.f7931b : null;
        if (!this.f5349w && zzaqwVar != null) {
            W7(zzaqwVar);
        }
        super.z7();
    }
}
