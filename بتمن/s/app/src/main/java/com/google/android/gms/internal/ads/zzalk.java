package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzalk {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8079a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private String f8080b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f8081c = "";

    /* renamed from: d, reason: collision with root package name */
    private boolean f8082d = false;

    /* renamed from: e, reason: collision with root package name */
    @VisibleForTesting
    private String f8083e = "";

    @VisibleForTesting
    private final void b(Context context, String str, boolean z8, boolean z9) {
        if (context instanceof Activity) {
            zzakk.f8052h.post(new g3(this, context, str, z8, z9));
        } else {
            zzane.h("Can not create dialog without Activity Context");
        }
    }

    private final String c(Context context) {
        String str;
        synchronized (this.f8079a) {
            if (TextUtils.isEmpty(this.f8080b)) {
                zzbv.f();
                String strF0 = zzakk.f0(context, "debug_signals_id.txt");
                this.f8080b = strF0;
                if (TextUtils.isEmpty(strF0)) {
                    zzbv.f();
                    this.f8080b = zzakk.i0();
                    zzbv.f();
                    zzakk.W(context, "debug_signals_id.txt", this.f8080b);
                }
            }
            str = this.f8080b;
        }
        return str;
    }

    private final Uri e(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("linkedDeviceId", c(context));
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }

    @VisibleForTesting
    private final boolean g(Context context, String str, String str2) {
        String strI = i(context, e(context, (String) zzkb.g().c(zznk.f9483g4), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strI)) {
            zzane.f("Not linked for in app preview.");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strI.trim());
            String strOptString = jSONObject.optString("gct");
            this.f8083e = jSONObject.optString("status");
            synchronized (this.f8079a) {
                this.f8081c = strOptString;
            }
            return true;
        } catch (JSONException e8) {
            zzane.e("Fail to get in app preview response json.", e8);
            return false;
        }
    }

    @VisibleForTesting
    private final boolean h(Context context, String str, String str2) {
        String strI = i(context, e(context, (String) zzkb.g().c(zznk.f9489h4), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strI)) {
            zzane.f("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(strI.trim()).optString("debug_mode"));
            synchronized (this.f8079a) {
                this.f8082d = zEquals;
            }
            return zEquals;
        } catch (JSONException e8) {
            zzane.e("Fail to get debug mode response json.", e8);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[PHI: r0 r1 r4
  0x0072: PHI (r0v3 'e' java.lang.Throwable) = (r0v2 'e' java.lang.Throwable), (r0v5 'e' java.lang.Throwable) binds: [B:18:0x0070, B:13:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v4 java.lang.String) binds: [B:18:0x0070, B:13:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r4v7 java.lang.String) = (r4v5 java.lang.String), (r4v10 java.lang.String) binds: [B:18:0x0070, B:13:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String i(android.content.Context r3, java.lang.String r4, java.lang.String r5) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.gms.internal.ads.zzakk r1 = com.google.android.gms.ads.internal.zzbv.f()
            java.lang.String r5 = r1.e0(r3, r5)
            java.lang.String r1 = "User-Agent"
            r0.put(r1, r5)
            com.google.android.gms.internal.ads.zzalt r5 = new com.google.android.gms.internal.ads.zzalt
            r5.<init>(r3)
            com.google.android.gms.internal.ads.zzanz r3 = r5.d(r4, r0)
            r5 = 1
            com.google.android.gms.internal.ads.zzna<java.lang.Integer> r0 = com.google.android.gms.internal.ads.zznk.f9501j4     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            com.google.android.gms.internal.ads.zzni r1 = com.google.android.gms.internal.ads.zzkb.g()     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            java.lang.Object r0 = r1.c(r0)     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            long r0 = (long) r0     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            java.lang.Object r0 = r3.get(r0, r2)     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L36 java.lang.InterruptedException -> L51 java.util.concurrent.TimeoutException -> L65
            return r0
        L36:
            r3 = move-exception
            java.lang.String r5 = "Error retriving a response from: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r0 = r4.length()
            if (r0 == 0) goto L48
            java.lang.String r4 = r5.concat(r4)
            goto L4d
        L48:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r5)
        L4d:
            com.google.android.gms.internal.ads.zzane.d(r4, r3)
            goto L82
        L51:
            r0 = move-exception
            java.lang.String r1 = "Interrupted while retriving a response from: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r2 = r4.length()
            if (r2 == 0) goto L5f
            goto L72
        L5f:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r1)
            goto L7c
        L65:
            r0 = move-exception
            java.lang.String r1 = "Timeout while retriving a response from: "
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r2 = r4.length()
            if (r2 == 0) goto L77
        L72:
            java.lang.String r4 = r1.concat(r4)
            goto L7c
        L77:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r1)
        L7c:
            com.google.android.gms.internal.ads.zzane.d(r4, r0)
            r3.cancel(r5)
        L82:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalk.i(android.content.Context, java.lang.String, java.lang.String):java.lang.String");
    }

    private final void j(Context context, String str, String str2) {
        zzbv.f();
        zzakk.k(context, e(context, (String) zzkb.g().c(zznk.f9477f4), str, str2));
    }

    public final void a(Context context, String str, String str2, String str3) {
        boolean zL = l();
        if (!h(context, str, str2)) {
            j(context, str, str2);
            return;
        }
        if (!zL && !TextUtils.isEmpty(str3)) {
            d(context, str2, str3, str);
        }
        zzane.f("Device is linked for debug signals.");
        b(context, "The device is successfully linked for troubleshooting.", false, true);
    }

    public final void d(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = e(context, (String) zzkb.g().c(zznk.f9495i4), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        zzbv.f();
        zzakk.U(context, str, builderBuildUpon.build().toString());
    }

    public final void f(Context context, String str, String str2) {
        if (!g(context, str, str2)) {
            b(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
            return;
        }
        if ("2".equals(this.f8083e)) {
            zzane.f("Creative is not pushed for this device.");
            b(context, "There was no creative pushed from DFP to the device.", false, false);
        } else if ("1".equals(this.f8083e)) {
            zzane.f("The app is not linked for creative preview.");
            j(context, str, str2);
        } else if ("0".equals(this.f8083e)) {
            zzane.f("Device is linked for in app preview.");
            b(context, "The device is successfully linked for creative preview.", false, true);
        }
    }

    public final String k() {
        String str;
        synchronized (this.f8079a) {
            str = this.f8081c;
        }
        return str;
    }

    public final boolean l() {
        boolean z8;
        synchronized (this.f8079a) {
            z8 = this.f8082d;
        }
        return z8;
    }
}
