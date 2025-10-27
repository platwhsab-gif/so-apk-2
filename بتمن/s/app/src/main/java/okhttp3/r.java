package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f15666a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final List<String> f15667a = new ArrayList(20);

        public a a(String str, String str2) {
            r.a(str);
            r.b(str2, str);
            return d(str, str2);
        }

        public a b(r rVar) {
            int iH = rVar.h();
            for (int i8 = 0; i8 < iH; i8++) {
                d(rVar.e(i8), rVar.i(i8));
            }
            return this;
        }

        a c(String str) {
            int iIndexOf = str.indexOf(":", 1);
            return iIndexOf != -1 ? d(str.substring(0, iIndexOf), str.substring(iIndexOf + 1)) : str.startsWith(":") ? d("", str.substring(1)) : d("", str);
        }

        a d(String str, String str2) {
            this.f15667a.add(str);
            this.f15667a.add(str2.trim());
            return this;
        }

        public r e() {
            return new r(this);
        }

        public a f(String str) {
            int i8 = 0;
            while (i8 < this.f15667a.size()) {
                if (str.equalsIgnoreCase(this.f15667a.get(i8))) {
                    this.f15667a.remove(i8);
                    this.f15667a.remove(i8);
                    i8 -= 2;
                }
                i8 += 2;
            }
            return this;
        }

        public a g(String str, String str2) {
            r.a(str);
            r.b(str2, str);
            f(str);
            d(str, str2);
            return this;
        }
    }

    r(a aVar) {
        List<String> list = aVar.f15667a;
        this.f15666a = (String[]) list.toArray(new String[list.size()]);
    }

    private r(String[] strArr) {
        this.f15666a = strArr;
    }

    static void a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt <= ' ' || cCharAt >= 127) {
                throw new IllegalArgumentException(l7.c.q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i8), str));
            }
        }
    }

    static void b(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("value for name " + str2 + " == null");
        }
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                throw new IllegalArgumentException(l7.c.q("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i8), str2, str));
            }
        }
    }

    private static String d(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static r g(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        }
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i8 = 0; i8 < strArr2.length; i8++) {
            if (strArr2[i8] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i8] = strArr2[i8].trim();
        }
        for (int i9 = 0; i9 < strArr2.length; i9 += 2) {
            String str = strArr2[i9];
            String str2 = strArr2[i9 + 1];
            a(str);
            b(str2, str);
        }
        return new r(strArr2);
    }

    public String c(String str) {
        return d(this.f15666a, str);
    }

    public String e(int i8) {
        return this.f15666a[i8 * 2];
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && Arrays.equals(((r) obj).f15666a, this.f15666a);
    }

    public a f() {
        a aVar = new a();
        Collections.addAll(aVar.f15667a, this.f15666a);
        return aVar;
    }

    public int h() {
        return this.f15666a.length / 2;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f15666a);
    }

    public String i(int i8) {
        return this.f15666a[(i8 * 2) + 1];
    }

    public List<String> j(String str) {
        int iH = h();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < iH; i8++) {
            if (str.equalsIgnoreCase(e(i8))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i(i8));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int iH = h();
        for (int i8 = 0; i8 < iH; i8++) {
            sb.append(e(i8));
            sb.append(": ");
            sb.append(i(i8));
            sb.append("\n");
        }
        return sb.toString();
    }
}
