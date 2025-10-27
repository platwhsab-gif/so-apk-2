package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzarx {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f8320a = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f8321b = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);

    public static String a(String str, String... strArr) {
        if (strArr.length == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        Matcher matcher = f8320a.matcher(str);
        int i8 = 0;
        if (matcher.find()) {
            int iEnd = matcher.end();
            sb.append(str.substring(0, iEnd));
            int length = strArr.length;
            while (i8 < length) {
                String str2 = strArr[i8];
                if (str2 != null) {
                    sb.append(str2);
                }
                i8++;
            }
            str = str.substring(iEnd);
        } else if (!f8321b.matcher(str).find()) {
            int length2 = strArr.length;
            while (i8 < length2) {
                String str3 = strArr[i8];
                if (str3 != null) {
                    sb.append(str3);
                }
                i8++;
            }
        }
        sb.append(str);
        return sb.toString();
    }

    public static String b() {
        String str = (String) zzkb.g().c(zznk.f9473f0);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", str);
            jSONObject.put("sdk", "Google Mobile Ads");
            jSONObject.put("sdkVersion", "12.4.51-000");
            return "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
        } catch (JSONException e8) {
            zzane.e("Unable to build MRAID_ENV", e8);
            return null;
        }
    }
}
