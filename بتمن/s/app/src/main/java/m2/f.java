package m2;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import d2.b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m2.f;
import p2.a0;
import p2.m0;
import p2.r;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f14644a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f14645b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c, reason: collision with root package name */
    private static final Map<String, Integer> f14646c;

    /* renamed from: d, reason: collision with root package name */
    private static final Map<String, Integer> f14647d;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* renamed from: c, reason: collision with root package name */
        private static final Comparator<b> f14648c = new Comparator() { // from class: m2.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.b.e((f.b) obj, (f.b) obj2);
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private final c f14649a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14650b;

        private b(c cVar, int i8) {
            this.f14649a = cVar;
            this.f14650b = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(b bVar, b bVar2) {
            return e2.b.a(bVar.f14649a.f14652b, bVar2.f14649a.f14652b);
        }
    }

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final String f14651a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14652b;

        /* renamed from: c, reason: collision with root package name */
        public final String f14653c;

        /* renamed from: d, reason: collision with root package name */
        public final Set<String> f14654d;

        private c(String str, int i8, String str2, Set<String> set) {
            this.f14652b = i8;
            this.f14651a = str;
            this.f14653c = str2;
            this.f14654d = set;
        }

        public static c a(String str, int i8) {
            String str2;
            String strTrim = str.trim();
            p2.a.a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrQ0 = m0.Q0(strTrim, "\\.");
            String str3 = strArrQ0[0];
            HashSet hashSet = new HashSet();
            for (int i9 = 1; i9 < strArrQ0.length; i9++) {
                hashSet.add(strArrQ0[i9]);
            }
            return new c(str3, i8, str2, hashSet);
        }

        public static c b() {
            return new c("", 0, "", Collections.emptySet());
        }
    }

    private static final class d implements Comparable<d> {

        /* renamed from: g, reason: collision with root package name */
        public final int f14655g;

        /* renamed from: h, reason: collision with root package name */
        public final m2.d f14656h;

        public d(int i8, m2.d dVar) {
            this.f14655g = i8;
            this.f14656h = dVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return e2.b.a(this.f14655g, dVar.f14655g);
        }
    }

    private static final class e {

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f14659c;

        /* renamed from: a, reason: collision with root package name */
        public long f14657a = 0;

        /* renamed from: b, reason: collision with root package name */
        public long f14658b = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f14660d = 2;

        /* renamed from: e, reason: collision with root package name */
        public float f14661e = -3.4028235E38f;

        /* renamed from: f, reason: collision with root package name */
        public int f14662f = 1;

        /* renamed from: g, reason: collision with root package name */
        public int f14663g = 0;

        /* renamed from: h, reason: collision with root package name */
        public float f14664h = -3.4028235E38f;

        /* renamed from: i, reason: collision with root package name */
        public int f14665i = Integer.MIN_VALUE;

        /* renamed from: j, reason: collision with root package name */
        public float f14666j = 1.0f;

        /* renamed from: k, reason: collision with root package name */
        public int f14667k = Integer.MIN_VALUE;

        private static float b(float f8, int i8) {
            if (f8 == -3.4028235E38f || i8 != 0 || (f8 >= 0.0f && f8 <= 1.0f)) {
                return f8 != -3.4028235E38f ? f8 : i8 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        private static Layout.Alignment c(int i8) {
            if (i8 != 1) {
                if (i8 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i8 != 3) {
                    if (i8 != 4) {
                        if (i8 != 5) {
                            r.i("WebvttCueParser", "Unknown textAlignment: " + i8);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int i8, float f8) {
            if (i8 == 0) {
                return 1.0f - f8;
            }
            if (i8 == 1) {
                return f8 <= 0.5f ? f8 * 2.0f : (1.0f - f8) * 2.0f;
            }
            if (i8 == 2) {
                return f8;
            }
            throw new IllegalStateException(String.valueOf(i8));
        }

        private static float e(int i8) {
            if (i8 != 4) {
                return i8 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int i8) {
            if (i8 == 1) {
                return 0;
            }
            if (i8 == 3) {
                return 2;
            }
            if (i8 != 4) {
                return i8 != 5 ? 1 : 2;
            }
            return 0;
        }

        public m2.e a() {
            return new m2.e(g().a(), this.f14657a, this.f14658b);
        }

        public b.C0099b g() {
            float fE = this.f14664h;
            if (fE == -3.4028235E38f) {
                fE = e(this.f14660d);
            }
            int iF = this.f14665i;
            if (iF == Integer.MIN_VALUE) {
                iF = f(this.f14660d);
            }
            b.C0099b c0099bR = new b.C0099b().p(c(this.f14660d)).h(b(this.f14661e, this.f14662f), this.f14662f).i(this.f14663g).k(fE).l(iF).n(Math.min(this.f14666j, d(iF, fE))).r(this.f14667k);
            CharSequence charSequence = this.f14659c;
            if (charSequence != null) {
                c0099bR.o(charSequence);
            }
            return c0099bR;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f14646c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f14647d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i8, int i9) {
        Object foregroundColorSpan;
        for (String str : set) {
            Map<String, Integer> map = f14646c;
            if (map.containsKey(str)) {
                foregroundColorSpan = new ForegroundColorSpan(map.get(str).intValue());
            } else {
                Map<String, Integer> map2 = f14647d;
                if (map2.containsKey(str)) {
                    foregroundColorSpan = new BackgroundColorSpan(map2.get(str).intValue());
                }
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, i8, i9, 33);
        }
    }

    private static void b(String str, SpannableStringBuilder spannableStringBuilder) {
        char c8;
        str.hashCode();
        switch (str) {
            case "gt":
                c8 = '>';
                break;
            case "lt":
                c8 = '<';
                break;
            case "amp":
                c8 = '&';
                break;
            case "nbsp":
                c8 = ' ';
                break;
            default:
                r.i("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
                return;
        }
        spannableStringBuilder.append(c8);
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List<b> list, List<m2.d> list2) {
        int i8 = i(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f14648c);
        int i9 = cVar.f14652b;
        int length = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if ("rt".equals(((b) arrayList.get(i10)).f14649a.f14651a)) {
                b bVar = (b) arrayList.get(i10);
                int iG = g(i(list2, str, bVar.f14649a), i8, 1);
                int i11 = bVar.f14649a.f14652b - length;
                int i12 = bVar.f14650b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i11, i12);
                spannableStringBuilder.delete(i11, i12);
                spannableStringBuilder.setSpan(new h2.b(charSequenceSubSequence.toString(), iG), i9, i11, 33);
                length += charSequenceSubSequence.length();
                i9 = i11;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d A[LOOP:0: B:47:0x0097->B:49:0x009d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(java.lang.String r8, m2.f.c r9, java.util.List<m2.f.b> r10, android.text.SpannableStringBuilder r11, java.util.List<m2.d> r12) {
        /*
            int r0 = r9.f14652b
            int r1 = r11.length()
            java.lang.String r2 = r9.f14651a
            r2.hashCode()
            int r3 = r2.hashCode()
            r4 = 2
            r5 = 0
            r6 = 1
            r7 = -1
            switch(r3) {
                case 0: goto L65;
                case 98: goto L5a;
                case 99: goto L4f;
                case 105: goto L44;
                case 117: goto L39;
                case 118: goto L2e;
                case 3314158: goto L23;
                case 3511770: goto L18;
                default: goto L16;
            }
        L16:
            goto L6f
        L18:
            java.lang.String r3 = "ruby"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L21
            goto L6f
        L21:
            r7 = 7
            goto L6f
        L23:
            java.lang.String r3 = "lang"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2c
            goto L6f
        L2c:
            r7 = 6
            goto L6f
        L2e:
            java.lang.String r3 = "v"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L37
            goto L6f
        L37:
            r7 = 5
            goto L6f
        L39:
            java.lang.String r3 = "u"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L42
            goto L6f
        L42:
            r7 = 4
            goto L6f
        L44:
            java.lang.String r3 = "i"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4d
            goto L6f
        L4d:
            r7 = 3
            goto L6f
        L4f:
            java.lang.String r3 = "c"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L58
            goto L6f
        L58:
            r7 = 2
            goto L6f
        L5a:
            java.lang.String r3 = "b"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L63
            goto L6f
        L63:
            r7 = 1
            goto L6f
        L65:
            java.lang.String r3 = ""
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L6e
            goto L6f
        L6e:
            r7 = 0
        L6f:
            r2 = 33
            switch(r7) {
                case 0: goto L93;
                case 1: goto L8b;
                case 2: goto L85;
                case 3: goto L7f;
                case 4: goto L79;
                case 5: goto L93;
                case 6: goto L93;
                case 7: goto L75;
                default: goto L74;
            }
        L74:
            return
        L75:
            c(r11, r8, r9, r10, r12)
            goto L93
        L79:
            android.text.style.UnderlineSpan r10 = new android.text.style.UnderlineSpan
            r10.<init>()
            goto L90
        L7f:
            android.text.style.StyleSpan r10 = new android.text.style.StyleSpan
            r10.<init>(r4)
            goto L90
        L85:
            java.util.Set<java.lang.String> r10 = r9.f14654d
            a(r11, r10, r0, r1)
            goto L93
        L8b:
            android.text.style.StyleSpan r10 = new android.text.style.StyleSpan
            r10.<init>(r6)
        L90:
            r11.setSpan(r10, r0, r1, r2)
        L93:
            java.util.List r8 = h(r12, r8, r9)
        L97:
            int r9 = r8.size()
            if (r5 >= r9) goto Lab
            java.lang.Object r9 = r8.get(r5)
            m2.f$d r9 = (m2.f.d) r9
            m2.d r9 = r9.f14656h
            e(r11, r9, r0, r1)
            int r5 = r5 + 1
            goto L97
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.f.d(java.lang.String, m2.f$c, java.util.List, android.text.SpannableStringBuilder, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(android.text.SpannableStringBuilder r4, m2.d r5, int r6, int r7) {
        /*
            if (r5 != 0) goto L3
            return
        L3:
            int r0 = r5.i()
            r1 = -1
            r2 = 33
            if (r0 == r1) goto L18
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            int r1 = r5.i()
            r0.<init>(r1)
            h2.c.a(r4, r0, r6, r7, r2)
        L18:
            boolean r0 = r5.l()
            if (r0 == 0) goto L26
            android.text.style.StrikethroughSpan r0 = new android.text.style.StrikethroughSpan
            r0.<init>()
            r4.setSpan(r0, r6, r7, r2)
        L26:
            boolean r0 = r5.m()
            if (r0 == 0) goto L34
            android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
            r0.<init>()
            r4.setSpan(r0, r6, r7, r2)
        L34:
            boolean r0 = r5.k()
            if (r0 == 0) goto L46
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            int r1 = r5.c()
            r0.<init>(r1)
            h2.c.a(r4, r0, r6, r7, r2)
        L46:
            boolean r0 = r5.j()
            if (r0 == 0) goto L58
            android.text.style.BackgroundColorSpan r0 = new android.text.style.BackgroundColorSpan
            int r1 = r5.a()
            r0.<init>(r1)
            h2.c.a(r4, r0, r6, r7, r2)
        L58:
            java.lang.String r0 = r5.d()
            if (r0 == 0) goto L6a
            android.text.style.TypefaceSpan r0 = new android.text.style.TypefaceSpan
            java.lang.String r1 = r5.d()
            r0.<init>(r1)
            h2.c.a(r4, r0, r6, r7, r2)
        L6a:
            int r0 = r5.f()
            r1 = 1
            if (r0 == r1) goto L8f
            r1 = 2
            if (r0 == r1) goto L85
            r1 = 3
            if (r0 == r1) goto L78
            goto L9c
        L78:
            android.text.style.RelativeSizeSpan r0 = new android.text.style.RelativeSizeSpan
            float r1 = r5.e()
            r3 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r3
            r0.<init>(r1)
            goto L99
        L85:
            android.text.style.RelativeSizeSpan r0 = new android.text.style.RelativeSizeSpan
            float r1 = r5.e()
            r0.<init>(r1)
            goto L99
        L8f:
            android.text.style.AbsoluteSizeSpan r0 = new android.text.style.AbsoluteSizeSpan
            float r3 = r5.e()
            int r3 = (int) r3
            r0.<init>(r3, r1)
        L99:
            h2.c.a(r4, r0, r6, r7, r2)
        L9c:
            boolean r5 = r5.b()
            if (r5 == 0) goto Laa
            h2.a r5 = new h2.a
            r5.<init>()
            r4.setSpan(r5, r6, r7, r2)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.f.e(android.text.SpannableStringBuilder, m2.d, int, int):void");
    }

    private static int f(String str, int i8) {
        int iIndexOf = str.indexOf(62, i8);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int g(int i8, int i9, int i10) {
        if (i8 != -1) {
            return i8;
        }
        if (i9 != -1) {
            return i9;
        }
        if (i10 != -1) {
            return i10;
        }
        throw new IllegalArgumentException();
    }

    private static List<d> h(List<m2.d> list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            m2.d dVar = list.get(i8);
            int iH = dVar.h(str, cVar.f14651a, cVar.f14654d, cVar.f14653c);
            if (iH > 0) {
                arrayList.add(new d(iH, dVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int i(List<m2.d> list, String str, c cVar) {
        List<d> listH = h(list, str, cVar);
        for (int i8 = 0; i8 < listH.size(); i8++) {
            m2.d dVar = listH.get(i8).f14656h;
            if (dVar.g() != -1) {
                return dVar.g();
            }
        }
        return -1;
    }

    private static String j(String str) {
        String strTrim = str.trim();
        p2.a.a(!strTrim.isEmpty());
        return m0.R0(strTrim, "[ \\.]")[0];
    }

    private static boolean k(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    static d2.b l(CharSequence charSequence) {
        e eVar = new e();
        eVar.f14659c = charSequence;
        return eVar.g().a();
    }

    private static m2.e m(String str, Matcher matcher, a0 a0Var, List<m2.d> list) {
        e eVar = new e();
        try {
            eVar.f14657a = i.d((String) p2.a.e(matcher.group(1)));
            eVar.f14658b = i.d((String) p2.a.e(matcher.group(2)));
            p((String) p2.a.e(matcher.group(3)), eVar);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String strO = a0Var.o();
                if (TextUtils.isEmpty(strO)) {
                    eVar.f14659c = q(str, sb.toString(), list);
                    return eVar.a();
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strO.trim());
            }
        } catch (NumberFormatException unused) {
            r.i("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    public static m2.e n(a0 a0Var, List<m2.d> list) {
        String strO = a0Var.o();
        if (strO == null) {
            return null;
        }
        Pattern pattern = f14644a;
        Matcher matcher = pattern.matcher(strO);
        if (matcher.matches()) {
            return m(null, matcher, a0Var, list);
        }
        String strO2 = a0Var.o();
        if (strO2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strO2);
        if (matcher2.matches()) {
            return m(strO.trim(), matcher2, a0Var, list);
        }
        return null;
    }

    static b.C0099b o(String str) {
        e eVar = new e();
        p(str, eVar);
        return eVar.g();
    }

    private static void p(String str, e eVar) {
        Matcher matcher = f14645b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) p2.a.e(matcher.group(1));
            String str3 = (String) p2.a.e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    s(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f14660d = v(str3);
                } else if ("position".equals(str2)) {
                    u(str3, eVar);
                } else if ("size".equals(str2)) {
                    eVar.f14666j = i.c(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f14667k = w(str3);
                } else {
                    r.i("WebvttCueParser", "Unknown cue setting " + str2 + ":" + str3);
                }
            } catch (NumberFormatException unused) {
                r.i("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    static SpannedString q(String str, String str2, List<m2.d> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 < str2.length()) {
            char cCharAt = str2.charAt(i8);
            if (cCharAt == '&') {
                i8++;
                int iIndexOf = str2.indexOf(59, i8);
                int iIndexOf2 = str2.indexOf(32, i8);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(str2.substring(i8, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i8 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i8++;
            } else {
                int iF = i8 + 1;
                if (iF < str2.length()) {
                    boolean z8 = str2.charAt(iF) == '/';
                    iF = f(str2, iF);
                    int i9 = iF - 2;
                    boolean z9 = str2.charAt(i9) == '/';
                    int i10 = i8 + (z8 ? 2 : 1);
                    if (!z9) {
                        i9 = iF - 1;
                    }
                    String strSubstring = str2.substring(i10, i9);
                    if (!strSubstring.trim().isEmpty()) {
                        String strJ = j(strSubstring);
                        if (k(strJ)) {
                            if (z8) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f14651a.equals(strJ)) {
                                        break;
                                    }
                                }
                            } else if (!z9) {
                                arrayDeque.push(c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i8 = iF;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, c.b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int r(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                r.i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void s(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f14663g = r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f14661e = i.c(str);
            eVar.f14662f = 0;
        } else {
            eVar.f14661e = Integer.parseInt(str);
            eVar.f14662f = 1;
        }
    }

    private static int t(String str) {
        str.hashCode();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                r.i("WebvttCueParser", "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void u(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f14665i = t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f14664h = i.c(str);
    }

    private static int v(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                r.i("WebvttCueParser", "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int w(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        r.i("WebvttCueParser", "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }
}
