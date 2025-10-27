package i2;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f12237a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12238b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f12239c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f12240d;

    /* renamed from: e, reason: collision with root package name */
    public final float f12241e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f12242f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f12243g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f12244h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f12245i;

    /* renamed from: j, reason: collision with root package name */
    public final int f12246j;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f12247a;

        /* renamed from: b, reason: collision with root package name */
        public final int f12248b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12249c;

        /* renamed from: d, reason: collision with root package name */
        public final int f12250d;

        /* renamed from: e, reason: collision with root package name */
        public final int f12251e;

        /* renamed from: f, reason: collision with root package name */
        public final int f12252f;

        /* renamed from: g, reason: collision with root package name */
        public final int f12253g;

        /* renamed from: h, reason: collision with root package name */
        public final int f12254h;

        /* renamed from: i, reason: collision with root package name */
        public final int f12255i;

        /* renamed from: j, reason: collision with root package name */
        public final int f12256j;

        /* renamed from: k, reason: collision with root package name */
        public final int f12257k;

        private a(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f12247a = i8;
            this.f12248b = i9;
            this.f12249c = i10;
            this.f12250d = i11;
            this.f12251e = i12;
            this.f12252f = i13;
            this.f12253g = i14;
            this.f12254h = i15;
            this.f12255i = i16;
            this.f12256j = i17;
            this.f12257k = i18;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static i2.c.a a(java.lang.String r17) {
            /*
                Method dump skipped, instructions count: 274
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: i2.c.a.a(java.lang.String):i2.c$a");
        }
    }

    static final class b {

        /* renamed from: c, reason: collision with root package name */
        private static final Pattern f12258c = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: d, reason: collision with root package name */
        private static final Pattern f12259d = Pattern.compile(m0.C("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: e, reason: collision with root package name */
        private static final Pattern f12260e = Pattern.compile(m0.C("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: f, reason: collision with root package name */
        private static final Pattern f12261f = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: a, reason: collision with root package name */
        public final int f12262a;

        /* renamed from: b, reason: collision with root package name */
        public final PointF f12263b;

        private b(int i8, PointF pointF) {
            this.f12262a = i8;
            this.f12263b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f12261f.matcher(str);
            if (matcher.find()) {
                return c.e((String) p2.a.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f12258c.matcher(str);
            PointF pointF = null;
            int i8 = -1;
            while (matcher.find()) {
                String str2 = (String) p2.a.e(matcher.group(1));
                try {
                    PointF pointFC = c(str2);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str2);
                    if (iA != -1) {
                        i8 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i8, pointF);
        }

        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f12259d.matcher(str);
            Matcher matcher2 = f12260e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    r.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) p2.a.e(strGroup)).trim()), Float.parseFloat(((String) p2.a.e(strGroup2)).trim()));
        }

        public static String d(String str) {
            return f12258c.matcher(str).replaceAll("");
        }
    }

    private c(String str, int i8, Integer num, Integer num2, float f8, boolean z8, boolean z9, boolean z10, boolean z11, int i9) {
        this.f12237a = str;
        this.f12238b = i8;
        this.f12239c = num;
        this.f12240d = num2;
        this.f12241e = f8;
        this.f12242f = z8;
        this.f12243g = z9;
        this.f12244h = z10;
        this.f12245i = z11;
        this.f12246j = i9;
    }

    public static c b(String str, a aVar) {
        p2.a.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i8 = aVar.f12257k;
        if (length != i8) {
            r.i("SsaStyle", m0.C("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i8), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f12247a].trim();
            int i9 = aVar.f12248b;
            int iE = i9 != -1 ? e(strArrSplit[i9].trim()) : -1;
            int i10 = aVar.f12249c;
            Integer numH = i10 != -1 ? h(strArrSplit[i10].trim()) : null;
            int i11 = aVar.f12250d;
            Integer numH2 = i11 != -1 ? h(strArrSplit[i11].trim()) : null;
            int i12 = aVar.f12251e;
            float fI = i12 != -1 ? i(strArrSplit[i12].trim()) : -3.4028235E38f;
            int i13 = aVar.f12252f;
            boolean z8 = i13 != -1 && f(strArrSplit[i13].trim());
            int i14 = aVar.f12253g;
            boolean z9 = i14 != -1 && f(strArrSplit[i14].trim());
            int i15 = aVar.f12254h;
            boolean z10 = i15 != -1 && f(strArrSplit[i15].trim());
            int i16 = aVar.f12255i;
            boolean z11 = i16 != -1 && f(strArrSplit[i16].trim());
            int i17 = aVar.f12256j;
            return new c(strTrim, iE, numH, numH2, fI, z8, z9, z10, z11, i17 != -1 ? g(strArrSplit[i17].trim()) : -1);
        } catch (RuntimeException e8) {
            r.j("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e8);
            return null;
        }
    }

    private static boolean c(int i8) {
        switch (i8) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i8) {
        return i8 == 1 || i8 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int i8 = Integer.parseInt(str.trim());
            if (c(i8)) {
                return i8;
            }
        } catch (NumberFormatException unused) {
        }
        r.i("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i8 = Integer.parseInt(str);
            return i8 == 1 || i8 == -1;
        } catch (NumberFormatException e8) {
            r.j("SsaStyle", "Failed to parse boolean value: '" + str + "'", e8);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i8 = Integer.parseInt(str.trim());
            if (d(i8)) {
                return i8;
            }
        } catch (NumberFormatException unused) {
        }
        r.i("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long j8 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            p2.a.a(j8 <= 4294967295L);
            return Integer.valueOf(Color.argb(u2.d.d(((j8 >> 24) & 255) ^ 255), u2.d.d(j8 & 255), u2.d.d((j8 >> 8) & 255), u2.d.d((j8 >> 16) & 255)));
        } catch (IllegalArgumentException e8) {
            r.j("SsaStyle", "Failed to parse color expression: '" + str + "'", e8);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e8) {
            r.j("SsaStyle", "Failed to parse font size: '" + str + "'", e8);
            return -3.4028235E38f;
        }
    }
}
