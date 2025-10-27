package m2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.a0;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
final class c {

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f14620c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f14621d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a, reason: collision with root package name */
    private final a0 f14622a = new a0();

    /* renamed from: b, reason: collision with root package name */
    private final StringBuilder f14623b = new StringBuilder();

    private void a(d dVar, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f14620c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                dVar.z((String) p2.a.e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrQ0 = m0.Q0(str, "\\.");
        String str2 = strArrQ0[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            dVar.y(str2.substring(0, iIndexOf2));
            dVar.x(str2.substring(iIndexOf2 + 1));
        } else {
            dVar.y(str2);
        }
        if (strArrQ0.length > 1) {
            dVar.w((String[]) m0.H0(strArrQ0, 1, strArrQ0.length));
        }
    }

    private static boolean b(a0 a0Var) {
        int iE = a0Var.e();
        int iF = a0Var.f();
        byte[] bArrD = a0Var.d();
        if (iE + 2 > iF) {
            return false;
        }
        int i8 = iE + 1;
        if (bArrD[iE] != 47) {
            return false;
        }
        int i9 = i8 + 1;
        if (bArrD[i8] != 42) {
            return false;
        }
        while (true) {
            int i10 = i9 + 1;
            if (i10 >= iF) {
                a0Var.P(iF - a0Var.e());
                return true;
            }
            if (((char) bArrD[i9]) == '*' && ((char) bArrD[i10]) == '/') {
                i9 = i10 + 1;
                iF = i9;
            } else {
                i9 = i10;
            }
        }
    }

    private static boolean c(a0 a0Var) {
        char cK = k(a0Var, a0Var.e());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        a0Var.P(1);
        return true;
    }

    private static void e(String str, d dVar) {
        int i8;
        Matcher matcher = f14621d.matcher(s2.b.e(str));
        if (!matcher.matches()) {
            r.i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        i8 = 2;
        String str2 = (String) p2.a.e(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                i8 = 3;
            case "em":
                dVar.t(i8);
                dVar.s(Float.parseFloat((String) p2.a.e(matcher.group(1))));
                return;
            case "px":
                dVar.t(1);
                dVar.s(Float.parseFloat((String) p2.a.e(matcher.group(1))));
                return;
            default:
                throw new IllegalStateException();
        }
    }

    private static String f(a0 a0Var, StringBuilder sb) {
        boolean z8 = false;
        sb.setLength(0);
        int iE = a0Var.e();
        int iF = a0Var.f();
        while (iE < iF && !z8) {
            char c8 = (char) a0Var.d()[iE];
            if ((c8 < 'A' || c8 > 'Z') && ((c8 < 'a' || c8 > 'z') && !((c8 >= '0' && c8 <= '9') || c8 == '#' || c8 == '-' || c8 == '.' || c8 == '_'))) {
                z8 = true;
            } else {
                iE++;
                sb.append(c8);
            }
        }
        a0Var.P(iE - a0Var.e());
        return sb.toString();
    }

    static String g(a0 a0Var, StringBuilder sb) {
        n(a0Var);
        if (a0Var.a() == 0) {
            return null;
        }
        String strF = f(a0Var, sb);
        if (!"".equals(strF)) {
            return strF;
        }
        return "" + ((char) a0Var.C());
    }

    private static String h(a0 a0Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z8 = false;
        while (!z8) {
            int iE = a0Var.e();
            String strG = g(a0Var, sb);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                a0Var.O(iE);
                z8 = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    private static String i(a0 a0Var, StringBuilder sb) {
        n(a0Var);
        if (a0Var.a() < 5 || !"::cue".equals(a0Var.z(5))) {
            return null;
        }
        int iE = a0Var.e();
        String strG = g(a0Var, sb);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            a0Var.O(iE);
            return "";
        }
        String strL = "(".equals(strG) ? l(a0Var) : null;
        if (")".equals(g(a0Var, sb))) {
            return strL;
        }
        return null;
    }

    private static void j(a0 a0Var, d dVar, StringBuilder sb) {
        n(a0Var);
        String strF = f(a0Var, sb);
        if (!"".equals(strF) && ":".equals(g(a0Var, sb))) {
            n(a0Var);
            String strH = h(a0Var, sb);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iE = a0Var.e();
            String strG = g(a0Var, sb);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    a0Var.O(iE);
                }
            }
            if ("color".equals(strF)) {
                dVar.q(p2.f.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                dVar.n(p2.f.b(strH));
                return;
            }
            boolean z8 = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    dVar.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        dVar.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z8 = false;
                }
                dVar.p(z8);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    dVar.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                dVar.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    dVar.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    dVar.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, dVar);
            }
        }
    }

    private static char k(a0 a0Var, int i8) {
        return (char) a0Var.d()[i8];
    }

    private static String l(a0 a0Var) {
        int iE = a0Var.e();
        int iF = a0Var.f();
        boolean z8 = false;
        while (iE < iF && !z8) {
            int i8 = iE + 1;
            z8 = ((char) a0Var.d()[iE]) == ')';
            iE = i8;
        }
        return a0Var.z((iE - 1) - a0Var.e()).trim();
    }

    static void m(a0 a0Var) {
        while (!TextUtils.isEmpty(a0Var.o())) {
        }
    }

    static void n(a0 a0Var) {
        while (true) {
            for (boolean z8 = true; a0Var.a() > 0 && z8; z8 = false) {
                if (c(a0Var) || b(a0Var)) {
                    break;
                }
            }
            return;
        }
    }

    public List<d> d(a0 a0Var) {
        this.f14623b.setLength(0);
        int iE = a0Var.e();
        m(a0Var);
        this.f14622a.M(a0Var.d(), a0Var.e());
        this.f14622a.O(iE);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f14622a, this.f14623b);
            if (strI == null || !"{".equals(g(this.f14622a, this.f14623b))) {
                return arrayList;
            }
            d dVar = new d();
            a(dVar, strI);
            String str = null;
            boolean z8 = false;
            while (!z8) {
                int iE2 = this.f14622a.e();
                String strG = g(this.f14622a, this.f14623b);
                boolean z9 = strG == null || "}".equals(strG);
                if (!z9) {
                    this.f14622a.O(iE2);
                    j(this.f14622a, dVar, this.f14623b);
                }
                str = strG;
                z8 = z9;
            }
            if ("}".equals(str)) {
                arrayList.add(dVar);
            }
        }
    }
}
