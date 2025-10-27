package ir.tapsell.sdk.utils;

import android.util.Base64;

/* loaded from: classes.dex */
public class b {
    public static String a(int i8, String str) {
        return i8 != 1 ? i8 != 3 ? "" : c(str) : b(str);
    }

    private static String b(String str) {
        return Base64.encodeToString(str.getBytes("UTF-8"), 0);
    }

    public static String c(String str) {
        String string = new StringBuffer(b(str)).reverse().toString();
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < string.length(); i8++) {
            sb.append((char) (string.charAt(i8) + '\r'));
        }
        return sb.toString();
    }
}
