package ir.tapsell.sdk;

import android.app.Application;
import android.content.Context;
import ir.tapsell.sdk.advertiser.TapsellShowListenerManager;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Tapsell implements NoProguard {
    @Deprecated
    public static void clearBandwidthUsageConstrains() {
    }

    public static String getVastTag(String str) {
        return getVastTag(str, null);
    }

    public static String getVastTag(String str, HashMap<String, String> map) {
        return b.c(str, map);
    }

    public static String getVersion() {
        return b.p();
    }

    public static void initialize(Application application, String str) {
        b.q(application, str, "-");
    }

    public static void initializeWithStackTrace(Application application, String str, String str2) {
        b.e(application, str, "-", str2);
    }

    public static boolean isDebugMode(Context context) {
        return b.t(context);
    }

    public static void requestAd(Context context, String str) {
        b.h(context, str, null, null);
    }

    public static void requestAd(Context context, String str, TapsellAdRequestOptions tapsellAdRequestOptions) {
        b.h(context, str, tapsellAdRequestOptions, null);
    }

    public static void requestAd(Context context, String str, TapsellAdRequestOptions tapsellAdRequestOptions, TapsellAdRequestListener tapsellAdRequestListener) {
        b.h(context, str, tapsellAdRequestOptions, tapsellAdRequestListener);
    }

    public static void requestAd(Context context, String str, HashMap<String, String> map, TapsellAdRequestOptions tapsellAdRequestOptions, TapsellAdRequestListener tapsellAdRequestListener) {
        b.j(context, str, map, tapsellAdRequestOptions, tapsellAdRequestListener);
    }

    public static void setAdvertisingId(String str) {
        b.l(str);
    }

    public static void setDebugMode(Context context, boolean z8) {
        b.k(context, z8);
    }

    public static void setGDPRConsent(boolean z8, Context context) {
        b.m(z8, context);
    }

    @Deprecated
    public static void setMaxAllowedBandwidthUsage(int i8) {
    }

    @Deprecated
    public static void setMaxAllowedBandwidthUsagePercentage(int i8) {
    }

    @Deprecated
    public static void setRewardListener(TapsellRewardListener tapsellRewardListener) {
        TapsellShowListenerManager.getInstance().setAdRewardCallback(tapsellRewardListener);
    }

    public static void showAd(Context context, String str, String str2, TapsellShowOptions tapsellShowOptions) {
        showAd(context, str, str2, tapsellShowOptions, null);
    }

    public static void showAd(Context context, String str, String str2, TapsellShowOptions tapsellShowOptions, TapsellAdShowListener tapsellAdShowListener) {
        b.i(context, str, str2, tapsellShowOptions, tapsellAdShowListener);
    }
}
