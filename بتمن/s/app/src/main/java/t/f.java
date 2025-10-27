package t;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
final class f implements g {

    /* renamed from: c, reason: collision with root package name */
    private static final Locale[] f16487c = new Locale[0];

    /* renamed from: d, reason: collision with root package name */
    private static final Locale f16488d = new Locale("en", "XA");

    /* renamed from: e, reason: collision with root package name */
    private static final Locale f16489e = new Locale("ar", "XB");

    /* renamed from: f, reason: collision with root package name */
    private static final Locale f16490f = e.b("en-Latn");

    /* renamed from: a, reason: collision with root package name */
    private final Locale[] f16491a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16492b;

    f(Locale... localeArr) {
        String string;
        if (localeArr.length == 0) {
            this.f16491a = f16487c;
            string = "";
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder();
            for (int i8 = 0; i8 < localeArr.length; i8++) {
                Locale locale = localeArr[i8];
                if (locale == null) {
                    throw new NullPointerException("list[" + i8 + "] is null");
                }
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    b(sb, locale2);
                    if (i8 < localeArr.length - 1) {
                        sb.append(',');
                    }
                    hashSet.add(locale2);
                }
            }
            this.f16491a = (Locale[]) arrayList.toArray(new Locale[arrayList.size()]);
            string = sb.toString();
        }
        this.f16492b = string;
    }

    static void b(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    @Override // t.g
    public Object a() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        Locale[] localeArr = ((f) obj).f16491a;
        if (this.f16491a.length != localeArr.length) {
            return false;
        }
        int i8 = 0;
        while (true) {
            Locale[] localeArr2 = this.f16491a;
            if (i8 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i8].equals(localeArr[i8])) {
                return false;
            }
            i8++;
        }
    }

    @Override // t.g
    public Locale get(int i8) {
        if (i8 >= 0) {
            Locale[] localeArr = this.f16491a;
            if (i8 < localeArr.length) {
                return localeArr[i8];
            }
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        int i8 = 0;
        while (true) {
            Locale[] localeArr = this.f16491a;
            if (i8 >= localeArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + localeArr[i8].hashCode();
            i8++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i8 = 0;
        while (true) {
            Locale[] localeArr = this.f16491a;
            if (i8 >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i8]);
            if (i8 < this.f16491a.length - 1) {
                sb.append(',');
            }
            i8++;
        }
    }
}
