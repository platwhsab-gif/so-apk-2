package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzajb {
    public static Uri a(Uri uri, Context context) {
        if (!zzbv.C().A(context) || !TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
            return uri;
        }
        String strI = zzbv.C().i(context);
        Uri uriB = b(uri.toString(), "fbs_aeid", strI);
        zzbv.C().p(context, strI);
        return uriB;
    }

    @VisibleForTesting
    private static Uri b(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i8 = iIndexOf + 1;
        return Uri.parse(str.substring(0, i8) + str2 + "=" + str3 + "&" + str.substring(i8));
    }

    public static String c(String str, Context context) {
        String strI;
        if (!zzbv.C().v(context) || TextUtils.isEmpty(str) || (strI = zzbv.C().i(context)) == null) {
            return str;
        }
        if (!((Boolean) zzkb.g().c(zznk.R0)).booleanValue()) {
            if (str.contains("fbs_aeid")) {
                return str;
            }
            if (zzbv.f().S(str)) {
                zzbv.C().p(context, strI);
                return b(str, "fbs_aeid", strI).toString();
            }
            if (!zzbv.f().T(str)) {
                return str;
            }
            zzbv.C().q(context, strI);
            return b(str, "fbs_aeid", strI).toString();
        }
        CharSequence charSequence = (String) zzkb.g().c(zznk.S0);
        if (!str.contains(charSequence)) {
            return str;
        }
        if (zzbv.f().S(str)) {
            zzbv.C().p(context, strI);
            return str.replace(charSequence, strI);
        }
        if (!zzbv.f().T(str)) {
            return str;
        }
        zzbv.C().q(context, strI);
        return str.replace(charSequence, strI);
    }

    public static String d(String str, Context context) {
        String strI;
        if (!zzbv.C().v(context) || TextUtils.isEmpty(str) || (strI = zzbv.C().i(context)) == null || !zzbv.f().T(str)) {
            return str;
        }
        if (!((Boolean) zzkb.g().c(zznk.R0)).booleanValue()) {
            return !str.contains("fbs_aeid") ? b(str, "fbs_aeid", strI).toString() : str;
        }
        CharSequence charSequence = (String) zzkb.g().c(zznk.S0);
        return str.contains(charSequence) ? str.replace(charSequence, strI) : str;
    }
}
