package o7;

import java.util.List;
import okhttp3.b0;
import okhttp3.l;
import okhttp3.r;
import okhttp3.s;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static final v7.f f15422a = v7.f.m("\"\\");

    /* renamed from: b, reason: collision with root package name */
    private static final v7.f f15423b = v7.f.m("\t ,=");

    public static long a(r rVar) {
        return h(rVar.c("Content-Length"));
    }

    public static long b(b0 b0Var) {
        return a(b0Var.o());
    }

    public static boolean c(b0 b0Var) {
        if (b0Var.F().f().equals("HEAD")) {
            return false;
        }
        int iE = b0Var.e();
        return (((iE >= 100 && iE < 200) || iE == 204 || iE == 304) && b(b0Var) == -1 && !"chunked".equalsIgnoreCase(b0Var.h("Transfer-Encoding"))) ? false : true;
    }

    public static int d(String str, int i8) {
        try {
            long j8 = Long.parseLong(str);
            if (j8 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j8 < 0) {
                return 0;
            }
            return (int) j8;
        } catch (NumberFormatException unused) {
            return i8;
        }
    }

    public static void e(l lVar, s sVar, r rVar) {
        if (lVar == l.f15645a) {
            return;
        }
        List<okhttp3.k> listF = okhttp3.k.f(sVar, rVar);
        if (listF.isEmpty()) {
            return;
        }
        lVar.a(sVar, listF);
    }

    public static int f(String str, int i8, String str2) {
        while (i8 < str.length() && str2.indexOf(str.charAt(i8)) == -1) {
            i8++;
        }
        return i8;
    }

    public static int g(String str, int i8) {
        char cCharAt;
        while (i8 < str.length() && ((cCharAt = str.charAt(i8)) == ' ' || cCharAt == '\t')) {
            i8++;
        }
        return i8;
    }

    private static long h(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }
}
