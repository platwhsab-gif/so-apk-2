package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;

/* loaded from: classes.dex */
final class a0 extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzbp f4961a;

    a0(zzbp zzbpVar) {
        this.f4961a = zzbpVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (this.f4961a.f5282m != null) {
            try {
                this.f4961a.f5282m.D0(0);
            } catch (RemoteException e8) {
                zzane.g("#007 Could not call remote method.", e8);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith(this.f4961a.w7())) {
            return false;
        }
        if (str.startsWith((String) zzkb.g().c(zznk.f9578w3))) {
            if (this.f4961a.f5282m != null) {
                try {
                    this.f4961a.f5282m.D0(3);
                } catch (RemoteException e8) {
                    zzane.g("#007 Could not call remote method.", e8);
                }
            }
            this.f4961a.y7(0);
            return true;
        }
        if (str.startsWith((String) zzkb.g().c(zznk.f9584x3))) {
            if (this.f4961a.f5282m != null) {
                try {
                    this.f4961a.f5282m.D0(0);
                } catch (RemoteException e9) {
                    zzane.g("#007 Could not call remote method.", e9);
                }
            }
            this.f4961a.y7(0);
            return true;
        }
        if (str.startsWith((String) zzkb.g().c(zznk.f9590y3))) {
            if (this.f4961a.f5282m != null) {
                try {
                    this.f4961a.f5282m.m0();
                } catch (RemoteException e10) {
                    zzane.g("#007 Could not call remote method.", e10);
                }
            }
            this.f4961a.y7(this.f4961a.z7(str));
            return true;
        }
        if (str.startsWith("gmsg://")) {
            return true;
        }
        if (this.f4961a.f5282m != null) {
            try {
                this.f4961a.f5282m.j0();
            } catch (RemoteException e11) {
                zzane.g("#007 Could not call remote method.", e11);
            }
        }
        this.f4961a.B7(this.f4961a.A7(str));
        return true;
    }
}
