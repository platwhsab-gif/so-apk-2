package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.zzbo;
import com.google.android.gms.common.util.Predicate;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
public interface zzaqw extends zzbo, zzapw, zzarr, zzars, zzarw, zzarz, zzasa, zzasb, zzft, zzue, zzve {
    void B5(com.google.android.gms.ads.internal.overlay.zzd zzdVar);

    Activity C();

    com.google.android.gms.ads.internal.overlay.zzd G6();

    void H5(zzox zzoxVar);

    zzasi I0();

    void J1();

    void K5(int i8);

    void N1();

    void O(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar);

    void Q1(String str, Predicate<com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw>> predicate);

    void R3(boolean z8);

    void S1();

    void S4(com.google.android.gms.ads.internal.overlay.zzd zzdVar);

    void T(String str, com.google.android.gms.ads.internal.gmsg.zzv<? super zzaqw> zzvVar);

    void T4();

    void U3();

    boolean U6();

    zzang Z();

    void Z2(boolean z8);

    void Z6();

    void a1(zzasi zzasiVar);

    zznw c0();

    zzox d3();

    void destroy();

    WebViewClient f5();

    boolean g0();

    @Override // com.google.android.gms.internal.ads.zzapw, com.google.android.gms.internal.ads.zzarr
    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] iArr);

    View.OnClickListener getOnClickListener();

    ViewParent getParent();

    int getRequestedOrientation();

    View getView();

    WebView getWebView();

    int getWidth();

    void h1();

    String h5();

    void j5(Context context);

    zzci k0();

    com.google.android.gms.ads.internal.overlay.zzd k1();

    void l1(boolean z8);

    boolean l4();

    void l5(String str, String str2, String str3);

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void measure(int i8, int i9);

    void o2();

    void onPause();

    void onResume();

    boolean p6();

    boolean q5();

    zzarl r0();

    Context r2();

    void r5(String str);

    @Override // com.google.android.gms.internal.ads.zzapw
    void setBackgroundColor(int i8);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setRequestedOrientation(int i8);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void stopLoading();

    void t0(zzarl zzarlVar);

    void t5(boolean z8);

    com.google.android.gms.ads.internal.zzw u0();

    zzasc y4();

    boolean z5();
}
