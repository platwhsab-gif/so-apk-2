package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaaw;
import com.google.android.gms.internal.ads.zzabc;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzahe;
import com.google.android.gms.internal.ads.zzaki;
import com.google.android.gms.internal.ads.zzamu;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzci;
import com.google.android.gms.internal.ads.zzcj;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzke;
import com.google.android.gms.internal.ads.zzkh;
import com.google.android.gms.internal.ads.zzkt;
import com.google.android.gms.internal.ads.zzkx;
import com.google.android.gms.internal.ads.zzla;
import com.google.android.gms.internal.ads.zzlg;
import com.google.android.gms.internal.ads.zzlo;
import com.google.android.gms.internal.ads.zzlu;
import com.google.android.gms.internal.ads.zzmu;
import com.google.android.gms.internal.ads.zznk;
import com.google.android.gms.internal.ads.zzod;
import java.util.Map;
import java.util.concurrent.Future;

@zzadh
/* loaded from: classes.dex */
public final class zzbp extends zzkt {

    /* renamed from: g, reason: collision with root package name */
    private final zzang f5276g;

    /* renamed from: h, reason: collision with root package name */
    private final zzjn f5277h;

    /* renamed from: i, reason: collision with root package name */
    private final Future<zzci> f5278i = zzaki.a(new c0(this));

    /* renamed from: j, reason: collision with root package name */
    private final Context f5279j;

    /* renamed from: k, reason: collision with root package name */
    private final e0 f5280k;

    /* renamed from: l, reason: collision with root package name */
    private WebView f5281l;

    /* renamed from: m, reason: collision with root package name */
    private zzkh f5282m;

    /* renamed from: n, reason: collision with root package name */
    private zzci f5283n;

    /* renamed from: o, reason: collision with root package name */
    private AsyncTask<Void, Void, String> f5284o;

    public zzbp(Context context, zzjn zzjnVar, String str, zzang zzangVar) {
        this.f5279j = context;
        this.f5276g = zzangVar;
        this.f5277h = zzjnVar;
        this.f5281l = new WebView(context);
        this.f5280k = new e0(str);
        y7(0);
        this.f5281l.setVerticalScrollBarEnabled(false);
        this.f5281l.getSettings().setJavaScriptEnabled(true);
        this.f5281l.setWebViewClient(new a0(this));
        this.f5281l.setOnTouchListener(new b0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String A7(String str) {
        if (this.f5283n == null) {
            return str;
        }
        Uri uriB = Uri.parse(str);
        try {
            uriB = this.f5283n.b(uriB, this.f5279j, null, null);
        } catch (zzcj e8) {
            zzane.e("Unable to process ad data", e8);
        }
        return uriB.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B7(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        this.f5279j.startActivity(intent);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void A() throws RemoteException {
        Preconditions.f("resume must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean F() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void I(boolean z8) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void J0(zzkx zzkxVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void L1(zzabc zzabcVar, String str) throws RemoteException {
        throw new IllegalStateException("Unused method");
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
        Preconditions.l(this.f5281l, "This Search Ad has already been torn down");
        this.f5280k.b(zzjjVar, this.f5276g);
        this.f5284o = new d0(this, null).execute(new Void[0]);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void R5(zzlg zzlgVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void S6(zzaaw zzaawVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void T1(boolean z8) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzla U4() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final IObjectWrapper V1() throws RemoteException {
        Preconditions.f("getAdFrame must be called on the main UI thread.");
        return ObjectWrapper.Z(this.f5281l);
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void W6(zzla zzlaVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzjn Z0() throws RemoteException {
        return this.f5277h;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void Z4(zzke zzkeVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void c6() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void destroy() throws RemoteException {
        Preconditions.f("destroy must be called on the main UI thread.");
        this.f5284o.cancel(true);
        this.f5278i.cancel(true);
        this.f5281l.destroy();
        this.f5281l = null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f0(String str) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void f7(zzmu zzmuVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String g() throws RemoteException {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final zzlo getVideoController() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void k2(zzkh zzkhVar) throws RemoteException {
        this.f5282m = zzkhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final String l0() throws RemoteException {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final boolean n() throws RemoteException {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void pause() throws RemoteException {
        Preconditions.f("pause must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final Bundle q0() {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void showInterstitial() throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void stopLoading() throws RemoteException {
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void v2(zzjn zzjnVar) throws RemoteException {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @VisibleForTesting
    final String v7() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https://").appendEncodedPath((String) zzkb.g().c(zznk.f9596z3));
        builder.appendQueryParameter("query", this.f5280k.a());
        builder.appendQueryParameter("pubId", this.f5280k.d());
        Map<String, String> mapE = this.f5280k.e();
        for (String str : mapE.keySet()) {
            builder.appendQueryParameter(str, mapE.get(str));
        }
        Uri uriBuild = builder.build();
        zzci zzciVar = this.f5283n;
        if (zzciVar != null) {
            try {
                uriBuild = zzciVar.a(uriBuild, this.f5279j);
            } catch (zzcj e8) {
                zzane.e("Unable to process ad data", e8);
            }
        }
        String strW7 = w7();
        String encodedQuery = uriBuild.getEncodedQuery();
        StringBuilder sb = new StringBuilder(String.valueOf(strW7).length() + 1 + String.valueOf(encodedQuery).length());
        sb.append(strW7);
        sb.append("#");
        sb.append(encodedQuery);
        return sb.toString();
    }

    @VisibleForTesting
    final String w7() {
        String strC = this.f5280k.c();
        if (TextUtils.isEmpty(strC)) {
            strC = "www.google.com";
        }
        String str = (String) zzkb.g().c(zznk.f9596z3);
        StringBuilder sb = new StringBuilder(String.valueOf(strC).length() + 8 + String.valueOf(str).length());
        sb.append("https://");
        sb.append(strC);
        sb.append(str);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y0(zzahe zzaheVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.internal.ads.zzks
    public final void y2(zzod zzodVar) throws RemoteException {
        throw new IllegalStateException("Unused method");
    }

    @VisibleForTesting
    final void y7(int i8) {
        if (this.f5281l == null) {
            return;
        }
        this.f5281l.setLayoutParams(new ViewGroup.LayoutParams(-1, i8));
    }

    @VisibleForTesting
    final int z7(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("height");
        if (TextUtils.isEmpty(queryParameter)) {
            return 0;
        }
        try {
            zzkb.b();
            return zzamu.a(this.f5279j, Integer.parseInt(queryParameter));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
