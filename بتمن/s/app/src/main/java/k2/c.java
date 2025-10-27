package k2;

import android.text.Layout;
import d2.j;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p2.m0;
import p2.n0;
import p2.r;

/* loaded from: classes.dex */
public final class c extends d2.g {

    /* renamed from: p, reason: collision with root package name */
    private static final Pattern f13938p = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: q, reason: collision with root package name */
    private static final Pattern f13939q = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: r, reason: collision with root package name */
    private static final Pattern f13940r = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: s, reason: collision with root package name */
    static final Pattern f13941s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: t, reason: collision with root package name */
    static final Pattern f13942t = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: u, reason: collision with root package name */
    private static final Pattern f13943u = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: v, reason: collision with root package name */
    private static final Pattern f13944v = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: w, reason: collision with root package name */
    private static final b f13945w = new b(30.0f, 1, 1);

    /* renamed from: x, reason: collision with root package name */
    private static final a f13946x = new a(32, 15);

    /* renamed from: o, reason: collision with root package name */
    private final XmlPullParserFactory f13947o;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int f13948a;

        /* renamed from: b, reason: collision with root package name */
        final int f13949b;

        a(int i8, int i9) {
            this.f13948a = i8;
            this.f13949b = i9;
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        final float f13950a;

        /* renamed from: b, reason: collision with root package name */
        final int f13951b;

        /* renamed from: c, reason: collision with root package name */
        final int f13952c;

        b(float f8, int i8, int i9) {
            this.f13950a = f8;
            this.f13951b = i8;
            this.f13952c = i9;
        }
    }

    /* renamed from: k2.c$c, reason: collision with other inner class name */
    private static final class C0162c {

        /* renamed from: a, reason: collision with root package name */
        final int f13953a;

        /* renamed from: b, reason: collision with root package name */
        final int f13954b;

        C0162c(int i8, int i9) {
            this.f13953a = i8;
            this.f13954b = i9;
        }
    }

    public c() {
        super("TtmlDecoder");
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f13947o = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e8) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e8);
        }
    }

    private static g C(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean D(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    private static Layout.Alignment E(String str) {
        String strE = s2.b.e(str);
        strE.hashCode();
        switch (strE) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static a F(XmlPullParser xmlPullParser, a aVar) throws j {
        StringBuilder sb;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return aVar;
        }
        Matcher matcher = f13944v.matcher(attributeValue);
        if (matcher.matches()) {
            try {
                int i8 = Integer.parseInt((String) p2.a.e(matcher.group(1)));
                int i9 = Integer.parseInt((String) p2.a.e(matcher.group(2)));
                if (i8 != 0 && i9 != 0) {
                    return new a(i8, i9);
                }
                throw new j("Invalid cell resolution " + i8 + " " + i9);
            } catch (NumberFormatException unused) {
                sb = new StringBuilder();
            }
        } else {
            sb = new StringBuilder();
        }
        sb.append("Ignoring malformed cell resolution: ");
        sb.append(attributeValue);
        r.i("TtmlDecoder", sb.toString());
        return aVar;
    }

    private static void G(String str, g gVar) throws j {
        Matcher matcher;
        String str2;
        String[] strArrQ0 = m0.Q0(str, "\\s+");
        if (strArrQ0.length == 1) {
            matcher = f13940r.matcher(str);
        } else {
            if (strArrQ0.length != 2) {
                throw new j("Invalid number of entries for fontSize: " + strArrQ0.length + ".");
            }
            matcher = f13940r.matcher(strArrQ0[1]);
            r.i("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new j("Invalid expression for fontSize: '" + str + "'.");
        }
        str2 = (String) p2.a.e(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                gVar.z(3);
                break;
            case "em":
                gVar.z(2);
                break;
            case "px":
                gVar.z(1);
                break;
            default:
                throw new j("Invalid unit for fontSize: '" + str2 + "'.");
        }
        gVar.y(Float.parseFloat((String) p2.a.e(matcher.group(1))));
    }

    private static b H(XmlPullParser xmlPullParser) throws j, NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i8 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        float f8 = 1.0f;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            if (m0.Q0(attributeValue2, " ").length != 2) {
                throw new j("frameRateMultiplier doesn't have 2 parts");
            }
            f8 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        }
        b bVar = f13945w;
        int i9 = bVar.f13951b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i9 = Integer.parseInt(attributeValue3);
        }
        int i10 = bVar.f13952c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i10 = Integer.parseInt(attributeValue4);
        }
        return new b(i8 * f8, i9, i10);
    }

    private static Map<String, g> I(XmlPullParser xmlPullParser, Map<String, g> map, a aVar, C0162c c0162c, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "style")) {
                String strA = n0.a(xmlPullParser, "style");
                g gVarN = N(xmlPullParser, new g());
                if (strA != null) {
                    for (String str : O(strA)) {
                        gVarN.a(map.get(str));
                    }
                }
                String strG = gVarN.g();
                if (strG != null) {
                    map.put(strG, gVarN);
                }
            } else if (n0.f(xmlPullParser, "region")) {
                e eVarL = L(xmlPullParser, aVar, c0162c);
                if (eVarL != null) {
                    map2.put(eVarL.f13968a, eVarL);
                }
            } else if (n0.f(xmlPullParser, "metadata")) {
                J(xmlPullParser, map3);
            }
        } while (!n0.d(xmlPullParser, "head"));
        return map;
    }

    private static void J(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "image") && (strA = n0.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!n0.d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static k2.d K(org.xmlpull.v1.XmlPullParser r19, k2.d r20, java.util.Map<java.lang.String, k2.e> r21, k2.c.b r22) throws d2.j, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c.K(org.xmlpull.v1.XmlPullParser, k2.d, java.util.Map, k2.c$b):k2.d");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static k2.e L(org.xmlpull.v1.XmlPullParser r17, k2.c.a r18, k2.c.C0162c r19) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c.L(org.xmlpull.v1.XmlPullParser, k2.c$a, k2.c$c):k2.e");
    }

    private static float M(String str) {
        Matcher matcher = f13941s.matcher(str);
        if (!matcher.matches()) {
            r.i("TtmlDecoder", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) p2.a.e(matcher.group(1)))));
        } catch (NumberFormatException e8) {
            r.j("TtmlDecoder", "Failed to parse shear: " + str, e8);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static k2.g N(org.xmlpull.v1.XmlPullParser r12, k2.g r13) {
        /*
            Method dump skipped, instructions count: 900
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c.N(org.xmlpull.v1.XmlPullParser, k2.g):k2.g");
    }

    private static String[] O(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : m0.Q0(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:41:0x00ff. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long P(java.lang.String r13, k2.c.b r14) throws d2.j, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.c.P(java.lang.String, k2.c$b):long");
    }

    private static C0162c Q(XmlPullParser xmlPullParser) {
        StringBuilder sb;
        String str;
        String strA = n0.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f13943u.matcher(strA);
        if (matcher.matches()) {
            try {
                return new C0162c(Integer.parseInt((String) p2.a.e(matcher.group(1))), Integer.parseInt((String) p2.a.e(matcher.group(2))));
            } catch (NumberFormatException unused) {
                sb = new StringBuilder();
                str = "Ignoring malformed tts extent: ";
            }
        } else {
            sb = new StringBuilder();
            str = "Ignoring non-pixel tts extent: ";
        }
        sb.append(str);
        sb.append(strA);
        r.i("TtmlDecoder", sb.toString());
        return null;
    }

    @Override // d2.g
    protected d2.h A(byte[] bArr, int i8, boolean z8) throws j, NumberFormatException {
        b bVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f13947o.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            C0162c c0162cQ = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i8), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            b bVarH = f13945w;
            a aVarF = f13946x;
            h hVar = null;
            int i9 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                d dVar = (d) arrayDeque.peek();
                if (i9 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            bVarH = H(xmlPullParserNewPullParser);
                            aVarF = F(xmlPullParserNewPullParser, f13946x);
                            c0162cQ = Q(xmlPullParserNewPullParser);
                        }
                        C0162c c0162c = c0162cQ;
                        b bVar2 = bVarH;
                        a aVar = aVarF;
                        if (D(name)) {
                            if ("head".equals(name)) {
                                bVar = bVar2;
                                I(xmlPullParserNewPullParser, map, aVar, c0162c, map2, map3);
                            } else {
                                bVar = bVar2;
                                try {
                                    d dVarK = K(xmlPullParserNewPullParser, dVar, map2, bVar);
                                    arrayDeque.push(dVarK);
                                    if (dVar != null) {
                                        dVar.a(dVarK);
                                    }
                                } catch (j e8) {
                                    r.j("TtmlDecoder", "Suppressing parser error", e8);
                                    i9++;
                                }
                            }
                            bVarH = bVar;
                        } else {
                            r.f("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i9++;
                            bVarH = bVar2;
                        }
                        c0162cQ = c0162c;
                        aVarF = aVar;
                    } else if (eventType == 4) {
                        ((d) p2.a.e(dVar)).a(d.d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            hVar = new h((d) p2.a.e((d) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i9++;
                } else if (eventType == 3) {
                    i9--;
                }
                xmlPullParserNewPullParser.next();
            }
            if (hVar != null) {
                return hVar;
            }
            throw new j("No TTML subtitles found");
        } catch (IOException e9) {
            throw new IllegalStateException("Unexpected error when reading input.", e9);
        } catch (XmlPullParserException e10) {
            throw new j("Unable to decode source", e10);
        }
    }
}
