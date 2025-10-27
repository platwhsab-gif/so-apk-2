package n;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class e {

    public interface a {
    }

    public static final class b implements a {

        /* renamed from: a, reason: collision with root package name */
        private final c[] f14793a;

        public b(c[] cVarArr) {
            this.f14793a = cVarArr;
        }

        public c[] a() {
            return this.f14793a;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f14794a;

        /* renamed from: b, reason: collision with root package name */
        private int f14795b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f14796c;

        /* renamed from: d, reason: collision with root package name */
        private String f14797d;

        /* renamed from: e, reason: collision with root package name */
        private int f14798e;

        /* renamed from: f, reason: collision with root package name */
        private int f14799f;

        public c(String str, int i8, boolean z8, String str2, int i9, int i10) {
            this.f14794a = str;
            this.f14795b = i8;
            this.f14796c = z8;
            this.f14797d = str2;
            this.f14798e = i9;
            this.f14799f = i10;
        }

        public String a() {
            return this.f14794a;
        }

        public int b() {
            return this.f14799f;
        }

        public int c() {
            return this.f14798e;
        }

        public String d() {
            return this.f14797d;
        }

        public int e() {
            return this.f14795b;
        }

        public boolean f() {
            return this.f14796c;
        }
    }

    public static final class d implements a {

        /* renamed from: a, reason: collision with root package name */
        private final u.d f14800a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14801b;

        /* renamed from: c, reason: collision with root package name */
        private final int f14802c;

        /* renamed from: d, reason: collision with root package name */
        private final String f14803d;

        public d(u.d dVar, int i8, int i9, String str) {
            this.f14800a = dVar;
            this.f14802c = i8;
            this.f14801b = i9;
            this.f14803d = str;
        }

        public int a() {
            return this.f14802c;
        }

        public u.d b() {
            return this.f14800a;
        }

        public String c() {
            return this.f14803d;
        }

        public int d() {
            return this.f14801b;
        }
    }

    private static int a(TypedArray typedArray, int i8) {
        if (Build.VERSION.SDK_INT >= 21) {
            return typedArray.getType(i8);
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i8, typedValue);
        return typedValue.type;
    }

    public static a b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List<List<byte[]>> c(Resources resources, int i8) throws Resources.NotFoundException {
        if (i8 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i8);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i9 = 0; i9 < typedArrayObtainTypedArray.length(); i9++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i9, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i8)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static a d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static a e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.FontFamily);
        String string = typedArrayObtainAttributes.getString(R.styleable.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(R.styleable.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(R.styleable.FontFamily_fontProviderQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(R.styleable.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(R.styleable.FontFamily_fontProviderFetchTimeout, 500);
        String string4 = typedArrayObtainAttributes.getString(R.styleable.FontFamily_fontProviderSystemFontFamily);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new d(new u.d(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b((c[]) arrayList.toArray(new c[arrayList.size()]));
    }

    private static c f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.FontFamilyFont);
        int i8 = R.styleable.FontFamilyFont_fontWeight;
        if (!typedArrayObtainAttributes.hasValue(i8)) {
            i8 = R.styleable.FontFamilyFont_android_fontWeight;
        }
        int i9 = typedArrayObtainAttributes.getInt(i8, 400);
        int i10 = R.styleable.FontFamilyFont_fontStyle;
        if (!typedArrayObtainAttributes.hasValue(i10)) {
            i10 = R.styleable.FontFamilyFont_android_fontStyle;
        }
        boolean z8 = 1 == typedArrayObtainAttributes.getInt(i10, 0);
        int i11 = R.styleable.FontFamilyFont_ttcIndex;
        if (!typedArrayObtainAttributes.hasValue(i11)) {
            i11 = R.styleable.FontFamilyFont_android_ttcIndex;
        }
        int i12 = R.styleable.FontFamilyFont_fontVariationSettings;
        if (!typedArrayObtainAttributes.hasValue(i12)) {
            i12 = R.styleable.FontFamilyFont_android_fontVariationSettings;
        }
        String string = typedArrayObtainAttributes.getString(i12);
        int i13 = typedArrayObtainAttributes.getInt(i11, 0);
        int i14 = R.styleable.FontFamilyFont_font;
        if (!typedArrayObtainAttributes.hasValue(i14)) {
            i14 = R.styleable.FontFamilyFont_android_font;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i14, 0);
        String string2 = typedArrayObtainAttributes.getString(i14);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new c(string2, i9, z8, string, i13, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i8 = 1;
        while (i8 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i8++;
            } else if (next == 3) {
                i8--;
            }
        }
    }

    private static List<byte[]> h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
