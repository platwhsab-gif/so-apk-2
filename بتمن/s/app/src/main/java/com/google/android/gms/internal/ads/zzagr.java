package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.ads.internal.zzbw;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzagr extends com.google.android.gms.ads.internal.zzd implements zzahu {

    /* renamed from: y, reason: collision with root package name */
    private static zzagr f7841y;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7842u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7843v;

    /* renamed from: w, reason: collision with root package name */
    @VisibleForTesting
    private final zzaix f7844w;

    /* renamed from: x, reason: collision with root package name */
    private final zzago f7845x;

    public zzagr(Context context, com.google.android.gms.ads.internal.zzw zzwVar, zzjn zzjnVar, zzxn zzxnVar, zzang zzangVar) {
        super(context, zzjnVar, null, zzxnVar, zzangVar, zzwVar);
        f7841y = this;
        this.f7844w = new zzaix(context, null);
        this.f7845x = new zzago(this.f5192l, this.f5334s, this, this, this);
    }

    private static zzaji U7(zzaji zzajiVar) {
        zzakb.l("Creating mediation ad response for non-mediated rewarded ad.");
        try {
            JSONObject jSONObjectE = zzafs.e(zzajiVar.f7957b);
            jSONObjectE.remove("impression_urls");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, zzajiVar.f7956a.f7590k);
            return new zzaji(zzajiVar.f7956a, zzajiVar.f7957b, new zzwy(Arrays.asList(new zzwx(jSONObjectE.toString(), null, Arrays.asList("com.google.ads.mediation.admob.AdMobAdapter"), null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), jSONObject.toString(), null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, null, null, null, Collections.emptyList(), null, -1L)), ((Long) zzkb.g().c(zznk.f9529o2)).longValue(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), false, "", -1L, 0, 1, null, 0, -1, -1L, false), zzajiVar.f7959d, zzajiVar.f7960e, zzajiVar.f7961f, zzajiVar.f7962g, zzajiVar.f7963h, zzajiVar.f7964i, null);
        } catch (JSONException e8) {
            zzane.d("Unable to generate ad state for non-mediated rewarded video.", e8);
            return new zzaji(zzajiVar.f7956a, zzajiVar.f7957b, null, zzajiVar.f7959d, 0, zzajiVar.f7961f, zzajiVar.f7962g, zzajiVar.f7963h, zzajiVar.f7964i, null);
        }
    }

    public static zzagr W7() {
        return f7841y;
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void A() {
        this.f7845x.d();
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void B() {
        this.f7845x.l();
        B7();
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void E() {
        x7();
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void G3(zzaig zzaigVar) {
        zzaig zzaigVarG = this.f7845x.g(zzaigVar);
        if (zzbv.C().z(this.f5192l.f5313i) && zzaigVarG != null) {
            zzbv.C().e(this.f5192l.f5313i, zzbv.C().i(this.f5192l.f5313i), this.f5192l.f5312h, zzaigVarG.f7887g, zzaigVarG.f7888h);
        }
        n7(zzaigVarG);
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void I(boolean z8) {
        Preconditions.f("setImmersiveMode must be called on the main UI thread.");
        this.f7843v = z8;
    }

    @Override // com.google.android.gms.ads.internal.zzd
    protected final boolean N7(zzjj zzjjVar, zzajh zzajhVar, boolean z8) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void S5() {
        i();
    }

    public final void S7(Context context) {
        this.f7845x.b(context);
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void U() {
        if (zzbv.C().z(this.f5192l.f5313i)) {
            this.f7844w.c(false);
        }
        w7();
    }

    public final zzaib V7(String str) {
        return this.f7845x.f(str);
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void X() {
        if (zzbv.C().z(this.f5192l.f5313i)) {
            this.f7844w.c(true);
        }
        L7(this.f5192l.f5320p, false);
        y7();
    }

    public final void X7() {
        Preconditions.f("showAd must be called on the main UI thread.");
        if (z4()) {
            this.f7845x.m(this.f7843v);
        } else {
            zzane.i("The reward video has not loaded.");
        }
    }

    @Override // com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void destroy() {
        this.f7845x.a();
        super.destroy();
    }

    public final void e6(zzahk zzahkVar) {
        Preconditions.f("loadAd must be called on the main UI thread.");
        if (TextUtils.isEmpty(zzahkVar.f7849h)) {
            zzane.i("Invalid ad unit id. Aborting.");
            zzakk.f8052h.post(new q1(this));
            return;
        }
        this.f7842u = false;
        zzbw zzbwVar = this.f5192l;
        String str = zzahkVar.f7849h;
        zzbwVar.f5312h = str;
        this.f7844w.a(str);
        super.P6(zzahkVar.f7848g);
    }

    @Override // com.google.android.gms.ads.internal.zza
    public final void o7(zzaji zzajiVar, zznx zznxVar) {
        if (zzajiVar.f7960e != -2) {
            zzakk.f8052h.post(new r1(this, zzajiVar));
            return;
        }
        zzbw zzbwVar = this.f5192l;
        zzbwVar.f5321q = zzajiVar;
        if (zzajiVar.f7958c == null) {
            zzbwVar.f5321q = U7(zzajiVar);
        }
        this.f7845x.j();
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza, com.google.android.gms.internal.ads.zzks
    public final void pause() {
        this.f7845x.c();
    }

    @Override // com.google.android.gms.ads.internal.zzd, com.google.android.gms.ads.internal.zza
    public final boolean r7(zzajh zzajhVar, zzajh zzajhVar2) {
        P7(zzajhVar2, false);
        return zzago.e(zzajhVar, zzajhVar2);
    }

    @Override // com.google.android.gms.ads.internal.zza
    protected final void w7() {
        this.f5192l.f5320p = null;
        super.w7();
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final void z() {
        this.f7845x.k();
        A7();
    }

    public final boolean z4() {
        Preconditions.f("isLoaded must be called on the main UI thread.");
        zzbw zzbwVar = this.f5192l;
        return zzbwVar.f5317m == null && zzbwVar.f5318n == null && zzbwVar.f5320p != null;
    }
}
