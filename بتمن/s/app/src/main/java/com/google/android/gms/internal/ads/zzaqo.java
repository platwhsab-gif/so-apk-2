package com.google.android.gms.internal.ads;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.util.PlatformVersion;

@TargetApi(11)
@zzadh
/* loaded from: classes.dex */
public final class zzaqo extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    private final zzaqw f8281a;

    public zzaqo(zzaqw zzaqwVar) {
        this.f8281a = zzaqwVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Context a(WebView webView) {
        if (!(webView instanceof zzaqw)) {
            return webView.getContext();
        }
        zzaqw zzaqwVar = (zzaqw) webView;
        Activity activityC = zzaqwVar.C();
        return activityC != null ? activityC : zzaqwVar.getContext();
    }

    private final boolean b(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z8) {
        zzaqw zzaqwVar;
        AlertDialog alertDialogCreate;
        com.google.android.gms.ads.internal.zzx zzxVarD;
        try {
            zzaqwVar = this.f8281a;
        } catch (WindowManager.BadTokenException e8) {
            zzane.e("Fail to display Dialog.", e8);
        }
        if (zzaqwVar != null && zzaqwVar.y4() != null && this.f8281a.y4().D() != null && (zzxVarD = this.f8281a.y4().D()) != null && !zzxVarD.c()) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + String.valueOf(str3).length());
            sb.append("window.");
            sb.append(str);
            sb.append("('");
            sb.append(str3);
            sb.append("')");
            zzxVarD.d(sb.toString());
            return false;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(str2);
        if (z8) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(context);
            textView.setText(str3);
            EditText editText = new EditText(context);
            editText.setText(str4);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            alertDialogCreate = builder.setView(linearLayout).setPositiveButton(R.string.ok, new a6(jsPromptResult, editText)).setNegativeButton(R.string.cancel, new z5(jsPromptResult)).setOnCancelListener(new y5(jsPromptResult)).create();
        } else {
            alertDialogCreate = builder.setMessage(str3).setPositiveButton(R.string.ok, new x5(jsResult)).setNegativeButton(R.string.cancel, new w5(jsResult)).setOnCancelListener(new v5(jsResult)).create();
        }
        alertDialogCreate.show();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        String str;
        if (webView instanceof zzaqw) {
            com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = ((zzaqw) webView).k1();
            if (zzdVarK1 != null) {
                zzdVarK1.n7();
                return;
            }
            str = "Tried to close an AdWebView not associated with an overlay.";
        } else {
            str = "Tried to close a WebView that wasn't an AdWebView.";
        }
        zzane.i(str);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        String strSourceId = consoleMessage.sourceId();
        int iLineNumber = consoleMessage.lineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(strMessage).length() + 19 + String.valueOf(strSourceId).length());
        sb.append("JS: ");
        sb.append(strMessage);
        sb.append(" (");
        sb.append(strSourceId);
        sb.append(":");
        sb.append(iLineNumber);
        sb.append(")");
        String string = sb.toString();
        if (string.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i8 = b6.f6485a[consoleMessage.messageLevel().ordinal()];
        if (i8 == 1) {
            zzane.a(string);
        } else if (i8 == 2) {
            zzane.i(string);
        } else if (i8 == 3 || i8 == 4 || i8 != 5) {
            zzane.h(string);
        } else {
            zzane.f(string);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        if (this.f8281a.f5() != null) {
            webView2.setWebViewClient(this.f8281a.f5());
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j8, long j9, long j10, WebStorage.QuotaUpdater quotaUpdater) {
        long j11 = 5242880 - j10;
        if (j11 <= 0) {
            quotaUpdater.updateQuota(j8);
            return;
        }
        if (j8 != 0) {
            if (j9 == 0) {
                j8 = Math.min(j8 + Math.min(131072L, j11), 1048576L);
            } else if (j9 <= Math.min(1048576 - j8, j11)) {
                j8 += j9;
            }
            j9 = j8;
        } else if (j9 > j11 || j9 > 1048576) {
            j9 = 0;
        }
        quotaUpdater.updateQuota(j9);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // android.webkit.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onGeolocationPermissionsShowPrompt(java.lang.String r4, android.webkit.GeolocationPermissions.Callback r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L2c
            com.google.android.gms.ads.internal.zzbv.f()
            com.google.android.gms.internal.ads.zzaqw r0 = r3.f8281a
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r0 = com.google.android.gms.internal.ads.zzakk.d0(r0, r1)
            r1 = 1
            if (r0 != 0) goto L28
            com.google.android.gms.ads.internal.zzbv.f()
            com.google.android.gms.internal.ads.zzaqw r0 = r3.f8281a
            android.content.Context r0 = r0.getContext()
            java.lang.String r2 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r0 = com.google.android.gms.internal.ads.zzakk.d0(r0, r2)
            if (r0 == 0) goto L26
            goto L28
        L26:
            r0 = 0
            goto L29
        L28:
            r0 = 1
        L29:
            r5.invoke(r4, r0, r1)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaqo.onGeolocationPermissionsShowPrompt(java.lang.String, android.webkit.GeolocationPermissions$Callback):void");
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = this.f8281a.k1();
        if (zzdVarK1 == null) {
            zzane.i("Could not get ad overlay when hiding custom view.");
        } else {
            zzdVarK1.q7();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return b(a(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return b(a(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return b(a(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return b(a(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    @TargetApi(21)
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        if (PlatformVersion.i()) {
            if (!((Boolean) zzkb.g().c(zznk.f9450b1)).booleanValue()) {
                zzaqw zzaqwVar = this.f8281a;
                if (zzaqwVar == null || zzaqwVar.y4() == null || this.f8281a.y4().B() == null) {
                    super.onPermissionRequest(permissionRequest);
                    return;
                }
                String[] strArrF = this.f8281a.y4().B().f(permissionRequest.getResources());
                if (strArrF.length > 0) {
                    permissionRequest.grant(strArrF);
                    return;
                } else {
                    permissionRequest.deny();
                    return;
                }
            }
        }
        super.onPermissionRequest(permissionRequest);
    }

    public final void onReachedMaxAppCacheSize(long j8, long j9, WebStorage.QuotaUpdater quotaUpdater) {
        long j10 = j8 + 131072;
        if (5242880 - j9 < j10) {
            quotaUpdater.updateQuota(0L);
        } else {
            quotaUpdater.updateQuota(j10);
        }
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public final void onShowCustomView(View view, int i8, WebChromeClient.CustomViewCallback customViewCallback) {
        com.google.android.gms.ads.internal.overlay.zzd zzdVarK1 = this.f8281a.k1();
        if (zzdVarK1 == null) {
            zzane.i("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
        } else {
            zzdVarK1.o7(view, customViewCallback);
            zzdVarK1.setRequestedOrientation(i8);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
