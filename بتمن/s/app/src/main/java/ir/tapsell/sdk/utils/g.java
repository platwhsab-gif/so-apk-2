package ir.tapsell.sdk.utils;

import android.content.pm.PackageManager;
import android.text.Html;
import ir.tapsell.sdk.models.responseModels.SdkConfigurationResponseModel;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class g {
    public static String a(String str) {
        return str == null ? "" : Html.fromHtml(str).toString();
    }

    public static String b(Map<String, String> map) throws UnsupportedEncodingException {
        if (map == null) {
            return "";
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        StringBuilder sb = new StringBuilder();
        String str = "?";
        while (true) {
            sb.append(str);
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                sb.append(URLEncoder.encode(next.getKey(), "UTF-8"));
                sb.append("=");
                String value = next.getValue();
                String value2 = next.getValue();
                if (value != null) {
                    value2 = URLEncoder.encode(value2, "UTF-8");
                }
                sb.append(value2);
                if (it.hasNext()) {
                    break;
                }
            }
            return sb.toString();
            str = "&";
        }
    }

    public static void c() {
        String tapsellLatestSdkVersion;
        SdkConfigurationResponseModel sdkConfigurationResponseModelI = i();
        if (sdkConfigurationResponseModelI == null || (tapsellLatestSdkVersion = sdkConfigurationResponseModelI.getTapsellLatestSdkVersion()) == null || tapsellLatestSdkVersion.isEmpty() || "4.7.5-rc01".equals(tapsellLatestSdkVersion)) {
            return;
        }
        b6.b.p("Tapsell SDK is outdated! Latest version is " + tapsellLatestSdkVersion + ". Please update.");
    }

    public static boolean d(String str, PackageManager packageManager) {
        try {
            packageManager.getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static String e() {
        SdkConfigurationResponseModel sdkConfigurationResponseModelI = i();
        return (sdkConfigurationResponseModelI == null || sdkConfigurationResponseModelI.getSspAsset() == null) ? "" : sdkConfigurationResponseModelI.getSspAsset().getLogoUrl();
    }

    public static String f(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt <= 31 || iCodePointAt >= 127) {
                v7.c cVar = new v7.c();
                cVar.s0(str, 0, iCharCount);
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (iCodePointAt2 > 31 && iCodePointAt2 < 127) {
                        cVar.t0(iCodePointAt2);
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return cVar.Z();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    public static String g() {
        SdkConfigurationResponseModel sdkConfigurationResponseModelI = i();
        return (sdkConfigurationResponseModelI == null || sdkConfigurationResponseModelI.getSspAsset() == null) ? "" : sdkConfigurationResponseModelI.getSspAsset().getPlayVideoIconUrl();
    }

    public static boolean h(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static SdkConfigurationResponseModel i() {
        if (ir.tapsell.sdk.c.G().L()) {
            return null;
        }
        return ir.tapsell.sdk.c.G().J();
    }
}
