package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public class zzane {
    public static void a(String str) {
        if (b(6)) {
            Log.e("Ads", str);
        }
    }

    public static boolean b(int i8) {
        return i8 >= 5 || Log.isLoggable("Ads", i8);
    }

    public static void c(String str, Throwable th) {
        if (b(3)) {
            Log.d("Ads", str, th);
        }
    }

    public static void d(String str, Throwable th) {
        if (b(6)) {
            Log.e("Ads", str, th);
        }
    }

    public static void e(String str, Throwable th) {
        if (b(5)) {
            Log.w("Ads", str, th);
        }
    }

    public static void f(String str) {
        if (b(3)) {
            Log.d("Ads", str);
        }
    }

    public static void g(String str, Throwable th) {
        if (b(5)) {
            String strJ = j(str);
            if (th != null) {
                e(strJ, th);
            } else {
                i(strJ);
            }
        }
    }

    public static void h(String str) {
        if (b(4)) {
            Log.i("Ads", str);
        }
    }

    public static void i(String str) {
        if (b(5)) {
            Log.w("Ads", str);
        }
    }

    @VisibleForTesting
    private static String j(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4) {
            return str;
        }
        int lineNumber = stackTrace[3].getLineNumber();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13);
        sb.append(str);
        sb.append(" @");
        sb.append(lineNumber);
        return sb.toString();
    }

    public static void k(String str) {
        g(str, null);
    }
}
