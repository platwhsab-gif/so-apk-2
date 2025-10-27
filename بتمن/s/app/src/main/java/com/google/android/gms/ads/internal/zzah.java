package com.google.android.gms.ads.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzkh;
import com.google.android.gms.internal.ads.zzkl;
import com.google.android.gms.internal.ads.zzlg;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zzpl;
import com.google.android.gms.internal.ads.zzqw;
import com.google.android.gms.internal.ads.zzqz;
import com.google.android.gms.internal.ads.zzrc;
import com.google.android.gms.internal.ads.zzrf;
import com.google.android.gms.internal.ads.zzri;
import com.google.android.gms.internal.ads.zzrl;
import com.google.android.gms.internal.ads.zzxn;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzah extends zzkl {

    /* renamed from: g, reason: collision with root package name */
    private final Context f5208g;

    /* renamed from: h, reason: collision with root package name */
    private final zzkh f5209h;

    /* renamed from: i, reason: collision with root package name */
    private final zzxn f5210i;

    /* renamed from: j, reason: collision with root package name */
    private final zzqw f5211j;

    /* renamed from: k, reason: collision with root package name */
    private final zzrl f5212k;

    /* renamed from: l, reason: collision with root package name */
    private final zzqz f5213l;

    /* renamed from: m, reason: collision with root package name */
    private final zzri f5214m;

    /* renamed from: n, reason: collision with root package name */
    private final zzjn f5215n;

    /* renamed from: o, reason: collision with root package name */
    private final PublisherAdViewOptions f5216o;

    /* renamed from: p, reason: collision with root package name */
    private final m.g<String, zzrf> f5217p;

    /* renamed from: q, reason: collision with root package name */
    private final m.g<String, zzrc> f5218q;

    /* renamed from: r, reason: collision with root package name */
    private final zzpl f5219r;

    /* renamed from: t, reason: collision with root package name */
    private final zzlg f5221t;

    /* renamed from: u, reason: collision with root package name */
    private final String f5222u;

    /* renamed from: v, reason: collision with root package name */
    private final zzang f5223v;

    /* renamed from: w, reason: collision with root package name */
    private WeakReference<zzd> f5224w;

    /* renamed from: x, reason: collision with root package name */
    private final zzw f5225x;

    /* renamed from: y, reason: collision with root package name */
    private final Object f5226y = new Object();

    /* renamed from: s, reason: collision with root package name */
    private final List<String> f5220s = u7();

    zzah(Context context, String str, zzxn zzxnVar, zzang zzangVar, zzkh zzkhVar, zzqw zzqwVar, zzrl zzrlVar, zzqz zzqzVar, m.g<String, zzrf> gVar, m.g<String, zzrc> gVar2, zzpl zzplVar, zzlg zzlgVar, zzw zzwVar, zzri zzriVar, zzjn zzjnVar, PublisherAdViewOptions publisherAdViewOptions) {
        this.f5208g = context;
        this.f5222u = str;
        this.f5210i = zzxnVar;
        this.f5223v = zzangVar;
        this.f5209h = zzkhVar;
        this.f5213l = zzqzVar;
        this.f5211j = zzqwVar;
        this.f5212k = zzrlVar;
        this.f5217p = gVar;
        this.f5218q = gVar2;
        this.f5219r = zzplVar;
        this.f5221t = zzlgVar;
        this.f5225x = zzwVar;
        this.f5214m = zzriVar;
        this.f5215n = zzjnVar;
        this.f5216o = publisherAdViewOptions;
        zznk.a(context);
    }

    private static void m7(Runnable runnable) {
        zzakk.f8052h.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q7(zzjj zzjjVar, int i8) {
        if (!((Boolean) zzkb.g().c(zznk.f9482g3)).booleanValue() && this.f5212k != null) {
            w7(0);
            return;
        }
        Context context = this.f5208g;
        zzbc zzbcVar = new zzbc(context, this.f5225x, zzjn.y(context), this.f5222u, this.f5210i, this.f5223v);
        this.f5224w = new WeakReference<>(zzbcVar);
        zzqw zzqwVar = this.f5211j;
        Preconditions.f("setOnAppInstallAdLoadedListener must be called on the main UI thread.");
        zzbcVar.f5192l.f5328x = zzqwVar;
        zzrl zzrlVar = this.f5212k;
        Preconditions.f("setOnUnifiedNativeAdLoadedListener must be called on the main UI thread.");
        zzbcVar.f5192l.f5330z = zzrlVar;
        zzqz zzqzVar = this.f5213l;
        Preconditions.f("setOnContentAdLoadedListener must be called on the main UI thread.");
        zzbcVar.f5192l.f5329y = zzqzVar;
        m.g<String, zzrf> gVar = this.f5217p;
        Preconditions.f("setOnCustomTemplateAdLoadedListeners must be called on the main UI thread.");
        zzbcVar.f5192l.B = gVar;
        zzbcVar.k2(this.f5209h);
        m.g<String, zzrc> gVar2 = this.f5218q;
        Preconditions.f("setOnCustomClickListener must be called on the main UI thread.");
        zzbcVar.f5192l.A = gVar2;
        zzbcVar.d8(u7());
        zzpl zzplVar = this.f5219r;
        Preconditions.f("setNativeAdOptions must be called on the main UI thread.");
        zzbcVar.f5192l.C = zzplVar;
        zzbcVar.R5(this.f5221t);
        zzbcVar.o8(i8);
        zzbcVar.P6(zzjjVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s7() {
        return ((Boolean) zzkb.g().c(zznk.f9516m1)).booleanValue() && this.f5214m != null;
    }

    private final boolean t7() {
        if (this.f5211j != null || this.f5213l != null || this.f5212k != null) {
            return true;
        }
        m.g<String, zzrf> gVar = this.f5217p;
        return gVar != null && gVar.size() > 0;
    }

    private final List<String> u7() {
        ArrayList arrayList = new ArrayList();
        if (this.f5213l != null) {
            arrayList.add("1");
        }
        if (this.f5211j != null) {
            arrayList.add("2");
        }
        if (this.f5212k != null) {
            arrayList.add("6");
        }
        if (this.f5217p.size() > 0) {
            arrayList.add("3");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v7(zzjj zzjjVar) {
        if (!((Boolean) zzkb.g().c(zznk.f9482g3)).booleanValue() && this.f5212k != null) {
            w7(0);
            return;
        }
        zzq zzqVar = new zzq(this.f5208g, this.f5225x, this.f5215n, this.f5222u, this.f5210i, this.f5223v);
        this.f5224w = new WeakReference<>(zzqVar);
        zzri zzriVar = this.f5214m;
        Preconditions.f("setOnPublisherAdViewLoadedListener must be called on the main UI thread.");
        zzqVar.f5192l.F = zzriVar;
        PublisherAdViewOptions publisherAdViewOptions = this.f5216o;
        if (publisherAdViewOptions != null) {
            if (publisherAdViewOptions.t() != null) {
                zzqVar.W6(this.f5216o.t());
            }
            zzqVar.T1(this.f5216o.r());
        }
        zzqw zzqwVar = this.f5211j;
        Preconditions.f("setOnAppInstallAdLoadedListener must be called on the main UI thread.");
        zzqVar.f5192l.f5328x = zzqwVar;
        zzrl zzrlVar = this.f5212k;
        Preconditions.f("setOnUnifiedNativeAdLoadedListener must be called on the main UI thread.");
        zzqVar.f5192l.f5330z = zzrlVar;
        zzqz zzqzVar = this.f5213l;
        Preconditions.f("setOnContentAdLoadedListener must be called on the main UI thread.");
        zzqVar.f5192l.f5329y = zzqzVar;
        m.g<String, zzrf> gVar = this.f5217p;
        Preconditions.f("setOnCustomTemplateAdLoadedListeners must be called on the main UI thread.");
        zzqVar.f5192l.B = gVar;
        m.g<String, zzrc> gVar2 = this.f5218q;
        Preconditions.f("setOnCustomClickListener must be called on the main UI thread.");
        zzqVar.f5192l.A = gVar2;
        zzpl zzplVar = this.f5219r;
        Preconditions.f("setNativeAdOptions must be called on the main UI thread.");
        zzqVar.f5192l.C = zzplVar;
        zzqVar.Z7(u7());
        zzqVar.k2(this.f5209h);
        zzqVar.R5(this.f5221t);
        ArrayList arrayList = new ArrayList();
        if (t7()) {
            arrayList.add(1);
        }
        if (this.f5214m != null) {
            arrayList.add(2);
        }
        zzqVar.a8(arrayList);
        if (t7()) {
            zzjjVar.f9281i.putBoolean("ina", true);
        }
        if (this.f5214m != null) {
            zzjjVar.f9281i.putBoolean("iba", true);
        }
        zzqVar.P6(zzjjVar);
    }

    private final void w7(int i8) {
        zzkh zzkhVar = this.f5209h;
        if (zzkhVar != null) {
            try {
                zzkhVar.D0(0);
            } catch (RemoteException e8) {
                zzane.e("Failed calling onAdFailedToLoad.", e8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final String g() {
        synchronized (this.f5226y) {
            WeakReference<zzd> weakReference = this.f5224w;
            if (weakReference == null) {
                return null;
            }
            zzd zzdVar = weakReference.get();
            return zzdVar != null ? zzdVar.g() : null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final String l0() {
        synchronized (this.f5226y) {
            WeakReference<zzd> weakReference = this.f5224w;
            if (weakReference == null) {
                return null;
            }
            zzd zzdVar = weakReference.get();
            return zzdVar != null ? zzdVar.l0() : null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final boolean n() {
        synchronized (this.f5226y) {
            WeakReference<zzd> weakReference = this.f5224w;
            if (weakReference == null) {
                return false;
            }
            zzd zzdVar = weakReference.get();
            return zzdVar != null ? zzdVar.n() : false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final void o6(zzjj zzjjVar) {
        m7(new d(this, zzjjVar));
    }

    @Override // com.google.android.gms.internal.ads.zzkk
    public final void v3(zzjj zzjjVar, int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("Number of ads has to be more than 0");
        }
        m7(new e(this, zzjjVar, i8));
    }
}
