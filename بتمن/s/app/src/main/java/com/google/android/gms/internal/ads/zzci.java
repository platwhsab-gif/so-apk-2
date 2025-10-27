package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class zzci {

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f8854f = {"/aclk", "/pcs/click"};

    /* renamed from: a, reason: collision with root package name */
    private String f8855a = "googleads.g.doubleclick.net";

    /* renamed from: b, reason: collision with root package name */
    private String f8856b = "/pagead/ads";

    /* renamed from: c, reason: collision with root package name */
    private String f8857c = "ad.doubleclick.net";

    /* renamed from: d, reason: collision with root package name */
    private String[] f8858d = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};

    /* renamed from: e, reason: collision with root package name */
    private zzce f8859e;

    public zzci(zzce zzceVar) {
        this.f8859e = zzceVar;
    }

    private final Uri c(Uri uri, Context context, String str, boolean z8, View view, Activity activity) throws zzcj {
        try {
            boolean zE = e(uri);
            if (zE) {
                if (uri.toString().contains("dc_ms=")) {
                    throw new zzcj("Parameter already exists: dc_ms");
                }
            } else if (uri.getQueryParameter("ms") != null) {
                throw new zzcj("Query parameter already exists: ms");
            }
            String strF = z8 ? this.f8859e.f(context, str, view, activity) : this.f8859e.b(context);
            if (!zE) {
                String string = uri.toString();
                int iIndexOf = string.indexOf("&adurl");
                if (iIndexOf == -1) {
                    iIndexOf = string.indexOf("?adurl");
                }
                if (iIndexOf == -1) {
                    return uri.buildUpon().appendQueryParameter("ms", strF).build();
                }
                int i8 = iIndexOf + 1;
                return Uri.parse(string.substring(0, i8) + "ms=" + strF + "&" + string.substring(i8));
            }
            String string2 = uri.toString();
            int iIndexOf2 = string2.indexOf(";adurl");
            if (iIndexOf2 != -1) {
                int i9 = iIndexOf2 + 1;
                return Uri.parse(string2.substring(0, i9) + "dc_ms=" + strF + ";" + string2.substring(i9));
            }
            String encodedPath = uri.getEncodedPath();
            int iIndexOf3 = string2.indexOf(encodedPath);
            return Uri.parse(string2.substring(0, encodedPath.length() + iIndexOf3) + ";dc_ms=" + strF + ";" + string2.substring(iIndexOf3 + encodedPath.length()));
        } catch (UnsupportedOperationException unused) {
            throw new zzcj("Provided Uri is not in a valid state");
        }
    }

    private final boolean e(Uri uri) {
        uri.getClass();
        try {
            return uri.getHost().equals(this.f8857c);
        } catch (NullPointerException unused) {
            return false;
        }
    }

    public final Uri a(Uri uri, Context context) throws zzcj {
        return c(uri, context, null, false, null, null);
    }

    public final Uri b(Uri uri, Context context, View view, Activity activity) throws zzcj {
        try {
            return c(uri, context, uri.getQueryParameter("ai"), true, view, activity);
        } catch (UnsupportedOperationException unused) {
            throw new zzcj("Provided Uri is not in a valid state");
        }
    }

    public final void d(MotionEvent motionEvent) {
        this.f8859e.e(motionEvent);
    }

    public final zzce f() {
        return this.f8859e;
    }

    public final boolean g(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            for (String str : this.f8858d) {
                if (host.endsWith(str)) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    public final boolean h(Uri uri) {
        if (g(uri)) {
            for (String str : f8854f) {
                if (uri.getPath().endsWith(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
