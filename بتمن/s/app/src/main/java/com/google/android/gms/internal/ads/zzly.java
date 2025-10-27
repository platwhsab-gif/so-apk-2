package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.Correlator;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.ads.doubleclick.OnCustomRenderedAdLoadedListener;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.atomic.AtomicBoolean;

@zzadh
/* loaded from: classes.dex */
public final class zzly {

    /* renamed from: a, reason: collision with root package name */
    private final zzxm f9385a;

    /* renamed from: b, reason: collision with root package name */
    private final zzjm f9386b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f9387c;

    /* renamed from: d, reason: collision with root package name */
    private final VideoController f9388d;

    /* renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private final zzkd f9389e;

    /* renamed from: f, reason: collision with root package name */
    private zzjd f9390f;

    /* renamed from: g, reason: collision with root package name */
    private AdListener f9391g;

    /* renamed from: h, reason: collision with root package name */
    private AdSize[] f9392h;

    /* renamed from: i, reason: collision with root package name */
    private AppEventListener f9393i;

    /* renamed from: j, reason: collision with root package name */
    private Correlator f9394j;

    /* renamed from: k, reason: collision with root package name */
    private zzks f9395k;

    /* renamed from: l, reason: collision with root package name */
    private OnCustomRenderedAdLoadedListener f9396l;

    /* renamed from: m, reason: collision with root package name */
    private VideoOptions f9397m;

    /* renamed from: n, reason: collision with root package name */
    private String f9398n;

    /* renamed from: o, reason: collision with root package name */
    private ViewGroup f9399o;

    /* renamed from: p, reason: collision with root package name */
    private int f9400p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9401q;

    public zzly(ViewGroup viewGroup) {
        this(viewGroup, null, false, zzjm.f9314a, 0);
    }

    public zzly(ViewGroup viewGroup, int i8) {
        this(viewGroup, null, false, zzjm.f9314a, i8);
    }

    @VisibleForTesting
    private zzly(ViewGroup viewGroup, AttributeSet attributeSet, boolean z8, zzjm zzjmVar, int i8) {
        this(viewGroup, attributeSet, z8, zzjmVar, null, i8);
    }

    @VisibleForTesting
    private zzly(ViewGroup viewGroup, AttributeSet attributeSet, boolean z8, zzjm zzjmVar, zzks zzksVar, int i8) {
        this.f9385a = new zzxm();
        this.f9388d = new VideoController();
        this.f9389e = new og(this);
        this.f9399o = viewGroup;
        this.f9386b = zzjmVar;
        this.f9395k = null;
        this.f9387c = new AtomicBoolean(false);
        this.f9400p = i8;
        if (attributeSet != null) {
            Context context = viewGroup.getContext();
            try {
                zzjq zzjqVar = new zzjq(context, attributeSet);
                this.f9392h = zzjqVar.c(z8);
                this.f9398n = zzjqVar.a();
                if (viewGroup.isInEditMode()) {
                    zzamu zzamuVarB = zzkb.b();
                    AdSize adSize = this.f9392h[0];
                    int i9 = this.f9400p;
                    zzjn zzjnVar = new zzjn(context, adSize);
                    zzjnVar.f9324p = B(i9);
                    zzamuVarB.f(viewGroup, zzjnVar, "Ads by Google");
                }
            } catch (IllegalArgumentException e8) {
                zzkb.b().h(viewGroup, new zzjn(context, AdSize.f4888d), e8.getMessage(), e8.getMessage());
            }
        }
    }

    private static boolean B(int i8) {
        return i8 == 1;
    }

    private static zzjn v(Context context, AdSize[] adSizeArr, int i8) {
        zzjn zzjnVar = new zzjn(context, adSizeArr);
        zzjnVar.f9324p = B(i8);
        return zzjnVar;
    }

    public final zzlo A() {
        zzks zzksVar = this.f9395k;
        if (zzksVar == null) {
            return null;
        }
        try {
            return zzksVar.getVideoController();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            return null;
        }
    }

    public final void a() {
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.destroy();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final AdListener b() {
        return this.f9391g;
    }

    public final AdSize c() {
        zzjn zzjnVarZ0;
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null && (zzjnVarZ0 = zzksVar.Z0()) != null) {
                return zzjnVarZ0.F();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
        AdSize[] adSizeArr = this.f9392h;
        if (adSizeArr != null) {
            return adSizeArr[0];
        }
        return null;
    }

    public final AdSize[] d() {
        return this.f9392h;
    }

    public final String e() {
        zzks zzksVar;
        if (this.f9398n == null && (zzksVar = this.f9395k) != null) {
            try {
                this.f9398n = zzksVar.M0();
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
        return this.f9398n;
    }

    public final AppEventListener f() {
        return this.f9393i;
    }

    public final String g() {
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                return zzksVar.l0();
            }
            return null;
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            return null;
        }
    }

    public final OnCustomRenderedAdLoadedListener h() {
        return this.f9396l;
    }

    public final VideoController i() {
        return this.f9388d;
    }

    public final VideoOptions j() {
        return this.f9397m;
    }

    public final void k() {
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.pause();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void l() {
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.A();
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void m(AdListener adListener) {
        this.f9391g = adListener;
        this.f9389e.n(adListener);
    }

    public final void n(AdSize... adSizeArr) {
        if (this.f9392h != null) {
            throw new IllegalStateException("The ad size can only be set once on AdView.");
        }
        y(adSizeArr);
    }

    public final void o(String str) {
        if (this.f9398n != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
        }
        this.f9398n = str;
    }

    public final void p(AppEventListener appEventListener) {
        try {
            this.f9393i = appEventListener;
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.W6(appEventListener != null ? new zzjp(appEventListener) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void q(Correlator correlator) {
        this.f9394j = correlator;
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.R5(correlator == null ? null : correlator.a());
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void r(boolean z8) {
        this.f9401q = z8;
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.T1(z8);
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void s(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.f9396l = onCustomRenderedAdLoadedListener;
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.y2(onCustomRenderedAdLoadedListener != null ? new zzog(onCustomRenderedAdLoadedListener) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void t(VideoOptions videoOptions) {
        this.f9397m = videoOptions;
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.f7(videoOptions == null ? null : new zzmu(videoOptions));
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void w(zzjd zzjdVar) {
        try {
            this.f9390f = zzjdVar;
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.Z4(zzjdVar != null ? new zzje(zzjdVar) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void x(zzlw zzlwVar) {
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar == null) {
                if ((this.f9392h == null || this.f9398n == null) && zzksVar == null) {
                    throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                }
                Context context = this.f9399o.getContext();
                zzjn zzjnVarV = v(context, this.f9392h, this.f9400p);
                zzks zzksVar2 = (zzks) ("search_v2".equals(zzjnVarV.f9315g) ? zzjr.b(context, false, new jg(zzkb.c(), context, zzjnVarV, this.f9398n)) : zzjr.b(context, false, new ig(zzkb.c(), context, zzjnVarV, this.f9398n, this.f9385a)));
                this.f9395k = zzksVar2;
                zzksVar2.k2(new zzjf(this.f9389e));
                if (this.f9390f != null) {
                    this.f9395k.Z4(new zzje(this.f9390f));
                }
                if (this.f9393i != null) {
                    this.f9395k.W6(new zzjp(this.f9393i));
                }
                if (this.f9396l != null) {
                    this.f9395k.y2(new zzog(this.f9396l));
                }
                Correlator correlator = this.f9394j;
                if (correlator != null) {
                    this.f9395k.R5(correlator.a());
                }
                if (this.f9397m != null) {
                    this.f9395k.f7(new zzmu(this.f9397m));
                }
                this.f9395k.T1(this.f9401q);
                try {
                    IObjectWrapper iObjectWrapperV1 = this.f9395k.V1();
                    if (iObjectWrapperV1 != null) {
                        this.f9399o.addView((View) ObjectWrapper.T(iObjectWrapperV1));
                    }
                } catch (RemoteException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                }
            }
            if (this.f9395k.P6(zzjm.a(this.f9399o.getContext(), zzlwVar))) {
                this.f9385a.p7(zzlwVar.n());
            }
        } catch (RemoteException e9) {
            zzane.g("#007 Could not call remote method.", e9);
        }
    }

    public final void y(AdSize... adSizeArr) {
        this.f9392h = adSizeArr;
        try {
            zzks zzksVar = this.f9395k;
            if (zzksVar != null) {
                zzksVar.v2(v(this.f9399o.getContext(), this.f9392h, this.f9400p));
            }
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
        this.f9399o.requestLayout();
    }

    public final boolean z(zzks zzksVar) {
        if (zzksVar == null) {
            return false;
        }
        try {
            IObjectWrapper iObjectWrapperV1 = zzksVar.V1();
            if (iObjectWrapperV1 == null || ((View) ObjectWrapper.T(iObjectWrapperV1)).getParent() != null) {
                return false;
            }
            this.f9399o.addView((View) ObjectWrapper.T(iObjectWrapperV1));
            this.f9395k = zzksVar;
            return true;
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
            return false;
        }
    }
}
