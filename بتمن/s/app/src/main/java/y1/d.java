package y1;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.common.collect.q;
import com.google.common.collect.w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o2.k0;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p2.m0;
import p2.n0;
import p2.r;
import p2.v;
import v0.m2;
import v0.r1;
import y1.k;

/* loaded from: classes.dex */
public class d extends DefaultHandler implements k0.a<c> {

    /* renamed from: b, reason: collision with root package name */
    private static final Pattern f19040b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f19041c = Pattern.compile("CC([1-4])=.*");

    /* renamed from: d, reason: collision with root package name */
    private static final Pattern f19042d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f19043e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f19044a;

    protected static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final r1 f19045a;

        /* renamed from: b, reason: collision with root package name */
        public final q<b> f19046b;

        /* renamed from: c, reason: collision with root package name */
        public final k f19047c;

        /* renamed from: d, reason: collision with root package name */
        public final String f19048d;

        /* renamed from: e, reason: collision with root package name */
        public final ArrayList<DrmInitData.SchemeData> f19049e;

        /* renamed from: f, reason: collision with root package name */
        public final ArrayList<e> f19050f;

        /* renamed from: g, reason: collision with root package name */
        public final long f19051g;

        /* renamed from: h, reason: collision with root package name */
        public final List<e> f19052h;

        /* renamed from: i, reason: collision with root package name */
        public final List<e> f19053i;

        public a(r1 r1Var, List<b> list, k kVar, String str, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<e> arrayList2, List<e> list2, List<e> list3, long j8) {
            this.f19045a = r1Var;
            this.f19046b = q.n(list);
            this.f19047c = kVar;
            this.f19048d = str;
            this.f19049e = arrayList;
            this.f19050f = arrayList2;
            this.f19052h = list2;
            this.f19053i = list3;
            this.f19051g = j8;
        }
    }

    public d() {
        try {
            this.f19044a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e8) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e8);
        }
    }

    protected static int C(List<e> list) {
        String str;
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.f19054a) && (str = eVar.f19055b) != null) {
                Matcher matcher = f19041c.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                r.i("MpdParser", "Unable to parse CEA-608 channel number from: " + eVar.f19055b);
            }
        }
        return -1;
    }

    protected static int D(List<e> list) {
        String str;
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.f19054a) && (str = eVar.f19055b) != null) {
                Matcher matcher = f19042d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                r.i("MpdParser", "Unable to parse CEA-708 service block number from: " + eVar.f19055b);
            }
        }
        return -1;
    }

    protected static long G(XmlPullParser xmlPullParser, String str, long j8) throws m2 {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j8 : m0.I0(attributeValue);
    }

    protected static e H(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strQ0 = q0(xmlPullParser, "schemeIdUri", "");
        String strQ02 = q0(xmlPullParser, "value", null);
        String strQ03 = q0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!n0.d(xmlPullParser, str));
        return new e(strQ0, strQ02, strQ03);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static int I(org.xmlpull.v1.XmlPullParser r4) {
        /*
            r0 = 0
            java.lang.String r1 = "value"
            java.lang.String r4 = r4.getAttributeValue(r0, r1)
            r0 = -1
            if (r4 != 0) goto Lb
            return r0
        Lb:
            java.lang.String r4 = s2.b.e(r4)
            r4.hashCode()
            int r1 = r4.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case 1596796: goto L3e;
                case 2937391: goto L33;
                case 3094035: goto L28;
                case 3133436: goto L1d;
                default: goto L1b;
            }
        L1b:
            r4 = -1
            goto L48
        L1d:
            java.lang.String r1 = "fa01"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L26
            goto L1b
        L26:
            r4 = 3
            goto L48
        L28:
            java.lang.String r1 = "f801"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L31
            goto L1b
        L31:
            r4 = 2
            goto L48
        L33:
            java.lang.String r1 = "a000"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L3c
            goto L1b
        L3c:
            r4 = 1
            goto L48
        L3e:
            java.lang.String r1 = "4000"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L47
            goto L1b
        L47:
            r4 = 0
        L48:
            switch(r4) {
                case 0: goto L52;
                case 1: goto L51;
                case 2: goto L4f;
                case 3: goto L4c;
                default: goto L4b;
            }
        L4b:
            return r0
        L4c:
            r4 = 8
            return r4
        L4f:
            r4 = 6
            return r4
        L51:
            return r2
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.d.I(org.xmlpull.v1.XmlPullParser):int");
    }

    protected static int J(XmlPullParser xmlPullParser) {
        int iT = T(xmlPullParser, "value", -1);
        if (iT <= 0 || iT >= 33) {
            return -1;
        }
        return iT;
    }

    protected static int K(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    protected static long L(XmlPullParser xmlPullParser, String str, long j8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j8 : m0.J0(attributeValue);
    }

    protected static String M(List<e> list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            String str = eVar.f19054a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(eVar.f19055b)) {
                return "audio/eac3-joc";
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && "ec+3".equals(eVar.f19055b)) {
                return "audio/eac3-joc";
            }
        }
        return "audio/eac3";
    }

    protected static float Q(XmlPullParser xmlPullParser, String str, float f8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f8 : Float.parseFloat(attributeValue);
    }

    protected static float R(XmlPullParser xmlPullParser, float f8) throws NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f8;
        }
        Matcher matcher = f19040b.matcher(attributeValue);
        if (!matcher.matches()) {
            return f8;
        }
        int i8 = Integer.parseInt(matcher.group(1));
        float f9 = i8;
        return !TextUtils.isEmpty(matcher.group(2)) ? f9 / Integer.parseInt(r2) : f9;
    }

    protected static int T(XmlPullParser xmlPullParser, String str, int i8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i8 : Integer.parseInt(attributeValue);
    }

    protected static long V(List<e> list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            if (s2.b.a("http://dashif.org/guidelines/last-segment-number", eVar.f19054a)) {
                return Long.parseLong(eVar.f19055b);
            }
        }
        return -1L;
    }

    protected static long W(XmlPullParser xmlPullParser, String str, long j8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j8 : Long.parseLong(attributeValue);
    }

    protected static int Y(XmlPullParser xmlPullParser) {
        int iT = T(xmlPullParser, "value", -1);
        if (iT < 0) {
            return -1;
        }
        int[] iArr = f19043e;
        if (iT < iArr.length) {
            return iArr[iT];
        }
        return -1;
    }

    private long b(List<k.d> list, long j8, long j9, int i8, long j10) {
        int iM = i8 >= 0 ? i8 + 1 : (int) m0.m(j10 - j8, j9);
        for (int i9 = 0; i9 < iM; i9++) {
            list.add(m(j8, j9));
            j8 += j9;
        }
        return j8;
    }

    private static int p(int i8, int i9) {
        if (i8 == -1) {
            return i9;
        }
        if (i9 == -1) {
            return i8;
        }
        p2.a.f(i8 == i9);
        return i8;
    }

    private static String q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        p2.a.f(str.equals(str2));
        return str;
    }

    protected static String q0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    private static void r(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.c()) {
                int i8 = 0;
                while (true) {
                    if (i8 >= arrayList.size()) {
                        break;
                    }
                    if (arrayList.get(i8).a(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                    i8++;
                }
            }
        }
    }

    protected static String r0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                v(xmlPullParser);
            }
        } while (!n0.d(xmlPullParser, str));
        return text;
    }

    private static long s(long j8, long j9) {
        if (j9 != -9223372036854775807L) {
            j8 = j9;
        }
        if (j8 == Long.MAX_VALUE) {
            return -9223372036854775807L;
        }
        return j8;
    }

    private static String t(String str, String str2) {
        if (v.o(str)) {
            return v.c(str2);
        }
        if (v.s(str)) {
            return v.n(str2);
        }
        if (v.r(str) || v.p(str)) {
            return str;
        }
        if (!"application/mp4".equals(str)) {
            return null;
        }
        String strG = v.g(str2);
        return "text/vtt".equals(strG) ? "application/x-mp4-vtt" : strG;
    }

    private boolean u(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    public static void v(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (n0.e(xmlPullParser)) {
            int i8 = 1;
            while (i8 != 0) {
                xmlPullParser.next();
                if (n0.e(xmlPullParser)) {
                    i8++;
                } else if (n0.c(xmlPullParser)) {
                    i8--;
                }
            }
        }
    }

    protected long A(XmlPullParser xmlPullParser, long j8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j8;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    protected List<b> B(XmlPullParser xmlPullParser, List<b> list, boolean z8) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i8 = attributeValue != null ? Integer.parseInt(attributeValue) : z8 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i9 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strR0 = r0(xmlPullParser, "BaseURL");
        if (p2.k0.b(strR0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strR0;
            }
            return w.j(new b(strR0, attributeValue3, i8, i9));
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVar = list.get(i10);
            String strD = p2.k0.d(bVar.f19023a, strR0);
            String str = attributeValue3 == null ? strD : attributeValue3;
            if (z8) {
                i8 = bVar.f19025c;
                i9 = bVar.f19026d;
                str = bVar.f19024b;
            }
            arrayList.add(new b(strD, str, i8, i9));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.UUID] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.util.Pair<java.lang.String, com.google.android.exoplayer2.drm.DrmInitData.SchemeData> E(org.xmlpull.v1.XmlPullParser r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.d.E(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    protected int F(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        return "text".equals(attributeValue) ? 3 : -1;
    }

    protected Pair<Long, EventMessage> N(XmlPullParser xmlPullParser, String str, String str2, long j8, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IllegalStateException, IOException, IllegalArgumentException {
        long jW = W(xmlPullParser, "id", 0L);
        long jW2 = W(xmlPullParser, "duration", -9223372036854775807L);
        long jW3 = W(xmlPullParser, "presentationTime", 0L);
        long jN0 = m0.N0(jW2, 1000L, j8);
        long jN02 = m0.N0(jW3, 1000000L, j8);
        String strQ0 = q0(xmlPullParser, "messageData", null);
        byte[] bArrO = O(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jN02);
        if (strQ0 != null) {
            bArrO = m0.m0(strQ0);
        }
        return Pair.create(lValueOf, d(str, str2, jW, jN0, bArrO));
    }

    protected byte[] O(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IllegalStateException, IOException, IllegalArgumentException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, s2.d.f16430c.name());
        while (true) {
            xmlPullParser.nextToken();
            if (n0.d(xmlPullParser, "Event")) {
                xmlSerializerNewSerializer.flush();
                return byteArrayOutputStream.toByteArray();
            }
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i8 = 0; i8 < xmlPullParser.getAttributeCount(); i8++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i8), xmlPullParser.getAttributeName(i8), xmlPullParser.getAttributeValue(i8));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
        }
    }

    protected f P(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strQ0 = q0(xmlPullParser, "schemeIdUri", "");
        String strQ02 = q0(xmlPullParser, "value", "");
        long jW = W(xmlPullParser, "timescale", 1L);
        ArrayList arrayList = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "Event")) {
                arrayList.add(N(xmlPullParser, strQ0, strQ02, jW, byteArrayOutputStream));
            } else {
                v(xmlPullParser);
            }
        } while (!n0.d(xmlPullParser, "EventStream"));
        long[] jArr = new long[arrayList.size()];
        EventMessage[] eventMessageArr = new EventMessage[arrayList.size()];
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            Pair pair = (Pair) arrayList.get(i8);
            jArr[i8] = ((Long) pair.first).longValue();
            eventMessageArr[i8] = (EventMessage) pair.second;
        }
        return e(strQ0, strQ02, jW, jArr, eventMessageArr);
    }

    protected i S(XmlPullParser xmlPullParser) {
        return c0(xmlPullParser, "sourceURL", "range");
    }

    protected String U(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return r0(xmlPullParser, "Label");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01e6 A[LOOP:0: B:25:0x00a4->B:82:0x01e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected y1.c X(org.xmlpull.v1.XmlPullParser r47, android.net.Uri r48) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.d.X(org.xmlpull.v1.XmlPullParser, android.net.Uri):y1.c");
    }

    protected Pair<g, Long> Z(XmlPullParser xmlPullParser, List<b> list, long j8, long j9, long j10, long j11, boolean z8) throws XmlPullParserException, IOException, NumberFormatException {
        long j12;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Object obj;
        long j13;
        k kVarK0;
        d dVar = this;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jL = L(xmlPullParser2, "start", j8);
        long j14 = -9223372036854775807L;
        long j15 = j10 != -9223372036854775807L ? j10 + jL : -9223372036854775807L;
        long jL2 = L(xmlPullParser2, "duration", -9223372036854775807L);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        long jA = j9;
        long j16 = -9223372036854775807L;
        k kVarI0 = null;
        e eVarH = null;
        boolean z9 = false;
        while (true) {
            xmlPullParser.next();
            if (n0.f(xmlPullParser2, "BaseURL")) {
                if (!z9) {
                    jA = dVar.A(xmlPullParser2, jA);
                    z9 = true;
                }
                arrayList6.addAll(dVar.B(xmlPullParser2, list, z8));
                arrayList3 = arrayList5;
                arrayList = arrayList6;
                j13 = j14;
                obj = obj2;
                arrayList2 = arrayList4;
            } else {
                if (n0.f(xmlPullParser2, "AdaptationSet")) {
                    j12 = jA;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    arrayList2.add(x(xmlPullParser, !arrayList6.isEmpty() ? arrayList6 : list, kVarI0, jL2, jA, j16, j15, j11, z8));
                    xmlPullParser2 = xmlPullParser;
                    arrayList3 = arrayList5;
                } else {
                    j12 = jA;
                    ArrayList arrayList7 = arrayList5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList4;
                    xmlPullParser2 = xmlPullParser;
                    if (n0.f(xmlPullParser2, "EventStream")) {
                        arrayList7.add(P(xmlPullParser));
                        arrayList3 = arrayList7;
                    } else {
                        arrayList3 = arrayList7;
                        if (n0.f(xmlPullParser2, "SegmentBase")) {
                            kVarI0 = i0(xmlPullParser2, null);
                            obj = null;
                            jA = j12;
                            j13 = -9223372036854775807L;
                        } else {
                            if (n0.f(xmlPullParser2, "SegmentList")) {
                                long jA2 = A(xmlPullParser2, -9223372036854775807L);
                                obj = null;
                                kVarK0 = j0(xmlPullParser, null, j15, jL2, j12, jA2, j11);
                                j16 = jA2;
                                jA = j12;
                                j13 = -9223372036854775807L;
                            } else {
                                obj = null;
                                if (n0.f(xmlPullParser2, "SegmentTemplate")) {
                                    long jA3 = A(xmlPullParser2, -9223372036854775807L);
                                    j13 = -9223372036854775807L;
                                    kVarK0 = k0(xmlPullParser, null, q.r(), j15, jL2, j12, jA3, j11);
                                    j16 = jA3;
                                    jA = j12;
                                } else {
                                    j13 = -9223372036854775807L;
                                    if (n0.f(xmlPullParser2, "AssetIdentifier")) {
                                        eVarH = H(xmlPullParser2, "AssetIdentifier");
                                    } else {
                                        v(xmlPullParser);
                                    }
                                    jA = j12;
                                }
                            }
                            kVarI0 = kVarK0;
                        }
                    }
                }
                obj = null;
                j13 = -9223372036854775807L;
                jA = j12;
            }
            if (n0.d(xmlPullParser2, "Period")) {
                return Pair.create(h(attributeValue, jL, arrayList2, arrayList3, eVarH), Long.valueOf(jL2));
            }
            arrayList4 = arrayList2;
            arrayList6 = arrayList;
            obj2 = obj;
            arrayList5 = arrayList3;
            j14 = j13;
            dVar = this;
        }
    }

    protected String[] a0(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    protected h b0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strQ0 = q0(xmlPullParser, "moreInformationURL", null);
        String strQ02 = q0(xmlPullParser, "lang", null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (n0.f(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (n0.f(xmlPullParser, "Copyright")) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                v(xmlPullParser);
            }
            String str = strNextText3;
            if (n0.d(xmlPullParser, "ProgramInformation")) {
                return new h(strNextText, strNextText2, str, strQ0, strQ02);
            }
            strNextText3 = str;
        }
    }

    protected y1.a c(int i8, int i9, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        return new y1.a(i8, i9, list, list2, list3, list4);
    }

    protected i c0(XmlPullParser xmlPullParser, String str, String str2) throws NumberFormatException {
        long j8;
        long j9;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j8 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j9 = (Long.parseLong(strArrSplit[1]) - j8) + 1;
            }
            return i(attributeValue, j8, j9);
        }
        j8 = 0;
        j9 = -1;
        return i(attributeValue, j8, j9);
    }

    protected EventMessage d(String str, String str2, long j8, long j9, byte[] bArr) {
        return new EventMessage(str, str2, j9, j8, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01ee A[LOOP:0: B:3:0x006a->B:57:0x01ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0198 A[EDGE_INSN: B:58:0x0198->B:47:0x0198 BREAK  A[LOOP:0: B:3:0x006a->B:57:0x01ee], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected y1.d.a d0(org.xmlpull.v1.XmlPullParser r36, java.util.List<y1.b> r37, java.lang.String r38, java.lang.String r39, int r40, int r41, float r42, int r43, int r44, java.lang.String r45, java.util.List<y1.e> r46, java.util.List<y1.e> r47, java.util.List<y1.e> r48, java.util.List<y1.e> r49, y1.k r50, long r51, long r53, long r55, long r57, long r59, boolean r61) throws org.xmlpull.v1.XmlPullParserException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.d.d0(org.xmlpull.v1.XmlPullParser, java.util.List, java.lang.String, java.lang.String, int, int, float, int, int, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, y1.k, long, long, long, long, long, boolean):y1.d$a");
    }

    protected f e(String str, String str2, long j8, long[] jArr, EventMessage[] eventMessageArr) {
        return new f(str, str2, j8, jArr, eventMessageArr);
    }

    protected int e0(List<e> list) {
        int iS0;
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            e eVar = list.get(i9);
            if (s2.b.a("urn:mpeg:dash:role:2011", eVar.f19054a)) {
                iS0 = f0(eVar.f19055b);
            } else if (s2.b.a("urn:tva:metadata:cs:AudioPurposeCS:2007", eVar.f19054a)) {
                iS0 = s0(eVar.f19055b);
            }
            i8 |= iS0;
        }
        return i8;
    }

    protected r1 f(String str, String str2, int i8, int i9, float f8, int i10, int i11, int i12, String str3, List<e> list, List<e> list2, String str4, List<e> list3, List<e> list4) {
        String str5 = str4;
        String strT = t(str2, str5);
        if ("audio/eac3".equals(strT)) {
            strT = M(list4);
            if ("audio/eac3-joc".equals(strT)) {
                str5 = "ec+3";
            }
        }
        int iO0 = o0(list);
        r1.b bVarV = new r1.b().S(str).K(str2).e0(strT).I(str5).Z(i12).g0(iO0).c0(h0(list) | e0(list2) | g0(list3) | g0(list4)).V(str3);
        if (v.s(strT)) {
            bVarV.j0(i8).Q(i9).P(f8);
        } else if (v.o(strT)) {
            bVarV.H(i10).f0(i11);
        } else if (v.r(strT)) {
            int iD = -1;
            if ("application/cea-608".equals(strT)) {
                iD = C(list2);
            } else if ("application/cea-708".equals(strT)) {
                iD = D(list2);
            }
            bVarV.F(iD);
        } else if (v.p(strT)) {
            bVarV.j0(i8).Q(i9);
        }
        return bVarV.E();
    }

    protected int f0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    protected c g(long j8, long j9, long j10, boolean z8, long j11, long j12, long j13, long j14, h hVar, o oVar, l lVar, Uri uri, List<g> list) {
        return new c(j8, j9, j10, z8, j11, j12, j13, j14, hVar, oVar, lVar, uri, list);
    }

    protected int g0(List<e> list) {
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (s2.b.a("http://dashif.org/guidelines/trickmode", list.get(i9).f19054a)) {
                i8 |= 16384;
            }
        }
        return i8;
    }

    protected g h(String str, long j8, List<y1.a> list, List<f> list2, e eVar) {
        return new g(str, j8, list, list2, eVar);
    }

    protected int h0(List<e> list) {
        int iF0 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            if (s2.b.a("urn:mpeg:dash:role:2011", eVar.f19054a)) {
                iF0 |= f0(eVar.f19055b);
            }
        }
        return iF0;
    }

    protected i i(String str, long j8, long j9) {
        return new i(str, j8, j9);
    }

    protected k.e i0(XmlPullParser xmlPullParser, k.e eVar) throws XmlPullParserException, NumberFormatException, IOException {
        long j8;
        long j9;
        long jW = W(xmlPullParser, "timescale", eVar != null ? eVar.f19091b : 1L);
        long jW2 = W(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.f19092c : 0L);
        long j10 = eVar != null ? eVar.f19105d : 0L;
        long j11 = eVar != null ? eVar.f19106e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            long j12 = Long.parseLong(strArrSplit[0]);
            j8 = (Long.parseLong(strArrSplit[1]) - j12) + 1;
            j9 = j12;
        } else {
            j8 = j11;
            j9 = j10;
        }
        i iVarS = eVar != null ? eVar.f19090a : null;
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "Initialization")) {
                iVarS = S(xmlPullParser);
            } else {
                v(xmlPullParser);
            }
        } while (!n0.d(xmlPullParser, "SegmentBase"));
        return n(iVarS, jW, jW2, j9, j8);
    }

    protected j j(a aVar, String str, String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<e> arrayList2) {
        r1.b bVarB = aVar.f19045a.b();
        if (str != null) {
            bVarB.U(str);
        }
        String str3 = aVar.f19048d;
        if (str3 != null) {
            str2 = str3;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.f19049e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            r(arrayList3);
            bVarB.M(new DrmInitData(str2, arrayList3));
        }
        ArrayList<e> arrayList4 = aVar.f19050f;
        arrayList4.addAll(arrayList2);
        return j.o(aVar.f19051g, bVarB.E(), aVar.f19046b, aVar.f19047c, arrayList4, aVar.f19052h, aVar.f19053i, null);
    }

    protected k.b j0(XmlPullParser xmlPullParser, k.b bVar, long j8, long j9, long j10, long j11, long j12) throws XmlPullParserException, IOException {
        long jW = W(xmlPullParser, "timescale", bVar != null ? bVar.f19091b : 1L);
        long jW2 = W(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.f19092c : 0L);
        long jW3 = W(xmlPullParser, "duration", bVar != null ? bVar.f19094e : -9223372036854775807L);
        long jW4 = W(xmlPullParser, "startNumber", bVar != null ? bVar.f19093d : 1L);
        long jS = s(j10, j11);
        List<k.d> listL0 = null;
        List<i> arrayList = null;
        i iVarS = null;
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "Initialization")) {
                iVarS = S(xmlPullParser);
            } else if (n0.f(xmlPullParser, "SegmentTimeline")) {
                listL0 = l0(xmlPullParser, jW, j9);
            } else if (n0.f(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(m0(xmlPullParser));
            } else {
                v(xmlPullParser);
            }
        } while (!n0.d(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (iVarS == null) {
                iVarS = bVar.f19090a;
            }
            if (listL0 == null) {
                listL0 = bVar.f19095f;
            }
            if (arrayList == null) {
                arrayList = bVar.f19099j;
            }
        }
        return k(iVarS, jW, jW2, jW4, jW3, listL0, jS, arrayList, j12, j8);
    }

    protected k.b k(i iVar, long j8, long j9, long j10, long j11, List<k.d> list, long j12, List<i> list2, long j13, long j14) {
        return new k.b(iVar, j8, j9, j10, j11, list, j12, list2, m0.B0(j13), m0.B0(j14));
    }

    protected k.c k0(XmlPullParser xmlPullParser, k.c cVar, List<e> list, long j8, long j9, long j10, long j11, long j12) throws XmlPullParserException, IOException {
        long jW = W(xmlPullParser, "timescale", cVar != null ? cVar.f19091b : 1L);
        long jW2 = W(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.f19092c : 0L);
        long jW3 = W(xmlPullParser, "duration", cVar != null ? cVar.f19094e : -9223372036854775807L);
        long jW4 = W(xmlPullParser, "startNumber", cVar != null ? cVar.f19093d : 1L);
        long jV = V(list);
        long jS = s(j10, j11);
        List<k.d> listL0 = null;
        n nVarT0 = t0(xmlPullParser, "media", cVar != null ? cVar.f19101k : null);
        n nVarT02 = t0(xmlPullParser, "initialization", cVar != null ? cVar.f19100j : null);
        i iVarS = null;
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "Initialization")) {
                iVarS = S(xmlPullParser);
            } else if (n0.f(xmlPullParser, "SegmentTimeline")) {
                listL0 = l0(xmlPullParser, jW, j9);
            } else {
                v(xmlPullParser);
            }
        } while (!n0.d(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (iVarS == null) {
                iVarS = cVar.f19090a;
            }
            if (listL0 == null) {
                listL0 = cVar.f19095f;
            }
        }
        return l(iVarS, jW, jW2, jW4, jV, jW3, listL0, jS, nVarT02, nVarT0, j12, j8);
    }

    protected k.c l(i iVar, long j8, long j9, long j10, long j11, long j12, List<k.d> list, long j13, n nVar, n nVar2, long j14, long j15) {
        return new k.c(iVar, j8, j9, j10, j11, j12, list, j13, nVar, nVar2, m0.B0(j14), m0.B0(j15));
    }

    protected List<k.d> l0(XmlPullParser xmlPullParser, long j8, long j9) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jB = 0;
        long jW = -9223372036854775807L;
        boolean z8 = false;
        int iT = 0;
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "S")) {
                long jW2 = W(xmlPullParser, "t", -9223372036854775807L);
                if (z8) {
                    jB = b(arrayList, jB, jW, iT, jW2);
                }
                if (jW2 == -9223372036854775807L) {
                    jW2 = jB;
                }
                jW = W(xmlPullParser, "d", -9223372036854775807L);
                iT = T(xmlPullParser, "r", 0);
                jB = jW2;
                z8 = true;
            } else {
                v(xmlPullParser);
            }
        } while (!n0.d(xmlPullParser, "SegmentTimeline"));
        if (z8) {
            b(arrayList, jB, jW, iT, m0.N0(j9, j8, 1000L));
        }
        return arrayList;
    }

    protected k.d m(long j8, long j9) {
        return new k.d(j8, j9);
    }

    protected i m0(XmlPullParser xmlPullParser) {
        return c0(xmlPullParser, "media", "mediaRange");
    }

    protected k.e n(i iVar, long j8, long j9, long j10, long j11) {
        return new k.e(iVar, j8, j9, j10, j11);
    }

    protected int n0(String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    protected o o(String str, String str2) {
        return new o(str, str2);
    }

    protected int o0(List<e> list) {
        int iN0 = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            e eVar = list.get(i8);
            if (s2.b.a("urn:mpeg:dash:role:2011", eVar.f19054a)) {
                iN0 |= n0(eVar.f19055b);
            }
        }
        return iN0;
    }

    protected l p0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jW = -9223372036854775807L;
        long jW2 = -9223372036854775807L;
        long jW3 = -9223372036854775807L;
        float fQ = -3.4028235E38f;
        float fQ2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, "Latency")) {
                jW = W(xmlPullParser, "target", -9223372036854775807L);
                jW2 = W(xmlPullParser, "min", -9223372036854775807L);
                jW3 = W(xmlPullParser, "max", -9223372036854775807L);
            } else if (n0.f(xmlPullParser, "PlaybackRate")) {
                fQ = Q(xmlPullParser, "min", -3.4028235E38f);
                fQ2 = Q(xmlPullParser, "max", -3.4028235E38f);
            }
            long j8 = jW;
            long j9 = jW2;
            long j10 = jW3;
            float f8 = fQ;
            float f9 = fQ2;
            if (n0.d(xmlPullParser, "ServiceDescription")) {
                return new l(j8, j9, j10, f8, f9);
            }
            jW = j8;
            jW2 = j9;
            jW3 = j10;
            fQ = f8;
            fQ2 = f9;
        }
    }

    protected int s0(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    protected n t0(XmlPullParser xmlPullParser, String str, n nVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? n.b(attributeValue) : nVar;
    }

    protected o u0(XmlPullParser xmlPullParser) {
        return o(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    @Override // o2.k0.a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public c a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f19044a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return X(xmlPullParserNewPullParser, uri);
            }
            throw m2.c("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e8) {
            throw m2.c(null, e8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x030d A[LOOP:0: B:3:0x007c->B:71:0x030d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02ce A[EDGE_INSN: B:72:0x02ce->B:65:0x02ce BREAK  A[LOOP:0: B:3:0x007c->B:71:0x030d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected y1.a x(org.xmlpull.v1.XmlPullParser r55, java.util.List<y1.b> r56, y1.k r57, long r58, long r60, long r62, long r64, long r66, boolean r68) throws org.xmlpull.v1.XmlPullParserException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 809
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.d.x(org.xmlpull.v1.XmlPullParser, java.util.List, y1.k, long, long, long, long, long, boolean):y1.a");
    }

    protected void y(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        v(xmlPullParser);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected int z(org.xmlpull.v1.XmlPullParser r4) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r3 = this;
            java.lang.String r0 = "schemeIdUri"
            r1 = 0
            java.lang.String r0 = q0(r4, r0, r1)
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = -1
            switch(r1) {
                case -2128649360: goto L56;
                case -1352850286: goto L4b;
                case -1138141449: goto L40;
                case -986633423: goto L35;
                case -79006963: goto L2a;
                case 312179081: goto L1f;
                case 2036691300: goto L14;
                default: goto L12;
            }
        L12:
            r0 = -1
            goto L60
        L14:
            java.lang.String r1 = "urn:dolby:dash:audio_channel_configuration:2011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1d
            goto L12
        L1d:
            r0 = 6
            goto L60
        L1f:
            java.lang.String r1 = "tag:dts.com,2018:uhd:audio_channel_configuration"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L28
            goto L12
        L28:
            r0 = 5
            goto L60
        L2a:
            java.lang.String r1 = "tag:dts.com,2014:dash:audio_channel_configuration:2012"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L33
            goto L12
        L33:
            r0 = 4
            goto L60
        L35:
            java.lang.String r1 = "urn:mpeg:mpegB:cicp:ChannelConfiguration"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e
            goto L12
        L3e:
            r0 = 3
            goto L60
        L40:
            java.lang.String r1 = "tag:dolby.com,2014:dash:audio_channel_configuration:2011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L49
            goto L12
        L49:
            r0 = 2
            goto L60
        L4b:
            java.lang.String r1 = "urn:mpeg:dash:23003:3:audio_channel_configuration:2011"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L54
            goto L12
        L54:
            r0 = 1
            goto L60
        L56:
            java.lang.String r1 = "urn:dts:dash:audio_channel_configuration:2012"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5f
            goto L12
        L5f:
            r0 = 0
        L60:
            switch(r0) {
                case 0: goto L7a;
                case 1: goto L73;
                case 2: goto L6e;
                case 3: goto L69;
                case 4: goto L7a;
                case 5: goto L64;
                case 6: goto L6e;
                default: goto L63;
            }
        L63:
            goto L7e
        L64:
            int r2 = K(r4)
            goto L7e
        L69:
            int r2 = Y(r4)
            goto L7e
        L6e:
            int r2 = I(r4)
            goto L7e
        L73:
            java.lang.String r0 = "value"
            int r2 = T(r4, r0, r2)
            goto L7e
        L7a:
            int r2 = J(r4)
        L7e:
            r4.next()
            java.lang.String r0 = "AudioChannelConfiguration"
            boolean r0 = p2.n0.d(r4, r0)
            if (r0 == 0) goto L7e
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.d.z(org.xmlpull.v1.XmlPullParser):int");
    }
}
