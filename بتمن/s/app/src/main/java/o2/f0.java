package o2;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f15166a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f15167b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    public static String a(long j8, long j9) {
        if (j8 == 0 && j9 == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(j8);
        sb.append("-");
        if (j9 != -1) {
            sb.append((j8 + j9) - 1);
        }
        return sb.toString();
    }

    public static long b(String str, String str2) {
        long j8;
        if (TextUtils.isEmpty(str)) {
            j8 = -1;
        } else {
            try {
                j8 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                p2.r.c("HttpUtil", "Unexpected Content-Length [" + str + "]");
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j8;
        }
        Matcher matcher = f15166a.matcher(str2);
        if (!matcher.matches()) {
            return j8;
        }
        try {
            long j9 = (Long.parseLong((String) p2.a.e(matcher.group(2))) - Long.parseLong((String) p2.a.e(matcher.group(1)))) + 1;
            if (j8 < 0) {
                return j9;
            }
            if (j8 == j9) {
                return j8;
            }
            p2.r.i("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j8, j9);
        } catch (NumberFormatException unused2) {
            p2.r.c("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j8;
        }
    }

    public static long c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f15167b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) p2.a.e(matcher.group(1)));
        }
        return -1L;
    }
}
