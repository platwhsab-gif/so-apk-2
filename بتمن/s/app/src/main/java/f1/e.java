package f1;

import com.google.common.collect.q;
import f1.b;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p2.n0;
import p2.r;
import v0.m2;

/* loaded from: classes.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f11492a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f11493b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f11494c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static b a(String str) throws IOException {
        try {
            return b(str);
        } catch (NumberFormatException | XmlPullParserException | m2 unused) {
            r.i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static b b(String str) throws XmlPullParserException, IOException, NumberFormatException {
        String str2;
        String str3;
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!n0.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw m2.a("Couldn't find xmp metadata", null);
        }
        long jE = -9223372036854775807L;
        q<b.a> qVarR = q.r();
        do {
            xmlPullParserNewPullParser.next();
            if (!n0.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (n0.f(xmlPullParserNewPullParser, "Container:Directory")) {
                    str2 = "Container";
                    str3 = "Item";
                } else if (n0.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    str2 = "GContainer";
                    str3 = "GContainerItem";
                }
                qVarR = f(xmlPullParserNewPullParser, str2, str3);
            } else {
                if (!d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jE = e(xmlPullParserNewPullParser);
                qVarR = c(xmlPullParserNewPullParser);
            }
        } while (!n0.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (qVarR.isEmpty()) {
            return null;
        }
        return new b(jE, qVarR);
    }

    private static q<b.a> c(XmlPullParser xmlPullParser) throws NumberFormatException {
        for (String str : f11494c) {
            String strA = n0.a(xmlPullParser, str);
            if (strA != null) {
                return q.t(new b.a("image/jpeg", "Primary", 0L, 0L), new b.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return q.r();
    }

    private static boolean d(XmlPullParser xmlPullParser) {
        for (String str : f11492a) {
            String strA = n0.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long e(XmlPullParser xmlPullParser) throws NumberFormatException {
        for (String str : f11493b) {
            String strA = n0.a(xmlPullParser, str);
            if (strA != null) {
                long j8 = Long.parseLong(strA);
                if (j8 == -1) {
                    return -9223372036854775807L;
                }
                return j8;
            }
        }
        return -9223372036854775807L;
    }

    private static q<b.a> f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        q.a aVarL = q.l();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (n0.f(xmlPullParser, str3)) {
                String strA = n0.a(xmlPullParser, str2 + ":Mime");
                String strA2 = n0.a(xmlPullParser, str2 + ":Semantic");
                String strA3 = n0.a(xmlPullParser, str2 + ":Length");
                String strA4 = n0.a(xmlPullParser, str2 + ":Padding");
                if (strA == null || strA2 == null) {
                    return q.r();
                }
                aVarL.a(new b.a(strA, strA2, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!n0.d(xmlPullParser, str4));
        return aVarL.h();
    }
}
