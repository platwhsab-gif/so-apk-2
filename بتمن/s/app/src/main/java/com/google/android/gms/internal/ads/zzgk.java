package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public final class zzgk extends Thread {

    /* renamed from: k, reason: collision with root package name */
    private final zzgf f9076k;

    /* renamed from: l, reason: collision with root package name */
    private final zzadf f9077l;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9072g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9073h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9074i = false;

    /* renamed from: j, reason: collision with root package name */
    private final Object f9075j = new Object();

    /* renamed from: n, reason: collision with root package name */
    private final int f9079n = ((Integer) zzkb.g().c(zznk.f9509l0)).intValue();

    /* renamed from: o, reason: collision with root package name */
    private final int f9080o = ((Integer) zzkb.g().c(zznk.f9515m0)).intValue();

    /* renamed from: p, reason: collision with root package name */
    private final int f9081p = ((Integer) zzkb.g().c(zznk.f9521n0)).intValue();

    /* renamed from: q, reason: collision with root package name */
    private final int f9082q = ((Integer) zzkb.g().c(zznk.f9527o0)).intValue();

    /* renamed from: r, reason: collision with root package name */
    private final int f9083r = ((Integer) zzkb.g().c(zznk.f9545r0)).intValue();

    /* renamed from: s, reason: collision with root package name */
    private final int f9084s = ((Integer) zzkb.g().c(zznk.f9557t0)).intValue();

    /* renamed from: t, reason: collision with root package name */
    private final int f9085t = ((Integer) zzkb.g().c(zznk.f9563u0)).intValue();

    /* renamed from: m, reason: collision with root package name */
    private final int f9078m = ((Integer) zzkb.g().c(zznk.f9533p0)).intValue();

    /* renamed from: u, reason: collision with root package name */
    private final String f9086u = (String) zzkb.g().c(zznk.f9575w0);

    /* renamed from: v, reason: collision with root package name */
    private final boolean f9087v = ((Boolean) zzkb.g().c(zznk.f9587y0)).booleanValue();

    public zzgk(zzgf zzgfVar, zzadf zzadfVar) {
        this.f9076k = zzgfVar;
        this.f9077l = zzadfVar;
        setName("ContentFetchTask");
    }

    @VisibleForTesting
    private final xf b(View view, zzge zzgeVar) {
        boolean z8;
        if (view == null) {
            return new xf(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new xf(this, 0, 0);
            }
            zzgeVar.e(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new xf(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof zzaqw)) {
            zzgeVar.l();
            WebView webView = (WebView) view;
            if (PlatformVersion.g()) {
                zzgeVar.l();
                webView.post(new vf(this, zzgeVar, webView, globalVisibleRect));
                z8 = true;
            } else {
                z8 = false;
            }
            return z8 ? new xf(this, 0, 1) : new xf(this, 0, 0);
        }
        if (!(view instanceof ViewGroup)) {
            return new xf(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            xf xfVarB = b(viewGroup.getChildAt(i10), zzgeVar);
            i8 += xfVarB.f7353a;
            i9 += xfVarB.f7354b;
        }
        return new xf(this, i8, i9);
    }

    @VisibleForTesting
    private static boolean e() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            Context contextB = zzbv.i().b();
            if (contextB == null) {
                return false;
            }
            ActivityManager activityManager = (ActivityManager) contextB.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) contextB.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    if (runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode()) {
                        return false;
                    }
                    PowerManager powerManager = (PowerManager) contextB.getSystemService("power");
                    return powerManager == null ? false : powerManager.isScreenOn();
                }
            }
            return false;
        } catch (Throwable th) {
            zzbv.j().g(th, "ContentFetchTask.isInForeground");
            return false;
        }
    }

    private final void g() {
        synchronized (this.f9075j) {
            this.f9073h = true;
            StringBuilder sb = new StringBuilder(42);
            sb.append("ContentFetchThread: paused, mPause = ");
            sb.append(true);
            zzane.f(sb.toString());
        }
    }

    public final void a() {
        synchronized (this.f9075j) {
            this.f9073h = false;
            this.f9075j.notifyAll();
            zzane.f("ContentFetchThread: wakeup");
        }
    }

    @VisibleForTesting
    final void c(zzge zzgeVar, WebView webView, String str, boolean z8) {
        zzgeVar.k();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (this.f9087v || TextUtils.isEmpty(webView.getTitle())) {
                    zzgeVar.d(strOptString, z8, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(strOptString).length());
                    sb.append(title);
                    sb.append("\n");
                    sb.append(strOptString);
                    zzgeVar.d(sb.toString(), z8, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzgeVar.g()) {
                this.f9076k.b(zzgeVar);
            }
        } catch (JSONException unused) {
            zzane.f("Json string may be malformed.");
        } catch (Throwable th) {
            zzane.c("Failed to get webview content.", th);
            this.f9077l.a(th, "ContentFetchTask.processWebViewContent");
        }
    }

    public final void d() {
        synchronized (this.f9075j) {
            if (this.f9072g) {
                zzane.f("Content hash thread already started, quiting...");
            } else {
                this.f9072g = true;
                start();
            }
        }
    }

    public final zzge f() {
        return this.f9076k.d();
    }

    public final boolean h() {
        return this.f9073h;
    }

    @VisibleForTesting
    final void i(View view) {
        try {
            zzge zzgeVar = new zzge(this.f9079n, this.f9080o, this.f9081p, this.f9082q, this.f9083r, this.f9084s, this.f9085t);
            Context contextB = zzbv.i().b();
            if (contextB != null && !TextUtils.isEmpty(this.f9086u)) {
                String str = (String) view.getTag(contextB.getResources().getIdentifier((String) zzkb.g().c(zznk.f9569v0), "id", contextB.getPackageName()));
                if (str != null && str.equals(this.f9086u)) {
                    return;
                }
            }
            xf xfVarB = b(view, zzgeVar);
            zzgeVar.m();
            if (xfVarB.f7353a == 0 && xfVarB.f7354b == 0) {
                return;
            }
            if (xfVarB.f7354b == 0 && zzgeVar.n() == 0) {
                return;
            }
            if (xfVarB.f7354b == 0 && this.f9076k.a(zzgeVar)) {
                return;
            }
            this.f9076k.c(zzgeVar);
        } catch (Exception e8) {
            zzane.d("Exception in fetchContentOnUIThread", e8);
            this.f9077l.a(e8, "ContentFetchTask.fetchContent");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007b A[EXC_TOP_SPLITTER, LOOP:1: B:45:0x007b->B:50:0x007b, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r4 = this;
        L0:
            boolean r0 = e()     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            if (r0 == 0) goto L55
            com.google.android.gms.internal.ads.zzgg r0 = com.google.android.gms.ads.internal.zzbv.i()     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            android.app.Activity r0 = r0.a()     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            if (r0 != 0) goto L19
            java.lang.String r0 = "ContentFetchThread: no activity. Sleeping."
            com.google.android.gms.internal.ads.zzane.f(r0)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
        L15:
            r4.g()     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            goto L5b
        L19:
            r1 = 0
            android.view.Window r2 = r0.getWindow()     // Catch: java.lang.Exception -> L3b
            if (r2 == 0) goto L4a
            android.view.Window r2 = r0.getWindow()     // Catch: java.lang.Exception -> L3b
            android.view.View r2 = r2.getDecorView()     // Catch: java.lang.Exception -> L3b
            if (r2 == 0) goto L4a
            android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Exception -> L3b
            android.view.View r0 = r0.getDecorView()     // Catch: java.lang.Exception -> L3b
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r2)     // Catch: java.lang.Exception -> L3b
            r1 = r0
            goto L4a
        L3b:
            r0 = move-exception
            com.google.android.gms.internal.ads.zzajm r2 = com.google.android.gms.ads.internal.zzbv.j()     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            java.lang.String r3 = "ContentFetchTask.extractContent"
            r2.g(r0, r3)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            java.lang.String r0 = "Failed getting root view of activity. Content not extracted."
            com.google.android.gms.internal.ads.zzane.f(r0)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
        L4a:
            if (r1 == 0) goto L5b
            com.google.android.gms.internal.ads.uf r0 = new com.google.android.gms.internal.ads.uf     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            r0.<init>(r4, r1)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            r1.post(r0)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            goto L5b
        L55:
            java.lang.String r0 = "ContentFetchTask: sleeping"
            com.google.android.gms.internal.ads.zzane.f(r0)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            goto L15
        L5b:
            int r0 = r4.f9078m     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            int r0 = r0 * 1000
            long r0 = (long) r0     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Exception -> L64 java.lang.InterruptedException -> L72
            goto L78
        L64:
            r0 = move-exception
            java.lang.String r1 = "Error in ContentFetchTask"
            com.google.android.gms.internal.ads.zzane.d(r1, r0)
            com.google.android.gms.internal.ads.zzadf r1 = r4.f9077l
            java.lang.String r2 = "ContentFetchTask.run"
            r1.a(r0, r2)
            goto L78
        L72:
            r0 = move-exception
            java.lang.String r1 = "Error in ContentFetchTask"
            com.google.android.gms.internal.ads.zzane.d(r1, r0)
        L78:
            java.lang.Object r0 = r4.f9075j
            monitor-enter(r0)
        L7b:
            boolean r1 = r4.f9073h     // Catch: java.lang.Throwable -> L8d
            if (r1 == 0) goto L8a
            java.lang.String r1 = "ContentFetchTask: waiting"
            com.google.android.gms.internal.ads.zzane.f(r1)     // Catch: java.lang.InterruptedException -> L7b java.lang.Throwable -> L8d
            java.lang.Object r1 = r4.f9075j     // Catch: java.lang.InterruptedException -> L7b java.lang.Throwable -> L8d
            r1.wait()     // Catch: java.lang.InterruptedException -> L7b java.lang.Throwable -> L8d
            goto L7b
        L8a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            goto L0
        L8d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8d
            goto L91
        L90:
            throw r1
        L91:
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgk.run():void");
    }
}
