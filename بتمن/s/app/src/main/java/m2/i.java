package m2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.a0;
import p2.m0;
import v0.m2;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f14671a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(a0 a0Var) {
        String strO;
        while (true) {
            String strO2 = a0Var.o();
            if (strO2 == null) {
                return null;
            }
            if (f14671a.matcher(strO2).matches()) {
                do {
                    strO = a0Var.o();
                    if (strO != null) {
                    }
                } while (!strO.isEmpty());
            } else {
                Matcher matcher = f.f14644a.matcher(strO2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(a0 a0Var) {
        String strO = a0Var.o();
        return strO != null && strO.startsWith("WEBVTT");
    }

    public static float c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) throws NumberFormatException {
        String[] strArrR0 = m0.R0(str, "\\.");
        long j8 = 0;
        for (String str2 : m0.Q0(strArrR0[0], ":")) {
            j8 = (j8 * 60) + Long.parseLong(str2);
        }
        long j9 = j8 * 1000;
        if (strArrR0.length == 2) {
            j9 += Long.parseLong(strArrR0[1]);
        }
        return j9 * 1000;
    }

    public static void e(a0 a0Var) throws m2 {
        int iE = a0Var.e();
        if (b(a0Var)) {
            return;
        }
        a0Var.O(iE);
        throw m2.a("Expected WEBVTT. Got " + a0Var.o(), null);
    }
}
