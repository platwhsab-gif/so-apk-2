package c2;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import c2.a;
import com.google.android.exoplayer2.drm.DrmInitData;
import i1.l;
import i1.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import o2.k0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p2.m0;
import v0.m2;
import v0.r1;

/* loaded from: classes.dex */
public class b implements k0.a<c2.a> {

    /* renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f3138a;

    private static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f3139a;

        /* renamed from: b, reason: collision with root package name */
        private final String f3140b;

        /* renamed from: c, reason: collision with root package name */
        private final a f3141c;

        /* renamed from: d, reason: collision with root package name */
        private final List<Pair<String, Object>> f3142d = new LinkedList();

        public a(a aVar, String str, String str2) {
            this.f3141c = aVar;
            this.f3139a = str;
            this.f3140b = str2;
        }

        private a e(a aVar, String str, String str2) {
            if ("QualityLevel".equals(str)) {
                return new d(aVar, str2);
            }
            if ("Protection".equals(str)) {
                return new c(aVar, str2);
            }
            if ("StreamIndex".equals(str)) {
                return new f(aVar, str2);
            }
            return null;
        }

        protected void a(Object obj) {
        }

        protected abstract Object b();

        protected final Object c(String str) {
            for (int i8 = 0; i8 < this.f3142d.size(); i8++) {
                Pair<String, Object> pair = this.f3142d.get(i8);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            a aVar = this.f3141c;
            if (aVar == null) {
                return null;
            }
            return aVar.c(str);
        }

        protected boolean d(String str) {
            return false;
        }

        public final Object f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z8 = false;
            int i8 = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.f3140b.equals(name)) {
                        n(xmlPullParser);
                        z8 = true;
                    } else if (z8) {
                        if (i8 > 0) {
                            i8++;
                        } else if (d(name)) {
                            n(xmlPullParser);
                        } else {
                            a aVarE = e(this, name, this.f3139a);
                            if (aVarE == null) {
                                i8 = 1;
                            } else {
                                a(aVarE.f(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z8 && i8 == 0) {
                        o(xmlPullParser);
                    }
                } else if (!z8) {
                    continue;
                } else if (i8 > 0) {
                    i8--;
                } else {
                    String name2 = xmlPullParser.getName();
                    h(xmlPullParser);
                    if (!d(name2)) {
                        return b();
                    }
                }
                xmlPullParser.next();
            }
        }

        protected final boolean g(XmlPullParser xmlPullParser, String str, boolean z8) {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            return attributeValue != null ? Boolean.parseBoolean(attributeValue) : z8;
        }

        protected void h(XmlPullParser xmlPullParser) {
        }

        protected final int i(XmlPullParser xmlPullParser, String str, int i8) throws m2 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return i8;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e8) {
                throw m2.c(null, e8);
            }
        }

        protected final long j(XmlPullParser xmlPullParser, String str, long j8) throws m2 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j8;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e8) {
                throw m2.c(null, e8);
            }
        }

        protected final int k(XmlPullParser xmlPullParser, String str) throws m2 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0053b(str);
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e8) {
                throw m2.c(null, e8);
            }
        }

        protected final long l(XmlPullParser xmlPullParser, String str) throws m2 {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                throw new C0053b(str);
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e8) {
                throw m2.c(null, e8);
            }
        }

        protected final String m(XmlPullParser xmlPullParser, String str) throws C0053b {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                return attributeValue;
            }
            throw new C0053b(str);
        }

        protected abstract void n(XmlPullParser xmlPullParser) throws m2;

        protected void o(XmlPullParser xmlPullParser) {
        }

        protected final void p(String str, Object obj) {
            this.f3142d.add(Pair.create(str, obj));
        }
    }

    /* renamed from: c2.b$b, reason: collision with other inner class name */
    public static class C0053b extends m2 {
        public C0053b(String str) {
            super("Missing required field: " + str, null, true, 4);
        }
    }

    private static class c extends a {

        /* renamed from: e, reason: collision with root package name */
        private boolean f3143e;

        /* renamed from: f, reason: collision with root package name */
        private UUID f3144f;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f3145g;

        public c(a aVar, String str) {
            super(aVar, str, "Protection");
        }

        private static p[] q(byte[] bArr) {
            return new p[]{new p(true, null, 8, r(bArr), 0, 0, null)};
        }

        private static byte[] r(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i8 = 0; i8 < bArr.length; i8 += 2) {
                sb.append((char) bArr[i8]);
            }
            String string = sb.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            t(bArrDecode, 0, 3);
            t(bArrDecode, 1, 2);
            t(bArrDecode, 4, 5);
            t(bArrDecode, 6, 7);
            return bArrDecode;
        }

        private static String s(String str) {
            return (str.charAt(0) == '{' && str.charAt(str.length() - 1) == '}') ? str.substring(1, str.length() - 1) : str;
        }

        private static void t(byte[] bArr, int i8, int i9) {
            byte b8 = bArr[i8];
            bArr[i8] = bArr[i9];
            bArr[i9] = b8;
        }

        @Override // c2.b.a
        public Object b() {
            UUID uuid = this.f3144f;
            return new a.C0052a(uuid, l.a(uuid, this.f3145g), q(this.f3145g));
        }

        @Override // c2.b.a
        public boolean d(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // c2.b.a
        public void h(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f3143e = false;
            }
        }

        @Override // c2.b.a
        public void n(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.f3143e = true;
                this.f3144f = UUID.fromString(s(xmlPullParser.getAttributeValue(null, "SystemID")));
            }
        }

        @Override // c2.b.a
        public void o(XmlPullParser xmlPullParser) {
            if (this.f3143e) {
                this.f3145g = Base64.decode(xmlPullParser.getText(), 0);
            }
        }
    }

    private static class d extends a {

        /* renamed from: e, reason: collision with root package name */
        private r1 f3146e;

        public d(a aVar, String str) {
            super(aVar, str, "QualityLevel");
        }

        private static List<byte[]> q(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrJ = m0.J(str);
                byte[][] bArrI = p2.e.i(bArrJ);
                if (bArrI == null) {
                    arrayList.add(bArrJ);
                } else {
                    Collections.addAll(arrayList, bArrI);
                }
            }
            return arrayList;
        }

        private static String r(String str) {
            if (str.equalsIgnoreCase("H264") || str.equalsIgnoreCase("X264") || str.equalsIgnoreCase("AVC1") || str.equalsIgnoreCase("DAVC")) {
                return "video/avc";
            }
            if (str.equalsIgnoreCase("AAC") || str.equalsIgnoreCase("AACL") || str.equalsIgnoreCase("AACH") || str.equalsIgnoreCase("AACP")) {
                return "audio/mp4a-latm";
            }
            if (str.equalsIgnoreCase("TTML") || str.equalsIgnoreCase("DFXP")) {
                return "application/ttml+xml";
            }
            if (str.equalsIgnoreCase("ac-3") || str.equalsIgnoreCase("dac3")) {
                return "audio/ac3";
            }
            if (str.equalsIgnoreCase("ec-3") || str.equalsIgnoreCase("dec3")) {
                return "audio/eac3";
            }
            if (str.equalsIgnoreCase("dtsc")) {
                return "audio/vnd.dts";
            }
            if (str.equalsIgnoreCase("dtsh") || str.equalsIgnoreCase("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (str.equalsIgnoreCase("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (str.equalsIgnoreCase("opus")) {
                return "audio/opus";
            }
            return null;
        }

        @Override // c2.b.a
        public Object b() {
            return this.f3146e;
        }

        @Override // c2.b.a
        public void n(XmlPullParser xmlPullParser) throws m2 {
            r1.b bVar = new r1.b();
            String strR = r(m(xmlPullParser, "FourCC"));
            int iIntValue = ((Integer) c("Type")).intValue();
            if (iIntValue == 2) {
                bVar.K("video/mp4").j0(k(xmlPullParser, "MaxWidth")).Q(k(xmlPullParser, "MaxHeight")).T(q(xmlPullParser.getAttributeValue(null, "CodecPrivateData")));
            } else if (iIntValue == 1) {
                if (strR == null) {
                    strR = "audio/mp4a-latm";
                }
                int iK = k(xmlPullParser, "Channels");
                int iK2 = k(xmlPullParser, "SamplingRate");
                List<byte[]> listQ = q(xmlPullParser.getAttributeValue(null, "CodecPrivateData"));
                if (listQ.isEmpty() && "audio/mp4a-latm".equals(strR)) {
                    listQ = Collections.singletonList(x0.a.a(iK2, iK));
                }
                bVar.K("audio/mp4").H(iK).f0(iK2).T(listQ);
            } else if (iIntValue == 3) {
                int i8 = 0;
                String str = (String) c("Subtype");
                if (str != null) {
                    if (str.equals("CAPT")) {
                        i8 = 64;
                    } else if (str.equals("DESC")) {
                        i8 = 1024;
                    }
                }
                bVar.K("application/mp4").c0(i8);
            } else {
                bVar.K("application/mp4");
            }
            this.f3146e = bVar.S(xmlPullParser.getAttributeValue(null, "Index")).U((String) c("Name")).e0(strR).G(k(xmlPullParser, "Bitrate")).V((String) c("Language")).E();
        }
    }

    private static class e extends a {

        /* renamed from: e, reason: collision with root package name */
        private final List<a.b> f3147e;

        /* renamed from: f, reason: collision with root package name */
        private int f3148f;

        /* renamed from: g, reason: collision with root package name */
        private int f3149g;

        /* renamed from: h, reason: collision with root package name */
        private long f3150h;

        /* renamed from: i, reason: collision with root package name */
        private long f3151i;

        /* renamed from: j, reason: collision with root package name */
        private long f3152j;

        /* renamed from: k, reason: collision with root package name */
        private int f3153k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f3154l;

        /* renamed from: m, reason: collision with root package name */
        private a.C0052a f3155m;

        public e(a aVar, String str) {
            super(aVar, str, "SmoothStreamingMedia");
            this.f3153k = -1;
            this.f3155m = null;
            this.f3147e = new LinkedList();
        }

        @Override // c2.b.a
        public void a(Object obj) {
            if (obj instanceof a.b) {
                this.f3147e.add((a.b) obj);
            } else if (obj instanceof a.C0052a) {
                p2.a.f(this.f3155m == null);
                this.f3155m = (a.C0052a) obj;
            }
        }

        @Override // c2.b.a
        public Object b() {
            int size = this.f3147e.size();
            a.b[] bVarArr = new a.b[size];
            this.f3147e.toArray(bVarArr);
            if (this.f3155m != null) {
                a.C0052a c0052a = this.f3155m;
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(c0052a.f3119a, "video/mp4", c0052a.f3120b));
                for (int i8 = 0; i8 < size; i8++) {
                    a.b bVar = bVarArr[i8];
                    int i9 = bVar.f3122a;
                    if (i9 == 2 || i9 == 1) {
                        r1[] r1VarArr = bVar.f3131j;
                        for (int i10 = 0; i10 < r1VarArr.length; i10++) {
                            r1VarArr[i10] = r1VarArr[i10].b().M(drmInitData).E();
                        }
                    }
                }
            }
            return new c2.a(this.f3148f, this.f3149g, this.f3150h, this.f3151i, this.f3152j, this.f3153k, this.f3154l, this.f3155m, bVarArr);
        }

        @Override // c2.b.a
        public void n(XmlPullParser xmlPullParser) throws m2 {
            this.f3148f = k(xmlPullParser, "MajorVersion");
            this.f3149g = k(xmlPullParser, "MinorVersion");
            this.f3150h = j(xmlPullParser, "TimeScale", 10000000L);
            this.f3151i = l(xmlPullParser, "Duration");
            this.f3152j = j(xmlPullParser, "DVRWindowLength", 0L);
            this.f3153k = i(xmlPullParser, "LookaheadCount", -1);
            this.f3154l = g(xmlPullParser, "IsLive", false);
            p("TimeScale", Long.valueOf(this.f3150h));
        }
    }

    private static class f extends a {

        /* renamed from: e, reason: collision with root package name */
        private final String f3156e;

        /* renamed from: f, reason: collision with root package name */
        private final List<r1> f3157f;

        /* renamed from: g, reason: collision with root package name */
        private int f3158g;

        /* renamed from: h, reason: collision with root package name */
        private String f3159h;

        /* renamed from: i, reason: collision with root package name */
        private long f3160i;

        /* renamed from: j, reason: collision with root package name */
        private String f3161j;

        /* renamed from: k, reason: collision with root package name */
        private String f3162k;

        /* renamed from: l, reason: collision with root package name */
        private int f3163l;

        /* renamed from: m, reason: collision with root package name */
        private int f3164m;

        /* renamed from: n, reason: collision with root package name */
        private int f3165n;

        /* renamed from: o, reason: collision with root package name */
        private int f3166o;

        /* renamed from: p, reason: collision with root package name */
        private String f3167p;

        /* renamed from: q, reason: collision with root package name */
        private ArrayList<Long> f3168q;

        /* renamed from: r, reason: collision with root package name */
        private long f3169r;

        public f(a aVar, String str) {
            super(aVar, str, "StreamIndex");
            this.f3156e = str;
            this.f3157f = new LinkedList();
        }

        private void q(XmlPullParser xmlPullParser) throws m2 {
            int iS = s(xmlPullParser);
            this.f3158g = iS;
            p("Type", Integer.valueOf(iS));
            this.f3159h = this.f3158g == 3 ? m(xmlPullParser, "Subtype") : xmlPullParser.getAttributeValue(null, "Subtype");
            p("Subtype", this.f3159h);
            String attributeValue = xmlPullParser.getAttributeValue(null, "Name");
            this.f3161j = attributeValue;
            p("Name", attributeValue);
            this.f3162k = m(xmlPullParser, "Url");
            this.f3163l = i(xmlPullParser, "MaxWidth", -1);
            this.f3164m = i(xmlPullParser, "MaxHeight", -1);
            this.f3165n = i(xmlPullParser, "DisplayWidth", -1);
            this.f3166o = i(xmlPullParser, "DisplayHeight", -1);
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "Language");
            this.f3167p = attributeValue2;
            p("Language", attributeValue2);
            long jI = i(xmlPullParser, "TimeScale", -1);
            this.f3160i = jI;
            if (jI == -1) {
                this.f3160i = ((Long) c("TimeScale")).longValue();
            }
            this.f3168q = new ArrayList<>();
        }

        private void r(XmlPullParser xmlPullParser) throws m2 {
            int size = this.f3168q.size();
            long j8 = j(xmlPullParser, "t", -9223372036854775807L);
            int i8 = 1;
            if (j8 == -9223372036854775807L) {
                if (size == 0) {
                    j8 = 0;
                } else {
                    if (this.f3169r == -1) {
                        throw m2.c("Unable to infer start time", null);
                    }
                    j8 = this.f3168q.get(size - 1).longValue() + this.f3169r;
                }
            }
            this.f3168q.add(Long.valueOf(j8));
            this.f3169r = j(xmlPullParser, "d", -9223372036854775807L);
            long j9 = j(xmlPullParser, "r", 1L);
            if (j9 > 1 && this.f3169r == -9223372036854775807L) {
                throw m2.c("Repeated chunk with unspecified duration", null);
            }
            while (true) {
                long j10 = i8;
                if (j10 >= j9) {
                    return;
                }
                this.f3168q.add(Long.valueOf((this.f3169r * j10) + j8));
                i8++;
            }
        }

        private int s(XmlPullParser xmlPullParser) throws m2 {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new C0053b("Type");
            }
            if ("audio".equalsIgnoreCase(attributeValue)) {
                return 1;
            }
            if ("video".equalsIgnoreCase(attributeValue)) {
                return 2;
            }
            if ("text".equalsIgnoreCase(attributeValue)) {
                return 3;
            }
            throw m2.c("Invalid key value[" + attributeValue + "]", null);
        }

        @Override // c2.b.a
        public void a(Object obj) {
            if (obj instanceof r1) {
                this.f3157f.add((r1) obj);
            }
        }

        @Override // c2.b.a
        public Object b() {
            r1[] r1VarArr = new r1[this.f3157f.size()];
            this.f3157f.toArray(r1VarArr);
            return new a.b(this.f3156e, this.f3162k, this.f3158g, this.f3159h, this.f3160i, this.f3161j, this.f3163l, this.f3164m, this.f3165n, this.f3166o, this.f3167p, r1VarArr, this.f3168q, this.f3169r);
        }

        @Override // c2.b.a
        public boolean d(String str) {
            return "c".equals(str);
        }

        @Override // c2.b.a
        public void n(XmlPullParser xmlPullParser) throws m2 {
            if ("c".equals(xmlPullParser.getName())) {
                r(xmlPullParser);
            } else {
                q(xmlPullParser);
            }
        }
    }

    public b() {
        try {
            this.f3138a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e8) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e8);
        }
    }

    @Override // o2.k0.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c2.a a(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f3138a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (c2.a) new e(null, uri.toString()).f(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e8) {
            throw m2.c(null, e8);
        }
    }
}
