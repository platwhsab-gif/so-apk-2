package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.internal.zzaq;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaal;
import com.google.android.gms.internal.ads.zzaaq;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzakq;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import com.google.android.gms.internal.ads.zzjd;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.Collections;

@zzadh
/* loaded from: classes.dex */
public class zzd extends zzaaq implements zzw {

    @VisibleForTesting
    private static final int A = Color.argb(0, 0, 0, 0);

    /* renamed from: g, reason: collision with root package name */
    protected final Activity f5115g;

    /* renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    AdOverlayInfoParcel f5116h;

    /* renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    zzaqw f5117i;

    /* renamed from: j, reason: collision with root package name */
    @VisibleForTesting
    private zzi f5118j;

    /* renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    private zzo f5119k;

    /* renamed from: m, reason: collision with root package name */
    @VisibleForTesting
    private FrameLayout f5121m;

    /* renamed from: n, reason: collision with root package name */
    @VisibleForTesting
    private WebChromeClient.CustomViewCallback f5122n;

    /* renamed from: q, reason: collision with root package name */
    @VisibleForTesting
    private d f5125q;

    /* renamed from: u, reason: collision with root package name */
    private Runnable f5129u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f5130v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5131w;

    /* renamed from: l, reason: collision with root package name */
    @VisibleForTesting
    private boolean f5120l = false;

    /* renamed from: o, reason: collision with root package name */
    @VisibleForTesting
    private boolean f5123o = false;

    /* renamed from: p, reason: collision with root package name */
    @VisibleForTesting
    private boolean f5124p = false;

    /* renamed from: r, reason: collision with root package name */
    @VisibleForTesting
    private boolean f5126r = false;

    /* renamed from: s, reason: collision with root package name */
    @VisibleForTesting
    int f5127s = 0;

    /* renamed from: t, reason: collision with root package name */
    private final Object f5128t = new Object();

    /* renamed from: x, reason: collision with root package name */
    private boolean f5132x = false;

    /* renamed from: y, reason: collision with root package name */
    private boolean f5133y = false;

    /* renamed from: z, reason: collision with root package name */
    private boolean f5134z = true;

    public zzd(Activity activity) {
        this.f5115g = activity;
    }

    private final void S1() {
        this.f5117i.S1();
    }

    private final void s7() {
        if (!this.f5115g.isFinishing() || this.f5132x) {
            return;
        }
        this.f5132x = true;
        zzaqw zzaqwVar = this.f5117i;
        if (zzaqwVar != null) {
            zzaqwVar.K5(this.f5127s);
            synchronized (this.f5128t) {
                if (!this.f5130v && this.f5117i.z5()) {
                    b bVar = new b(this);
                    this.f5129u = bVar;
                    zzakk.f8052h.postDelayed(bVar, ((Long) zzkb.g().c(zznk.f9540q1)).longValue());
                    return;
                }
            }
        }
        t7();
    }

    private final void x7(boolean z8) {
        int iIntValue = ((Integer) zzkb.g().c(zznk.f9525n4)).intValue();
        g gVar = new g();
        gVar.f5106e = 50;
        gVar.f5102a = z8 ? iIntValue : 0;
        gVar.f5103b = z8 ? 0 : iIntValue;
        gVar.f5104c = 0;
        gVar.f5105d = iIntValue;
        this.f5119k = new zzo(this.f5115g, gVar, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(z8 ? 11 : 9);
        p7(z8, this.f5116h.f5085m);
        this.f5125q.addView(this.f5119k, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void y7(boolean r18) throws com.google.android.gms.ads.internal.overlay.c {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.overlay.zzd.y7(boolean):void");
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final boolean E4() {
        this.f5127s = 0;
        zzaqw zzaqwVar = this.f5117i;
        if (zzaqwVar == null) {
            return true;
        }
        boolean zU6 = zzaqwVar.U6();
        if (!zU6) {
            this.f5117i.d("onbackblocked", Collections.emptyMap());
        }
        return zU6;
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void H(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f5123o);
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void J5() {
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void Q() {
        if (((Boolean) zzkb.g().c(zznk.f9519m4)).booleanValue() && this.f5117i != null && (!this.f5115g.isFinishing() || this.f5118j == null)) {
            zzbv.h();
            zzakq.o(this.f5117i);
        }
        s7();
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void U1() {
        this.f5131w = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void W1(IObjectWrapper iObjectWrapper) {
        if (((Boolean) zzkb.g().c(zznk.f9513l4)).booleanValue() && PlatformVersion.k()) {
            Configuration configuration = (Configuration) ObjectWrapper.T(iObjectWrapper);
            zzbv.f();
            if (zzakk.t(this.f5115g, configuration)) {
                this.f5115g.getWindow().addFlags(1024);
                this.f5115g.getWindow().clearFlags(2048);
            } else {
                this.f5115g.getWindow().addFlags(2048);
                this.f5115g.getWindow().clearFlags(1024);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public void d7(Bundle bundle) {
        zzjd zzjdVar;
        this.f5115g.requestWindowFeature(1);
        this.f5123o = bundle != null ? bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false) : false;
        try {
            AdOverlayInfoParcel adOverlayInfoParcelT = AdOverlayInfoParcel.t(this.f5115g.getIntent());
            this.f5116h = adOverlayInfoParcelT;
            if (adOverlayInfoParcelT == null) {
                throw new c("Could not get info for ad overlay.");
            }
            if (adOverlayInfoParcelT.f5091s.f8154i > 7500000) {
                this.f5127s = 3;
            }
            if (this.f5115g.getIntent() != null) {
                this.f5134z = this.f5115g.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            zzaq zzaqVar = this.f5116h.f5093u;
            if (zzaqVar != null) {
                this.f5124p = zzaqVar.f5248g;
            } else {
                this.f5124p = false;
            }
            if (((Boolean) zzkb.g().c(zznk.G2)).booleanValue() && this.f5124p && this.f5116h.f5093u.f5253l != -1) {
                new e(this, null).i();
            }
            if (bundle == null) {
                zzn zznVar = this.f5116h.f5081i;
                if (zznVar != null && this.f5134z) {
                    zznVar.i3();
                }
                AdOverlayInfoParcel adOverlayInfoParcel = this.f5116h;
                if (adOverlayInfoParcel.f5089q != 1 && (zzjdVar = adOverlayInfoParcel.f5080h) != null) {
                    zzjdVar.i();
                }
            }
            Activity activity = this.f5115g;
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f5116h;
            d dVar = new d(activity, adOverlayInfoParcel2.f5092t, adOverlayInfoParcel2.f5091s.f8152g);
            this.f5125q = dVar;
            dVar.setId(1000);
            AdOverlayInfoParcel adOverlayInfoParcel3 = this.f5116h;
            int i8 = adOverlayInfoParcel3.f5089q;
            if (i8 == 1) {
                y7(false);
                return;
            }
            if (i8 == 2) {
                this.f5118j = new zzi(adOverlayInfoParcel3.f5082j);
                y7(false);
            } else {
                if (i8 != 3) {
                    throw new c("Could not determine ad overlay type.");
                }
                y7(true);
            }
        } catch (c e8) {
            zzane.i(e8.getMessage());
            this.f5127s = 3;
            this.f5115g.finish();
        }
    }

    public final void n7() {
        this.f5127s = 2;
        this.f5115g.finish();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzw
    public final void o5() {
        this.f5127s = 1;
        this.f5115g.finish();
    }

    public final void o7(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        FrameLayout frameLayout = new FrameLayout(this.f5115g);
        this.f5121m = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.f5121m.addView(view, -1, -1);
        this.f5115g.setContentView(this.f5121m);
        this.f5131w = true;
        this.f5122n = customViewCallback;
        this.f5120l = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onDestroy() {
        zzaqw zzaqwVar = this.f5117i;
        if (zzaqwVar != null) {
            this.f5125q.removeView(zzaqwVar.getView());
        }
        s7();
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onPause() {
        q7();
        zzn zznVar = this.f5116h.f5081i;
        if (zznVar != null) {
            zznVar.onPause();
        }
        if (!((Boolean) zzkb.g().c(zznk.f9519m4)).booleanValue() && this.f5117i != null && (!this.f5115g.isFinishing() || this.f5118j == null)) {
            zzbv.h();
            zzakq.o(this.f5117i);
        }
        s7();
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onResume() {
        zzn zznVar = this.f5116h.f5081i;
        if (zznVar != null) {
            zznVar.onResume();
        }
        if (((Boolean) zzkb.g().c(zznk.f9519m4)).booleanValue()) {
            return;
        }
        zzaqw zzaqwVar = this.f5117i;
        if (zzaqwVar == null || zzaqwVar.q5()) {
            zzane.i("The webview does not exist. Ignoring action.");
        } else {
            zzbv.h();
            zzakq.p(this.f5117i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void onStart() {
        if (((Boolean) zzkb.g().c(zznk.f9519m4)).booleanValue()) {
            zzaqw zzaqwVar = this.f5117i;
            if (zzaqwVar == null || zzaqwVar.q5()) {
                zzane.i("The webview does not exist. Ignoring action.");
            } else {
                zzbv.h();
                zzakq.p(this.f5117i);
            }
        }
    }

    public final void p7(boolean z8, boolean z9) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzaq zzaqVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        zzaq zzaqVar2;
        boolean z10 = true;
        boolean z11 = ((Boolean) zzkb.g().c(zznk.f9552s1)).booleanValue() && (adOverlayInfoParcel2 = this.f5116h) != null && (zzaqVar2 = adOverlayInfoParcel2.f5093u) != null && zzaqVar2.f5255n;
        boolean z12 = ((Boolean) zzkb.g().c(zznk.f9558t1)).booleanValue() && (adOverlayInfoParcel = this.f5116h) != null && (zzaqVar = adOverlayInfoParcel.f5093u) != null && zzaqVar.f5256o;
        if (z8 && z9 && z11 && !z12) {
            new zzaal(this.f5117i, "useCustomClose").c("Custom close has been disabled for interstitial ads in this ad slot.");
        }
        zzo zzoVar = this.f5119k;
        if (zzoVar != null) {
            if (!z12 && (!z9 || z11)) {
                z10 = false;
            }
            zzoVar.a(z10);
        }
    }

    public final void q7() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f5116h;
        if (adOverlayInfoParcel != null && this.f5120l) {
            setRequestedOrientation(adOverlayInfoParcel.f5088p);
        }
        if (this.f5121m != null) {
            this.f5115g.setContentView(this.f5125q);
            this.f5131w = true;
            this.f5121m.removeAllViews();
            this.f5121m = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f5122n;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.f5122n = null;
        }
        this.f5120l = false;
    }

    public final void r7() {
        this.f5125q.removeView(this.f5119k);
        x7(true);
    }

    public final void setRequestedOrientation(int i8) {
        if (this.f5115g.getApplicationInfo().targetSdkVersion >= ((Integer) zzkb.g().c(zznk.S4)).intValue()) {
            if (this.f5115g.getApplicationInfo().targetSdkVersion <= ((Integer) zzkb.g().c(zznk.T4)).intValue()) {
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= ((Integer) zzkb.g().c(zznk.U4)).intValue()) {
                    if (i9 <= ((Integer) zzkb.g().c(zznk.V4)).intValue()) {
                        return;
                    }
                }
            }
        }
        this.f5115g.setRequestedOrientation(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void t6() {
        this.f5127s = 0;
    }

    @VisibleForTesting
    final void t7() {
        zzn zznVar;
        if (this.f5133y) {
            return;
        }
        this.f5133y = true;
        zzaqw zzaqwVar = this.f5117i;
        if (zzaqwVar != null) {
            this.f5125q.removeView(zzaqwVar.getView());
            zzi zziVar = this.f5118j;
            if (zziVar != null) {
                this.f5117i.j5(zziVar.f5138d);
                this.f5117i.t5(false);
                ViewGroup viewGroup = this.f5118j.f5137c;
                View view = this.f5117i.getView();
                zzi zziVar2 = this.f5118j;
                viewGroup.addView(view, zziVar2.f5135a, zziVar2.f5136b);
                this.f5118j = null;
            } else if (this.f5115g.getApplicationContext() != null) {
                this.f5117i.j5(this.f5115g.getApplicationContext());
            }
            this.f5117i = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f5116h;
        if (adOverlayInfoParcel == null || (zznVar = adOverlayInfoParcel.f5081i) == null) {
            return;
        }
        zznVar.y5();
    }

    public final void u7() {
        if (this.f5126r) {
            this.f5126r = false;
            S1();
        }
    }

    public final void v7() {
        this.f5125q.f5098h = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaap
    public final void w(int i8, int i9, Intent intent) {
    }

    public final void w7() {
        synchronized (this.f5128t) {
            this.f5130v = true;
            Runnable runnable = this.f5129u;
            if (runnable != null) {
                Handler handler = zzakk.f8052h;
                handler.removeCallbacks(runnable);
                handler.post(this.f5129u);
            }
        }
    }
}
