package com.google.android.gms.ads.internal;

import android.os.Bundle;
import com.google.android.gms.internal.ads.zzaef;
import com.google.android.gms.internal.ads.zzaeg;
import com.google.android.gms.internal.ads.zzaji;
import com.google.android.gms.internal.ads.zzano;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zznx;
import com.google.android.gms.internal.ads.zzpb;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class s implements Callable<zzpb> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f5157a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ JSONArray f5158b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f5159c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ zzaji f5160d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzbc f5161e;

    s(zzbc zzbcVar, int i8, JSONArray jSONArray, int i9, zzaji zzajiVar) {
        this.f5161e = zzbcVar;
        this.f5157a = i8;
        this.f5158b = jSONArray;
        this.f5159c = i9;
        this.f5160d = zzajiVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzpb call() throws Exception {
        if (this.f5157a >= this.f5158b.length()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(this.f5158b.get(this.f5157a));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ads", jSONArray);
        zzbc zzbcVar = this.f5161e;
        zzbw zzbwVar = zzbcVar.f5192l;
        zzbc zzbcVar2 = new zzbc(zzbwVar.f5313i, zzbcVar.f5198r, zzbwVar.f5319o, zzbwVar.f5312h, zzbcVar.f5334s, zzbwVar.f5315k, true);
        zzbc.V7(this.f5161e.f5192l, zzbcVar2.f5192l);
        zzbcVar2.e8();
        zzbcVar2.p7(this.f5161e.f5188h);
        zznx zznxVar = zzbcVar2.f5187g;
        int i8 = this.f5157a;
        zznxVar.f("num_ads_requested", String.valueOf(this.f5159c));
        zznxVar.f("ad_index", String.valueOf(i8));
        zzaef zzaefVar = this.f5160d.f7956a;
        String string = jSONObject.toString();
        Bundle bundle = zzaefVar.f7587i.f9281i != null ? new Bundle(zzaefVar.f7587i.f9281i) : new Bundle();
        bundle.putString("_ad", string);
        zzjj zzjjVar = zzaefVar.f7587i;
        zzbcVar2.M7(new zzaeg(zzaefVar.f7585h, new zzjj(zzjjVar.f9279g, zzjjVar.f9280h, bundle, zzjjVar.f9282j, zzjjVar.f9283k, zzjjVar.f9284l, zzjjVar.f9285m, zzjjVar.f9286n, zzjjVar.f9287o, zzjjVar.f9288p, zzjjVar.f9289q, zzjjVar.f9290r, zzjjVar.f9291s, zzjjVar.f9292t, zzjjVar.f9293u, zzjjVar.f9294v, zzjjVar.f9295w, zzjjVar.f9296x), zzaefVar.f7589j, zzaefVar.f7590k, zzaefVar.f7591l, zzaefVar.f7592m, zzaefVar.f7594o, zzaefVar.f7595p, zzaefVar.f7596q, zzaefVar.f7597r, zzaefVar.f7599t, zzaefVar.F, zzaefVar.f7600u, zzaefVar.f7601v, zzaefVar.f7602w, zzaefVar.f7603x, zzaefVar.f7604y, zzaefVar.f7605z, zzaefVar.A, zzaefVar.B, zzaefVar.C, zzaefVar.D, zzaefVar.E, zzaefVar.H, zzaefVar.I, zzaefVar.O, zzaefVar.J, zzaefVar.K, zzaefVar.L, zzaefVar.M, zzano.m(zzaefVar.N), zzaefVar.P, zzaefVar.Q, zzaefVar.R, zzaefVar.S, zzaefVar.T, zzaefVar.U, zzaefVar.V, zzaefVar.W, zzaefVar.f7577a0, zzano.m(zzaefVar.f7593n), zzaefVar.f7578b0, zzaefVar.f7579c0, zzaefVar.f7580d0, 1, zzaefVar.f7582f0, zzaefVar.f7584g0, zzaefVar.f7586h0, zzaefVar.f7588i0), zzbcVar2.f5187g);
        return zzbcVar2.g8().get();
    }
}
