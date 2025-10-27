package com.google.android.gms.ads.internal.overlay;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;

@zzadh
/* loaded from: classes.dex */
public final class zza {
    private static boolean a(Context context, Intent intent, zzt zztVar) {
        try {
            String strValueOf = String.valueOf(intent.toURI());
            zzakb.l(strValueOf.length() != 0 ? "Launching an intent: ".concat(strValueOf) : new String("Launching an intent: "));
            zzbv.f();
            zzakk.j(context, intent);
            if (zztVar == null) {
                return true;
            }
            zztVar.Z1();
            return true;
        } catch (ActivityNotFoundException e8) {
            zzane.i(e8.getMessage());
            return false;
        }
    }

    public static boolean b(Context context, zzc zzcVar, zzt zztVar) {
        String str;
        int i8 = 0;
        if (zzcVar == null) {
            str = "No intent data for launcher overlay.";
        } else {
            zznk.a(context);
            Intent intent = zzcVar.f5114n;
            if (intent != null) {
                return a(context, intent, zztVar);
            }
            Intent intent2 = new Intent();
            if (!TextUtils.isEmpty(zzcVar.f5108h)) {
                if (TextUtils.isEmpty(zzcVar.f5109i)) {
                    intent2.setData(Uri.parse(zzcVar.f5108h));
                } else {
                    intent2.setDataAndType(Uri.parse(zzcVar.f5108h), zzcVar.f5109i);
                }
                intent2.setAction("android.intent.action.VIEW");
                if (!TextUtils.isEmpty(zzcVar.f5110j)) {
                    intent2.setPackage(zzcVar.f5110j);
                }
                if (!TextUtils.isEmpty(zzcVar.f5111k)) {
                    String[] strArrSplit = zzcVar.f5111k.split("/", 2);
                    if (strArrSplit.length < 2) {
                        String strValueOf = String.valueOf(zzcVar.f5111k);
                        zzane.i(strValueOf.length() != 0 ? "Could not parse component name from open GMSG: ".concat(strValueOf) : new String("Could not parse component name from open GMSG: "));
                        return false;
                    }
                    intent2.setClassName(strArrSplit[0], strArrSplit[1]);
                }
                String str2 = zzcVar.f5112l;
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        i8 = Integer.parseInt(str2);
                    } catch (NumberFormatException unused) {
                        zzane.i("Could not parse intent flags.");
                    }
                    intent2.addFlags(i8);
                }
                if (((Boolean) zzkb.g().c(zznk.f9447a4)).booleanValue()) {
                    intent2.addFlags(268435456);
                    intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
                } else {
                    if (((Boolean) zzkb.g().c(zznk.Z3)).booleanValue()) {
                        zzbv.f();
                        zzakk.M(context, intent2);
                    }
                }
                return a(context, intent2, zztVar);
            }
            str = "Open GMSG did not contain a URL.";
        }
        zzane.i(str);
        return false;
    }
}
