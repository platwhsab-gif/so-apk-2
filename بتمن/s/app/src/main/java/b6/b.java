package b6;

import android.util.Log;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2959a = 8;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2960b = false;

    /* renamed from: c, reason: collision with root package name */
    private static int f2961c = 3;

    private static String a(Class cls) {
        return x(cls.getSimpleName());
    }

    private static void b(int i8, String str, String str2, Throwable th) {
        if (i8 == 2) {
            Log.v(str, str2, th);
            return;
        }
        if (i8 == 3) {
            Log.d(str, str2, th);
            return;
        }
        if (i8 == 4) {
            Log.i(str, str2, th);
        } else if (i8 == 5) {
            Log.w(str, str2, th);
        } else {
            if (i8 != 6) {
                return;
            }
            Log.e(str, str2, th);
        }
    }

    public static void c(Class cls, String str, Throwable th) {
        j(false, 6, a(cls), str, th);
    }

    public static void d(String str) {
        i(true, 3, o(), str);
    }

    public static void e(String str, String str2) {
        i(false, 6, x(str), str2);
    }

    public static void f(String str, String str2, Throwable th) {
        j(false, 6, x(str), str2, th);
    }

    public static void g(String str, Throwable th) {
        j(false, 6, o(), str, th);
    }

    public static void h(boolean z8) {
        int i8;
        if (z8) {
            f2960b = true;
            i8 = 3;
        } else {
            f2960b = false;
            i8 = 6;
        }
        f2961c = i8;
    }

    private static void i(boolean z8, int i8, String str, String str2) {
        j(z8, i8, str, str2, null);
    }

    private static void j(boolean z8, int i8, String str, String str2, Throwable th) {
        if (n(z8, i8)) {
            int i9 = 0;
            while (i9 <= str2.length() / 1000) {
                int i10 = i9 * 1000;
                i9++;
                int length = i9 * 1000;
                if (length > str2.length()) {
                    length = str2.length();
                }
                b(i8, str, str2.substring(i10, length), th);
            }
        }
    }

    public static void k(boolean z8, String str) {
        i(z8, 3, o(), str);
    }

    public static void l(boolean z8, String str, String str2) {
        i(z8, 3, x(str), str2);
    }

    private static boolean m() {
        return f2960b;
    }

    private static boolean n(boolean z8, int i8) {
        if (i8 >= 5) {
            return true;
        }
        return m() && !z8 && f2961c <= i8;
    }

    private static String o() {
        return x("");
    }

    public static void p(String str) {
        i(false, 6, o(), str);
    }

    public static void q(String str, String str2) {
        i(false, 5, x(str), str2);
    }

    public static void r(String str, String str2, Throwable th) {
        j(false, 5, x(str), str2, th);
    }

    public static void s(boolean z8, String str) {
        i(z8, 4, o(), str);
    }

    public static void t(boolean z8, String str, String str2) {
        i(z8, 4, x(str), str2);
    }

    public static void u(String str) {
        i(true, 4, o(), str);
    }

    public static void v(boolean z8, String str, String str2) {
        i(z8, 2, x(str), str2);
    }

    public static void w(String str) {
        i(false, 5, o(), str);
    }

    private static String x(String str) {
        StringBuilder sb;
        int length = str.length();
        int i8 = 23 - f2959a;
        if (length > i8) {
            sb = new StringBuilder();
            sb.append("TAP_SDK_");
            str = str.substring(0, i8 - 1);
        } else {
            sb = new StringBuilder();
            sb.append("TAP_SDK_");
        }
        sb.append(str);
        return sb.toString();
    }
}
