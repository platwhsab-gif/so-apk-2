package com.google.firebase.messaging;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
final class c {

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicInteger f10579c = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* renamed from: a, reason: collision with root package name */
    private final Context f10580a;

    /* renamed from: b, reason: collision with root package name */
    private Bundle f10581b;

    public c(Context context) {
        this.f10580a = context.getApplicationContext();
    }

    static String a(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    private static void b(Intent intent, Bundle bundle) {
        for (String str : bundle.keySet()) {
            if (str.startsWith("google.c.a.") || str.equals("from")) {
                intent.putExtra(str, bundle.getString(str));
            }
        }
    }

    private final Bundle c() {
        Bundle bundle;
        Bundle bundle2 = this.f10581b;
        if (bundle2 != null) {
            return bundle2;
        }
        ApplicationInfo applicationInfo = null;
        try {
            applicationInfo = this.f10580a.getPackageManager().getApplicationInfo(this.f10580a.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
            return Bundle.EMPTY;
        }
        this.f10581b = bundle;
        return bundle;
    }

    static String d(Bundle bundle, String str) {
        String strValueOf = String.valueOf(str);
        return a(bundle, "_loc_key".length() != 0 ? strValueOf.concat("_loc_key") : new String(strValueOf));
    }

    @TargetApi(26)
    private final boolean e(int i8) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(this.f10580a.getResources().getDrawable(i8, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            StringBuilder sb = new StringBuilder(77);
            sb.append("Adaptive icons cannot be used in notifications. Ignoring icon id: ");
            sb.append(i8);
            Log.e("FirebaseMessaging", sb.toString());
            return false;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Object[] f(Bundle bundle, String str) {
        String strValueOf = String.valueOf(str);
        String strA = a(bundle, "_loc_args".length() != 0 ? strValueOf.concat("_loc_args") : new String(strValueOf));
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(strA);
            int length = jSONArray.length();
            String[] strArr = new String[length];
            for (int i8 = 0; i8 < length; i8++) {
                strArr[i8] = jSONArray.opt(i8);
            }
            return strArr;
        } catch (JSONException unused) {
            String strValueOf2 = String.valueOf(str);
            String strSubstring = ("_loc_args".length() != 0 ? strValueOf2.concat("_loc_args") : new String(strValueOf2)).substring(6);
            StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 41 + String.valueOf(strA).length());
            sb.append("Malformed ");
            sb.append(strSubstring);
            sb.append(": ");
            sb.append(strA);
            sb.append("  Default value will be used.");
            Log.w("FirebaseMessaging", sb.toString());
            return null;
        }
    }

    private final String g(Bundle bundle, String str) {
        String strA = a(bundle, str);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strD = d(bundle, str);
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        Resources resources = this.f10580a.getResources();
        int identifier = resources.getIdentifier(strD, "string", this.f10580a.getPackageName());
        if (identifier == 0) {
            String strValueOf = String.valueOf(str);
            String strSubstring = ("_loc_key".length() != 0 ? strValueOf.concat("_loc_key") : new String(strValueOf)).substring(6);
            StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 49 + String.valueOf(strD).length());
            sb.append(strSubstring);
            sb.append(" resource not found: ");
            sb.append(strD);
            sb.append(" Default value will be used.");
            Log.w("FirebaseMessaging", sb.toString());
            return null;
        }
        Object[] objArrF = f(bundle, str);
        if (objArrF == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrF);
        } catch (MissingFormatArgumentException e8) {
            String string = Arrays.toString(objArrF);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strD).length() + 58 + String.valueOf(string).length());
            sb2.append("Missing format argument for ");
            sb2.append(strD);
            sb2.append(": ");
            sb2.append(string);
            sb2.append(" Default value will be used.");
            Log.w("FirebaseMessaging", sb2.toString(), e8);
            return null;
        }
    }

    static boolean h(Bundle bundle) {
        return "1".equals(a(bundle, "gcm.n.e")) || a(bundle, "gcm.n.icon") != null;
    }

    static Uri i(Bundle bundle) {
        String strA = a(bundle, "gcm.n.link_android");
        if (TextUtils.isEmpty(strA)) {
            strA = a(bundle, "gcm.n.link");
        }
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return Uri.parse(strA);
    }

    static String k(Bundle bundle) {
        String strA = a(bundle, "gcm.n.sound2");
        return TextUtils.isEmpty(strA) ? a(bundle, "gcm.n.sound") : strA;
    }

    private final Integer l(String str) {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
                sb.append("Color ");
                sb.append(str);
                sb.append(" not valid. Notification will use default color.");
                Log.w("FirebaseMessaging", sb.toString());
            }
        }
        int i8 = c().getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i8 != 0) {
            try {
                return Integer.valueOf(androidx.core.content.a.c(this.f10580a, i8));
            } catch (Resources.NotFoundException unused2) {
                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[EDGE_INSN: B:133:0x0060->B:20:0x0060 BREAK  A[LOOP:0: B:13:0x0048->B:134:?]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean j(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.c.j(android.os.Bundle):boolean");
    }
}
