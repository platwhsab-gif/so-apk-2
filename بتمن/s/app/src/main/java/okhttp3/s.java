package okhttp3;

import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: j, reason: collision with root package name */
    private static final char[] f15668j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    final String f15669a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15670b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15671c;

    /* renamed from: d, reason: collision with root package name */
    final String f15672d;

    /* renamed from: e, reason: collision with root package name */
    final int f15673e;

    /* renamed from: f, reason: collision with root package name */
    private final List<String> f15674f;

    /* renamed from: g, reason: collision with root package name */
    private final List<String> f15675g;

    /* renamed from: h, reason: collision with root package name */
    private final String f15676h;

    /* renamed from: i, reason: collision with root package name */
    private final String f15677i;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        String f15678a;

        /* renamed from: d, reason: collision with root package name */
        String f15681d;

        /* renamed from: f, reason: collision with root package name */
        final List<String> f15683f;

        /* renamed from: g, reason: collision with root package name */
        List<String> f15684g;

        /* renamed from: h, reason: collision with root package name */
        String f15685h;

        /* renamed from: b, reason: collision with root package name */
        String f15679b = "";

        /* renamed from: c, reason: collision with root package name */
        String f15680c = "";

        /* renamed from: e, reason: collision with root package name */
        int f15682e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f15683f = arrayList;
            arrayList.add("");
        }

        private static String d(String str, int i8, int i9) {
            return l7.c.d(s.t(str, i8, i9, false));
        }

        private boolean h(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean i(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private static int k(String str, int i8, int i9) {
            int i10;
            try {
                i10 = Integer.parseInt(s.a(str, i8, i9, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i10 <= 0 || i10 > 65535) {
                return -1;
            }
            return i10;
        }

        private void m() {
            if (!this.f15683f.remove(r0.size() - 1).isEmpty() || this.f15683f.isEmpty()) {
                this.f15683f.add("");
            } else {
                this.f15683f.set(r0.size() - 1, "");
            }
        }

        private static int o(String str, int i8, int i9) {
            while (i8 < i9) {
                char cCharAt = str.charAt(i8);
                if (cCharAt == ':') {
                    return i8;
                }
                if (cCharAt == '[') {
                    do {
                        i8++;
                        if (i8 < i9) {
                        }
                    } while (str.charAt(i8) != ']');
                }
                i8++;
            }
            return i9;
        }

        private void p(String str, int i8, int i9, boolean z8, boolean z9) {
            String strA = s.a(str, i8, i9, " \"<>^`{}|/\\?#", z9, false, false, true, null);
            if (h(strA)) {
                return;
            }
            if (i(strA)) {
                m();
                return;
            }
            if (this.f15683f.get(r11.size() - 1).isEmpty()) {
                this.f15683f.set(r11.size() - 1, strA);
            } else {
                this.f15683f.add(strA);
            }
            if (z8) {
                this.f15683f.add("");
            }
        }

        private void r(String str, int i8, int i9) {
            if (i8 == i9) {
                return;
            }
            char cCharAt = str.charAt(i8);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f15683f.clear();
                this.f15683f.add("");
                i8++;
            } else {
                List<String> list = this.f15683f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i10 = i8;
                if (i10 >= i9) {
                    return;
                }
                i8 = l7.c.n(str, i10, i9, "/\\");
                boolean z8 = i8 < i9;
                p(str, i10, i8, z8, true);
                if (z8) {
                    i8++;
                }
            }
        }

        private static int t(String str, int i8, int i9) {
            if (i9 - i8 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i8);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i8++;
                    if (i8 >= i9) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i8);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i8;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private static int u(String str, int i8, int i9) {
            int i10 = 0;
            while (i8 < i9) {
                char cCharAt = str.charAt(i8);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i10++;
                i8++;
            }
            return i10;
        }

        public a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.f15684g == null) {
                this.f15684g = new ArrayList();
            }
            this.f15684g.add(s.b(str, " \"'<>#&=", true, false, true, true));
            this.f15684g.add(str2 != null ? s.b(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        public a b(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (this.f15684g == null) {
                this.f15684g = new ArrayList();
            }
            this.f15684g.add(s.b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            this.f15684g.add(str2 != null ? s.b(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
            return this;
        }

        public s c() {
            if (this.f15678a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f15681d != null) {
                return new s(this);
            }
            throw new IllegalStateException("host == null");
        }

        int e() {
            int i8 = this.f15682e;
            return i8 != -1 ? i8 : s.e(this.f15678a);
        }

        public a f(String str) {
            this.f15684g = str != null ? s.A(s.b(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public a g(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strD = d(str, 0, str.length());
            if (strD != null) {
                this.f15681d = strD;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        a j(s sVar, String str) {
            int iN;
            int i8;
            int iD = l7.c.D(str, 0, str.length());
            int iE = l7.c.E(str, iD, str.length());
            int iT = t(str, iD, iE);
            if (iT != -1) {
                if (str.regionMatches(true, iD, "https:", 0, 6)) {
                    this.f15678a = "https";
                    iD += 6;
                } else {
                    if (!str.regionMatches(true, iD, "http:", 0, 5)) {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, iT) + "'");
                    }
                    this.f15678a = "http";
                    iD += 5;
                }
            } else {
                if (sVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f15678a = sVar.f15669a;
            }
            int iU = u(str, iD, iE);
            char c8 = '?';
            char c9 = '#';
            if (iU >= 2 || sVar == null || !sVar.f15669a.equals(this.f15678a)) {
                int i9 = iD + iU;
                boolean z8 = false;
                boolean z9 = false;
                while (true) {
                    iN = l7.c.n(str, i9, iE, "@/\\?#");
                    char cCharAt = iN != iE ? str.charAt(iN) : (char) 65535;
                    if (cCharAt == 65535 || cCharAt == c9 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c8) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z8) {
                            i8 = iN;
                            this.f15680c += "%40" + s.a(str, i9, i8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        } else {
                            int iM = l7.c.m(str, i9, iN, ':');
                            i8 = iN;
                            String strA = s.a(str, i9, iM, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z9) {
                                strA = this.f15679b + "%40" + strA;
                            }
                            this.f15679b = strA;
                            if (iM != i8) {
                                this.f15680c = s.a(str, iM + 1, i8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z8 = true;
                            }
                            z9 = true;
                        }
                        i9 = i8 + 1;
                    }
                    c8 = '?';
                    c9 = '#';
                }
                int iO = o(str, i9, iN);
                int i10 = iO + 1;
                if (i10 < iN) {
                    this.f15681d = d(str, i9, iO);
                    int iK = k(str, i10, iN);
                    this.f15682e = iK;
                    if (iK == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i10, iN) + '\"');
                    }
                } else {
                    this.f15681d = d(str, i9, iO);
                    this.f15682e = s.e(this.f15678a);
                }
                if (this.f15681d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i9, iO) + '\"');
                }
                iD = iN;
            } else {
                this.f15679b = sVar.k();
                this.f15680c = sVar.g();
                this.f15681d = sVar.f15672d;
                this.f15682e = sVar.f15673e;
                this.f15683f.clear();
                this.f15683f.addAll(sVar.i());
                if (iD == iE || str.charAt(iD) == '#') {
                    f(sVar.j());
                }
            }
            int iN2 = l7.c.n(str, iD, iE, "?#");
            r(str, iD, iN2);
            if (iN2 < iE && str.charAt(iN2) == '?') {
                int iM2 = l7.c.m(str, iN2, iE, '#');
                this.f15684g = s.A(s.a(str, iN2 + 1, iM2, " \"'<>#", true, false, true, true, null));
                iN2 = iM2;
            }
            if (iN2 < iE && str.charAt(iN2) == '#') {
                this.f15685h = s.a(str, 1 + iN2, iE, "", true, false, false, false, null);
            }
            return this;
        }

        public a l(String str) {
            if (str == null) {
                throw new NullPointerException("password == null");
            }
            this.f15680c = s.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public a n(int i8) {
            if (i8 > 0 && i8 <= 65535) {
                this.f15682e = i8;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i8);
        }

        a q() {
            int size = this.f15683f.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f15683f.set(i8, s.b(this.f15683f.get(i8), "[]", true, true, false, true));
            }
            List<String> list = this.f15684g;
            if (list != null) {
                int size2 = list.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    String str = this.f15684g.get(i9);
                    if (str != null) {
                        this.f15684g.set(i9, s.b(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f15685h;
            if (str2 != null) {
                this.f15685h = s.b(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public a s(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            String str2 = "http";
            if (!str.equalsIgnoreCase("http")) {
                str2 = "https";
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
            }
            this.f15678a = str2;
            return this;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            String str2 = this.f15678a;
            if (str2 != null) {
                sb.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb.append(str);
            if (!this.f15679b.isEmpty() || !this.f15680c.isEmpty()) {
                sb.append(this.f15679b);
                if (!this.f15680c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f15680c);
                }
                sb.append('@');
            }
            String str3 = this.f15681d;
            if (str3 != null) {
                if (str3.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f15681d);
                    sb.append(']');
                } else {
                    sb.append(this.f15681d);
                }
            }
            if (this.f15682e != -1 || this.f15678a != null) {
                int iE = e();
                String str4 = this.f15678a;
                if (str4 == null || iE != s.e(str4)) {
                    sb.append(':');
                    sb.append(iE);
                }
            }
            s.s(sb, this.f15683f);
            if (this.f15684g != null) {
                sb.append('?');
                s.o(sb, this.f15684g);
            }
            if (this.f15685h != null) {
                sb.append('#');
                sb.append(this.f15685h);
            }
            return sb.toString();
        }

        public a v(String str) {
            if (str == null) {
                throw new NullPointerException("username == null");
            }
            this.f15679b = s.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }
    }

    s(a aVar) {
        this.f15669a = aVar.f15678a;
        this.f15670b = u(aVar.f15679b, false);
        this.f15671c = u(aVar.f15680c, false);
        this.f15672d = aVar.f15681d;
        this.f15673e = aVar.e();
        this.f15674f = v(aVar.f15683f, false);
        List<String> list = aVar.f15684g;
        this.f15675g = list != null ? v(list, true) : null;
        String str = aVar.f15685h;
        this.f15676h = str != null ? u(str, false) : null;
        this.f15677i = aVar.toString();
    }

    static List<String> A(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 <= str.length()) {
            int iIndexOf = str.indexOf(38, i8);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i8);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i8, iIndexOf));
                strSubstring = null;
            } else {
                arrayList.add(str.substring(i8, iIndexOf2));
                strSubstring = str.substring(iIndexOf2 + 1, iIndexOf);
            }
            arrayList.add(strSubstring);
            i8 = iIndexOf + 1;
        }
        return arrayList;
    }

    static String a(String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11, Charset charset) {
        int iCharCount = i8;
        while (iCharCount < i9) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || (iCodePointAt >= 128 && z11)) {
                v7.c cVar = new v7.c();
                cVar.s0(str, i8, iCharCount);
                d(cVar, str, iCharCount, i9, str2, z8, z9, z10, z11, charset);
                return cVar.Z();
            }
            if (str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z8 || (z9 && !x(str, iCharCount, i9)))) || (iCodePointAt == 43 && z10))) {
                v7.c cVar2 = new v7.c();
                cVar2.s0(str, i8, iCharCount);
                d(cVar2, str, iCharCount, i9, str2, z8, z9, z10, z11, charset);
                return cVar2.Z();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i8, i9);
    }

    static String b(String str, String str2, boolean z8, boolean z9, boolean z10, boolean z11) {
        return a(str, 0, str.length(), str2, z8, z9, z10, z11, null);
    }

    static String c(String str, String str2, boolean z8, boolean z9, boolean z10, boolean z11, Charset charset) {
        return a(str, 0, str.length(), str2, z8, z9, z10, z11, charset);
    }

    static void d(v7.c cVar, String str, int i8, int i9, String str2, boolean z8, boolean z9, boolean z10, boolean z11, Charset charset) {
        v7.c cVar2 = null;
        while (i8 < i9) {
            int iCodePointAt = str.codePointAt(i8);
            if (!z8 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z10) {
                    cVar.v(z8 ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z11) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z8 || (z9 && !x(str, i8, i9)))))) {
                    if (cVar2 == null) {
                        cVar2 = new v7.c();
                    }
                    if (charset == null || charset.equals(l7.c.f14414j)) {
                        cVar2.t0(iCodePointAt);
                    } else {
                        cVar2.q0(str, i8, Character.charCount(iCodePointAt) + i8, charset);
                    }
                    while (!cVar2.m()) {
                        int i10 = cVar2.readByte() & 255;
                        cVar.n(37);
                        char[] cArr = f15668j;
                        cVar.n(cArr[(i10 >> 4) & 15]);
                        cVar.n(cArr[i10 & 15]);
                    }
                } else {
                    cVar.t0(iCodePointAt);
                }
            }
            i8 += Character.charCount(iCodePointAt);
        }
    }

    public static int e(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static s l(String str) {
        return new a().j(null, str).c();
    }

    static void o(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8 += 2) {
            String str = list.get(i8);
            String str2 = list.get(i8 + 1);
            if (i8 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static void s(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            sb.append('/');
            sb.append(list.get(i8));
        }
    }

    static String t(String str, int i8, int i9, boolean z8) {
        for (int i10 = i8; i10 < i9; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '%' || (cCharAt == '+' && z8)) {
                v7.c cVar = new v7.c();
                cVar.s0(str, i8, i10);
                w(cVar, str, i10, i9, z8);
                return cVar.Z();
            }
        }
        return str.substring(i8, i9);
    }

    static String u(String str, boolean z8) {
        return t(str, 0, str.length(), z8);
    }

    private List<String> v(List<String> list, boolean z8) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i8 = 0; i8 < size; i8++) {
            String str = list.get(i8);
            arrayList.add(str != null ? u(str, z8) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void w(v7.c r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = l7.c.j(r2)
            char r3 = r6.charAt(r1)
            int r3 = l7.c.j(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.n(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.n(r1)
            goto L3c
        L39:
            r5.t0(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.s.w(v7.c, java.lang.String, int, int, boolean):void");
    }

    static boolean x(String str, int i8, int i9) {
        int i10 = i8 + 2;
        return i10 < i9 && str.charAt(i8) == '%' && l7.c.j(str.charAt(i8 + 1)) != -1 && l7.c.j(str.charAt(i10)) != -1;
    }

    public String B() {
        return q("/...").v("").l("").c().toString();
    }

    public s C(String str) {
        a aVarQ = q(str);
        if (aVarQ != null) {
            return aVarQ.c();
        }
        return null;
    }

    public String D() {
        return this.f15669a;
    }

    public URI E() {
        String string = p().q().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e8) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e8);
            }
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && ((s) obj).f15677i.equals(this.f15677i);
    }

    public String f() {
        if (this.f15676h == null) {
            return null;
        }
        return this.f15677i.substring(this.f15677i.indexOf(35) + 1);
    }

    public String g() {
        if (this.f15671c.isEmpty()) {
            return "";
        }
        return this.f15677i.substring(this.f15677i.indexOf(58, this.f15669a.length() + 3) + 1, this.f15677i.indexOf(64));
    }

    public String h() {
        int iIndexOf = this.f15677i.indexOf(47, this.f15669a.length() + 3);
        String str = this.f15677i;
        return this.f15677i.substring(iIndexOf, l7.c.n(str, iIndexOf, str.length(), "?#"));
    }

    public int hashCode() {
        return this.f15677i.hashCode();
    }

    public List<String> i() {
        int iIndexOf = this.f15677i.indexOf(47, this.f15669a.length() + 3);
        String str = this.f15677i;
        int iN = l7.c.n(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iN) {
            int i8 = iIndexOf + 1;
            int iM = l7.c.m(this.f15677i, i8, iN, '/');
            arrayList.add(this.f15677i.substring(i8, iM));
            iIndexOf = iM;
        }
        return arrayList;
    }

    public String j() {
        if (this.f15675g == null) {
            return null;
        }
        int iIndexOf = this.f15677i.indexOf(63) + 1;
        String str = this.f15677i;
        return this.f15677i.substring(iIndexOf, l7.c.m(str, iIndexOf, str.length(), '#'));
    }

    public String k() {
        if (this.f15670b.isEmpty()) {
            return "";
        }
        int length = this.f15669a.length() + 3;
        String str = this.f15677i;
        return this.f15677i.substring(length, l7.c.n(str, length, str.length(), ":@"));
    }

    public String m() {
        return this.f15672d;
    }

    public boolean n() {
        return this.f15669a.equals("https");
    }

    public a p() {
        a aVar = new a();
        aVar.f15678a = this.f15669a;
        aVar.f15679b = k();
        aVar.f15680c = g();
        aVar.f15681d = this.f15672d;
        aVar.f15682e = this.f15673e != e(this.f15669a) ? this.f15673e : -1;
        aVar.f15683f.clear();
        aVar.f15683f.addAll(i());
        aVar.f(j());
        aVar.f15685h = f();
        return aVar;
    }

    public a q(String str) {
        try {
            return new a().j(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public List<String> r() {
        return this.f15674f;
    }

    public String toString() {
        return this.f15677i;
    }

    public int y() {
        return this.f15673e;
    }

    public String z() {
        if (this.f15675g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        o(sb, this.f15675g);
        return sb.toString();
    }
}
