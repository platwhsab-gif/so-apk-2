package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.ads.impl.R;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.Predicate;
import java.util.Map;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzarh extends FrameLayout implements zzaqw {

    /* renamed from: g, reason: collision with root package name */
    private final zzaqw f8302g;

    /* renamed from: h, reason: collision with root package name */
    private final zzapn f8303h;

    public zzarh(zzaqw zzaqwVar) {
        super(zzaqwVar.getContext());
        this.f8302g = zzaqwVar;
        this.f8303h = new zzapn(zzaqwVar.r2(), this, this);
        addView(zzaqwVar.getView());
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final int A0() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final void B0() {
        this.f8302g.B0();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void B5(com.google.android.gms.ads.internal.overlay.zzd zzdVar) {
        this.f8302g.B5(zzdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzarr
    public final Activity C() {
        return this.f8302g.C();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final com.google.android.gms.ads.internal.overlay.zzd G6() {
        return this.f8302g.G6();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void H5(zzox zzoxVar) {
        this.f8302g.H5(zzoxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzary
    public final zzasi I0() {
        return this.f8302g.I0();
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final void I3() {
        this.f8302g.I3();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void J1() {
        this.f8303h.a();
        this.f8302g.J1();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void K5(int i8) {
        this.f8302g.K5(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void N1() {
        this.f8302g.N1();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void O(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        this.f8302g.O(str, zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void P(String str, JSONObject jSONObject) {
        this.f8302g.P(str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Q1(String str, Predicate<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> predicate) {
        this.f8302g.Q1(str, predicate);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void R3(boolean z8) {
        this.f8302g.R3(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void S1() {
        this.f8302g.S1();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void S4(com.google.android.gms.ads.internal.overlay.zzd zzdVar) {
        this.f8302g.S4(zzdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar) {
        this.f8302g.T(str, zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void T4() {
        this.f8302g.T4();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void U3() {
        this.f8302g.U3();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final boolean U6() {
        return this.f8302g.U6();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzasa
    public final zzang Z() {
        return this.f8302g.Z();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Z2(boolean z8) {
        this.f8302g.Z2(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void Z6() {
        this.f8302g.Z6();
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void a(String str) {
        this.f8302g.a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void a1(zzasi zzasiVar) {
        this.f8302g.a1(zzasiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzft
    public final void b(zzfs zzfsVar) {
        this.f8302g.b(zzfsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final zznw c0() {
        return this.f8302g.c0();
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final void d(String str, Map<String, ?> map) {
        this.f8302g.d(str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final zzox d3() {
        return this.f8302g.d3();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void destroy() {
        this.f8302g.destroy();
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void f(com.google.android.gms.ads.internal.overlay.zzc zzcVar) {
        this.f8302g.f(zzcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final WebViewClient f5() {
        return this.f8302g.f5();
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void g(boolean z8, int i8) {
        this.f8302g.g(z8, i8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzars
    public final boolean g0() {
        return this.f8302g.g0();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final View.OnClickListener getOnClickListener() {
        return this.f8302g.getOnClickListener();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final int getRequestedOrientation() {
        return this.f8302g.getRequestedOrientation();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzasb
    public final View getView() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final WebView getWebView() {
        return this.f8302g.getWebView();
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void h(boolean z8, int i8, String str) {
        this.f8302g.h(z8, i8, str);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void h1() {
        TextView textView = new TextView(getContext());
        Resources resourcesC = zzbv.j().c();
        textView.setText(resourcesC != null ? resourcesC.getString(R.string.f4958s7) : "Test Ad");
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setBackground(gradientDrawable);
        } else {
            textView.setBackgroundDrawable(gradientDrawable);
        }
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final String h5() {
        return this.f8302g.h5();
    }

    @Override // com.google.android.gms.internal.ads.zzarw
    public final void i(boolean z8, int i8, String str, String str2) {
        this.f8302g.i(z8, i8, str, str2);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void j5(Context context) {
        this.f8302g.j5(context);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzarz
    public final zzci k0() {
        return this.f8302g.k0();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final com.google.android.gms.ads.internal.overlay.zzd k1() {
        return this.f8302g.k1();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void l1(boolean z8) {
        this.f8302g.l1(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final boolean l4() {
        return this.f8302g.l4();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void l5(String str, String str2, String str3) {
        this.f8302g.l5(str, str2, str3);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void loadData(String str, String str2, String str3) {
        this.f8302g.loadData(str, str2, str3);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f8302g.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void loadUrl(String str) {
        this.f8302g.loadUrl(str);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void o2() {
        setBackgroundColor(0);
        this.f8302g.setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void onPause() {
        this.f8303h.b();
        this.f8302g.onPause();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void onResume() {
        this.f8302g.onResume();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final boolean p6() {
        return this.f8302g.p6();
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void q(String str, JSONObject jSONObject) {
        this.f8302g.q(str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final boolean q5() {
        return this.f8302g.q5();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final zzarl r0() {
        return this.f8302g.r0();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final Context r2() {
        return this.f8302g.r2();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void r5(String str) {
        this.f8302g.r5(str);
    }

    @Override // com.google.android.gms.ads.internal.zzbo
    public final void s4() {
        this.f8302g.s4();
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzaqw
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8302g.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzaqw
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f8302g.setOnTouchListener(onTouchListener);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void setRequestedOrientation(int i8) {
        this.f8302g.setRequestedOrientation(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f8302g.setWebChromeClient(webChromeClient);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.f8302g.setWebViewClient(webViewClient);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void stopLoading() {
        this.f8302g.stopLoading();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final void t0(zzarl zzarlVar) {
        this.f8302g.t0(zzarlVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final void t5(boolean z8) {
        this.f8302g.t5(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzaqw, com.google.android.gms.internal.ads.zzapw
    public final com.google.android.gms.ads.internal.zzw u0() {
        return this.f8302g.u0();
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final zznv v0() {
        return this.f8302g.v0();
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final void w0(boolean z8) {
        this.f8302g.w0(z8);
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final zzapn x0() {
        return this.f8303h;
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final String y0() {
        return this.f8302g.y0();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final zzasc y4() {
        return this.f8302g.y4();
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    public final int z0() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzaqw
    public final boolean z5() {
        return this.f8302g.z5();
    }
}
