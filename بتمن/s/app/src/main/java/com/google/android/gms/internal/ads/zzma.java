package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.Correlator;
import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.ads.doubleclick.OnCustomRenderedAdLoadedListener;
import com.google.android.gms.ads.doubleclick.PublisherInterstitialAd;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzma {

    /* renamed from: a, reason: collision with root package name */
    private final zzxm f9402a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f9403b;

    /* renamed from: c, reason: collision with root package name */
    private final zzjm f9404c;

    /* renamed from: d, reason: collision with root package name */
    private AdListener f9405d;

    /* renamed from: e, reason: collision with root package name */
    private zzjd f9406e;

    /* renamed from: f, reason: collision with root package name */
    private zzks f9407f;

    /* renamed from: g, reason: collision with root package name */
    private String f9408g;

    /* renamed from: h, reason: collision with root package name */
    private com.google.android.gms.ads.reward.zza f9409h;

    /* renamed from: i, reason: collision with root package name */
    private AppEventListener f9410i;

    /* renamed from: j, reason: collision with root package name */
    private OnCustomRenderedAdLoadedListener f9411j;

    /* renamed from: k, reason: collision with root package name */
    private Correlator f9412k;

    /* renamed from: l, reason: collision with root package name */
    private RewardedVideoAdListener f9413l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f9414m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9415n;

    public zzma(Context context) {
        this(context, zzjm.f9314a, null);
    }

    @VisibleForTesting
    private zzma(Context context, zzjm zzjmVar, PublisherInterstitialAd publisherInterstitialAd) {
        this.f9402a = new zzxm();
        this.f9403b = context;
        this.f9404c = zzjmVar;
    }

    private final void j(String str) {
        if (this.f9407f != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63);
        sb.append("The ad unit ID must be set on InterstitialAd before ");
        sb.append(str);
        sb.append(" is called.");
        throw new IllegalStateException(sb.toString());
    }

    public final void a(AdListener adListener) {
        try {
            this.f9405d = adListener;
            zzks zzksVar = this.f9407f;
            if (zzksVar != null) {
                zzksVar.k2(adListener != null ? new zzjf(adListener) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void b(String str) {
        if (this.f9408g != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on InterstitialAd.");
        }
        this.f9408g = str;
    }

    public final void c(boolean z8) {
        try {
            this.f9415n = z8;
            zzks zzksVar = this.f9407f;
            if (zzksVar != null) {
                zzksVar.I(z8);
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void d(RewardedVideoAdListener rewardedVideoAdListener) {
        try {
            this.f9413l = rewardedVideoAdListener;
            zzks zzksVar = this.f9407f;
            if (zzksVar != null) {
                zzksVar.y0(rewardedVideoAdListener != null ? new zzahj(rewardedVideoAdListener) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void e() {
        try {
            j("show");
            this.f9407f.showInterstitial();
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void f(com.google.android.gms.ads.reward.zza zzaVar) {
        try {
            this.f9409h = zzaVar;
            zzks zzksVar = this.f9407f;
            if (zzksVar != null) {
                zzksVar.J0(zzaVar != null ? new zzji(zzaVar) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void g(zzjd zzjdVar) {
        try {
            this.f9406e = zzjdVar;
            zzks zzksVar = this.f9407f;
            if (zzksVar != null) {
                zzksVar.Z4(zzjdVar != null ? new zzje(zzjdVar) : null);
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void h(zzlw zzlwVar) {
        try {
            if (this.f9407f == null) {
                if (this.f9408g == null) {
                    j("loadAd");
                }
                zzjn zzjnVarC = this.f9414m ? zzjn.C() : new zzjn();
                zzjr zzjrVarC = zzkb.c();
                Context context = this.f9403b;
                zzks zzksVar = (zzks) zzjr.b(context, false, new kg(zzjrVarC, context, zzjnVarC, this.f9408g, this.f9402a));
                this.f9407f = zzksVar;
                if (this.f9405d != null) {
                    zzksVar.k2(new zzjf(this.f9405d));
                }
                if (this.f9406e != null) {
                    this.f9407f.Z4(new zzje(this.f9406e));
                }
                if (this.f9409h != null) {
                    this.f9407f.J0(new zzji(this.f9409h));
                }
                if (this.f9410i != null) {
                    this.f9407f.W6(new zzjp(this.f9410i));
                }
                if (this.f9411j != null) {
                    this.f9407f.y2(new zzog(this.f9411j));
                }
                Correlator correlator = this.f9412k;
                if (correlator != null) {
                    this.f9407f.R5(correlator.a());
                }
                if (this.f9413l != null) {
                    this.f9407f.y0(new zzahj(this.f9413l));
                }
                this.f9407f.I(this.f9415n);
            }
            if (this.f9407f.P6(zzjm.a(this.f9403b, zzlwVar))) {
                this.f9402a.p7(zzlwVar.n());
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
    }

    public final void i(boolean z8) {
        this.f9414m = true;
    }

    public final Bundle k() {
        try {
            zzks zzksVar = this.f9407f;
            if (zzksVar != null) {
                return zzksVar.q0();
            }
        } catch (RemoteException e8) {
            zzane.g("#008 Must be called on the main UI thread.", e8);
        }
        return new Bundle();
    }
}
