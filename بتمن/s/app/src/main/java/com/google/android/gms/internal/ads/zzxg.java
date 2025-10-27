package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzxg {
    private static String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    public static List<String> b(JSONObject jSONObject, String str) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i8 = 0; i8 < jSONArrayOptJSONArray.length(); i8++) {
            arrayList.add(jSONArrayOptJSONArray.getString(i8));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static void c(Context context, String str, zzajh zzajhVar, String str2, boolean z8, List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String str3 = z8 ? "1" : "0";
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strA = a(a(a(a(a(a(a(it.next(), "@gw_adlocid@", str2), "@gw_adnetrefresh@", str3), "@gw_qdata@", zzajhVar.f7948s.f9926i), "@gw_sdkver@", str), "@gw_sessid@", zzkb.d()), "@gw_seqnum@", zzajhVar.f7939j), "@gw_adnetstatus@", zzajhVar.f7951v);
            zzwx zzwxVar = zzajhVar.f7945p;
            if (zzwxVar != null) {
                strA = a(a(strA, "@gw_adnetid@", zzwxVar.f9898b), "@gw_allocid@", zzajhVar.f7945p.f9900d);
            }
            String strC = zzajb.c(strA, context);
            zzbv.f();
            zzakk.U(context, str, strC);
        }
    }

    public static void d(Context context, String str, List<String> list, String str2, zzaig zzaigVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (!TextUtils.isEmpty(str2) && zzamy.a()) {
            str2 = "fakeUserForAdDebugLog";
        }
        long jB = zzbv.m().b();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String strA = a(a(it.next(), "@gw_rwd_userid@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jB));
            if (zzaigVar != null) {
                strA = a(a(strA, "@gw_rwd_itm@", Uri.encode(zzaigVar.f7887g)), "@gw_rwd_amt@", Integer.toString(zzaigVar.f7888h));
            }
            zzbv.f();
            zzakk.U(context, str, strA);
        }
    }

    public static boolean e(String str, int[] iArr) {
        if (TextUtils.isEmpty(str) || iArr.length != 2) {
            return false;
        }
        String[] strArrSplit = str.split("x");
        if (strArrSplit.length != 2) {
            return false;
        }
        try {
            iArr[0] = Integer.parseInt(strArrSplit[0]);
            iArr[1] = Integer.parseInt(strArrSplit[1]);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
